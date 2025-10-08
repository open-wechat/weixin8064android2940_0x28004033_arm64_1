package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class f8 extends f {

    /* renamed from: h, reason: collision with root package name */
    public final String f111781h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f111782i;

    /* renamed from: m, reason: collision with root package name */
    public View f111783m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f8(Context context, String anchorName, boolean z16) {
        super(context, false, null, false, 14, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(anchorName, "anchorName");
        this.f111781h = anchorName;
        this.f111782i = z16;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.dio;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int i() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int k() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.f111783m = rootView;
        rootView.findViewById(R.id.c9z).setOnClickListener(new e8(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public boolean p() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void u() {
        super.u();
        View view = this.f111783m;
        TextView textView = view != null ? (TextView) view.findViewById(R.id.obc) : null;
        if (textView != null) {
            textView.setText(this.f111732d.getString(R.string.luh, this.f111781h));
        }
        View view2 = this.f111783m;
        View viewFindViewById = view2 != null ? view2.findViewById(R.id.nrk) : null;
        if (viewFindViewById == null) {
            return;
        }
        int i16 = this.f111782i ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveBecomeSuperFansDialog", "openPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/widget/FinderLiveBecomeSuperFansDialog", "openPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
