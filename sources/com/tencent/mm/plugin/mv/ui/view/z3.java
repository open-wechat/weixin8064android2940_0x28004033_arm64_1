package com.tencent.mm.plugin.mv.ui.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import tw4.d5;

/* loaded from: classes2.dex */
public final class z3 extends d5 {

    /* renamed from: c */
    public final Context f143179c;

    /* renamed from: d */
    public final y3 f143180d;

    /* renamed from: e */
    public final View f143181e;

    /* renamed from: f */
    public final View f143182f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z3(Context context, y3 y3Var) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f143179c = context;
        this.f143180d = y3Var;
        setContentView(LayoutInflater.from(context).inflate(R.layout.c5b, (ViewGroup) null));
        setClippingEnabled(false);
        View viewFindViewById = getContentView().findViewById(R.id.oqc);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = getContentView().findViewById(R.id.ovk);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f143181e = viewFindViewById2;
        View viewFindViewById3 = getContentView().findViewById(R.id.jge);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f143182f = viewFindViewById3;
        getContentView().setOnClickListener(new x3(this));
    }

    public final void a() {
        View contentView = getContentView();
        if (contentView == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(contentView, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/view/MusicMvTipsPopupWindow", "setGone", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        contentView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(contentView, "com/tencent/mm/plugin/mv/ui/view/MusicMvTipsPopupWindow", "setGone", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
