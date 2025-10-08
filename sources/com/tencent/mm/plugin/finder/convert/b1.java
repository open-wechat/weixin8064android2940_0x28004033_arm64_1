package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class b1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f97410d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f97411e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l1 f97412f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97413g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f97414h;

    public b1(Object obj, boolean z16, l1 l1Var, c75.s0 s0Var, View view) {
        this.f97410d = obj;
        this.f97411e = z16;
        this.f97412f = l1Var;
        this.f97413g = s0Var;
        this.f97414h = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (kotlin.jvm.internal.o.b(this.f97410d, 2) && this.f97411e) {
            Context context = this.f97413g.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            View recommendContainer = this.f97414h;
            kotlin.jvm.internal.o.f(recommendContainer, "$recommendContainer");
            this.f97412f.getClass();
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_COMMENT_RECOMMEND_TEACH_COUNT_INT_SYNC;
            int iR = r2VarD.r(y2Var, 0);
            com.tencent.mm.storage.r2 r2VarD2 = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.USERINFO_FINDER_COMMENT_RECOMMEND_TEACH_TIME_LONG_SYNC;
            long jT = r2VarD2.t(y2Var2, 0L);
            if (iR >= 3 || System.currentTimeMillis() - jT <= 60000) {
                return;
            }
            rg0.j1.u().d().x(y2Var, Integer.valueOf(iR + 1));
            rg0.j1.u().d().x(y2Var2, Long.valueOf(System.currentTimeMillis()));
            com.tencent.mm.plugin.finder.view.kk kkVar = new com.tencent.mm.plugin.finder.view.kk(context, null);
            kkVar.setContentView(com.tencent.mm.ui.ad.b(context).inflate(R.layout.e2f, (ViewGroup) null, false));
            if (((TextView) kkVar.getContentView().findViewById(R.id.o5r)) != null) {
                kkVar.f124513l = 5000L;
                kkVar.f124511j = -context.getResources().getDimensionPixelOffset(R.dimen.f36550dv);
                kkVar.b(recommendContainer);
            }
        }
    }
}
