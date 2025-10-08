package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderMediaLayout;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class x5 implements com.tencent.mm.plugin.finder.view.nq {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99222a;

    public x5(c75.s0 s0Var) {
        this.f99222a = s0Var;
    }

    @Override // com.tencent.mm.plugin.finder.view.nq
    public boolean a(View view, MotionEvent e16) {
        s65.d1 onDoubleClickListener;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(e16, "e");
        Context context = this.f99222a.f20431e;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        FinderMediaLayout finderMediaLayout = (FinderMediaLayout) ((MMActivity) context).findViewById(R.id.fs6);
        if (finderMediaLayout == null || (onDoubleClickListener = finderMediaLayout.getOnDoubleClickListener()) == null) {
            return true;
        }
        onDoubleClickListener.a(view, e16);
        return true;
    }
}
