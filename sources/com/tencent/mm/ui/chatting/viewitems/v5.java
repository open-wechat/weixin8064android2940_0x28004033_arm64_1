package com.tencent.mm.ui.chatting.viewitems;

import android.content.res.Resources;
import android.widget.TextView;

/* loaded from: classes7.dex */
public final class v5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z5 f192846d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z5 f192847e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ cn4.a f192848f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ nx4.c f192849g;

    public v5(z5 z5Var, z5 z5Var2, cn4.a aVar, nx4.c cVar) {
        this.f192846d = z5Var;
        this.f192847e = z5Var2;
        this.f192848f = aVar;
        this.f192849g = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        z5 z5Var = this.f192846d;
        if (z5Var.getViewHolderScope() != null) {
            kotlinx.coroutines.x0 viewHolderScope = z5Var.getViewHolderScope();
            kotlin.jvm.internal.o.d(viewHolderScope);
            if (kotlinx.coroutines.y0.h(viewHolderScope)) {
                int i16 = z5Var.f193170g;
                int i17 = z5Var.f193169f;
                if (i16 > i17) {
                    i16 = i17;
                }
                z5Var.f193170g = i16;
                z5 z5Var2 = this.f192847e;
                TextView textView = z5Var2.f193165b;
                if (textView != null) {
                    textView.setTextSize(0, i16);
                }
                ox.r1 r1Var = (ox.r1) bv4.n0.c(ox.r1.class);
                cn4.a aVar = this.f192848f;
                String strZ = aVar.z();
                int iP = aVar.p();
                nx4.c cVar = this.f192849g;
                String strCa = ((ux.o0) r1Var).Ca(strZ, iP, cVar.v(), aVar.C(), z5Var2.f193165b);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgEcsGiftChatroom", "exclusiveTitleStr:" + strCa, null);
                TextView textView2 = z5Var2.f193165b;
                if (textView2 != null) {
                    textView2.setSingleLine(true);
                }
                TextView textView3 = z5Var2.f193165b;
                if (textView3 == null) {
                    return;
                }
                textView3.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ia(cVar.g(), strCa, z5Var.f193170g));
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgEcsGiftChatroom", "view holder scope is null or is deactivate", null);
    }
}
