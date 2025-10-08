package com.tencent.mm.ui.chatting;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.ui.chatting.AppBrandServiceChattingUI;

/* loaded from: classes7.dex */
public class n0 extends com.tencent.mm.ui.chatting.viewitems.r0 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AppBrandServiceChattingUI.AppBrandServiceChattingFmUI f189772h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(AppBrandServiceChattingUI.AppBrandServiceChattingFmUI appBrandServiceChattingFmUI, nx4.c cVar, com.tencent.mm.ui.chatting.viewitems.a0 a0Var) {
        super(cVar, a0Var);
        this.f189772h = appBrandServiceChattingFmUI;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.r0, com.tencent.mm.ui.chatting.q5
    public void a(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) throws Resources.NotFoundException {
        rn0.q qVarU;
        String str;
        if (i8Var.L2()) {
            super.a(view, cVar, i8Var);
            return;
        }
        if (!i8Var.n2()) {
            super.a(view, cVar, i8Var);
            return;
        }
        String strJ = i8Var.j();
        if (strJ == null || (qVarU = rn0.q.u(strJ)) == null) {
            return;
        }
        AppBrandServiceChattingUI.AppBrandServiceChattingFmUI appBrandServiceChattingFmUI = this.f189772h;
        if (appBrandServiceChattingFmUI.M == 2 && qVarU.f347435i == 33 && (str = appBrandServiceChattingFmUI.N.f73056d) != null && str.equals(qVarU.f347434h2)) {
            AppBrandServiceChattingUI.AppBrandServiceChattingFmUI.Q0(appBrandServiceChattingFmUI, qVarU.f347426f2);
        } else {
            super.a(view, cVar, i8Var);
        }
    }
}
