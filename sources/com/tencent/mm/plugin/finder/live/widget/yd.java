package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderLiveDarkModePicker;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class yd extends f {

    /* renamed from: h */
    public di5.l f113691h;

    /* renamed from: i */
    public FinderLiveDarkModePicker f113692i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yd(Context context) {
        super(context, false, null, false, 14, null);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.diq;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int i() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        Context context;
        kotlin.jvm.internal.o.g(rootView, "rootView");
        ArrayList arrayList = new ArrayList();
        for (int i16 = 1; i16 < 21; i16++) {
            arrayList.add(String.valueOf(i16));
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            context = this.f111732d;
            if (!zHasNext) {
                break;
            } else {
                arrayList2.add(context.getString(R.string.ltz, (String) it.next()));
            }
        }
        String[] strArr = (String[]) arrayList2.toArray(new String[0]);
        ViewGroup viewGroup = (ViewGroup) rootView.findViewById(R.id.qlk);
        FinderLiveDarkModePicker finderLiveDarkModePicker = new FinderLiveDarkModePicker(context);
        this.f113692i = finderLiveDarkModePicker;
        finderLiveDarkModePicker.setOptionsArray(strArr);
        viewGroup.removeAllViews();
        FinderLiveDarkModePicker finderLiveDarkModePicker2 = this.f113692i;
        if (finderLiveDarkModePicker2 == null) {
            kotlin.jvm.internal.o.o("picker");
            throw null;
        }
        viewGroup.addView(finderLiveDarkModePicker2.getView(), new ViewGroup.LayoutParams(-1, -1));
        rootView.findViewById(R.id.b5i).setOnClickListener(new wd(this));
        rootView.findViewById(R.id.c9z).setOnClickListener(new xd(this));
    }
}
