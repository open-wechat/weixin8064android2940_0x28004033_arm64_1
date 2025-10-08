package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;

/* loaded from: classes.dex */
public final class n3 extends com.tencent.mm.plugin.finder.live.widget.f {

    /* renamed from: h */
    public kotlinx.coroutines.q2 f110823h;

    /* JADX WARN: Illegal instructions before constructor call */
    public n3(Context context, md2.n4 n4Var, int i16, kotlin.jvm.internal.i iVar) {
        md2.n4 uiMode = (i16 & 2) != 0 ? md2.n4.f304134d : n4Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(uiMode, "uiMode");
        super(context, context.getResources().getConfiguration().orientation == 2, uiMode, false, 8, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.aoq;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int k() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        View viewFindViewById = rootView.findViewById(R.id.obi);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        sj.a((TextView) viewFindViewById);
        View viewFindViewById2 = rootView.findViewById(R.id.obk);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        sj.a((TextView) viewFindViewById2);
        x05.a.a((ImageView) rootView.findViewById(R.id.hlm), nt0.w1.s());
        x05.a.a((ImageView) rootView.findViewById(R.id.hlh), nt0.w1.s());
        ImageView imageView = (ImageView) rootView.findViewById(R.id.r6c);
        if (imageView != null) {
            this.f110823h = kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new m3(imageView, null), 3, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public boolean p() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void r() {
        super.r();
        kotlinx.coroutines.q2 q2Var = this.f110823h;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
    }
}
