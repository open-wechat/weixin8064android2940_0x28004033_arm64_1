package com.tencent.mm.ui.conversation;

import android.content.res.Resources;
import android.os.Bundle;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class k9 implements mx0.w {

    /* renamed from: a, reason: collision with root package name */
    public boolean f194908a;

    /* renamed from: b, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f194909b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.l f194910c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseConversationUI f194911d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f194912e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f194913f;

    public k9(di5.l lVar, BaseConversationUI baseConversationUI, boolean z16, boolean z17) {
        this.f194910c = lVar;
        this.f194911d = baseConversationUI;
        this.f194912e = z16;
        this.f194913f = z17;
    }

    @Override // mx0.w
    public void a(mx0.i0 i0Var) throws Resources.NotFoundException, SecurityException, IllegalArgumentException {
        mx0.u uVar = i0Var != null ? i0Var.f307452d : null;
        this.f194910c.invoke(uVar);
        Object[] objArr = new Object[2];
        objArr[0] = uVar != null ? Boolean.valueOf(((nx0.g0) uVar).f315036p1) : null;
        objArr[1] = Boolean.valueOf(this.f194908a);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenImKefuServiceConversationUI", "startKefuChatting getContact %s, isCancelled: %b", objArr);
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f194909b;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        boolean z16 = this.f194908a;
        BaseConversationUI baseConversationUI = this.f194911d;
        if (!z16) {
            if (uVar != null && ((nx0.g0) uVar).f315036p1) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("finish_direct", true);
                baseConversationUI.startChatting(((nx0.g0) uVar).field_username, bundle, this.f194912e, this.f194913f);
                return;
            }
        }
        if (!(i0Var != null && i0Var.f307450b == -3601)) {
            tw4.u7.makeText(baseConversationUI, baseConversationUI.getResources().getString(R.string.hez), 0).show();
            return;
        }
        String string = baseConversationUI.getResources().getString(R.string.hex);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = baseConversationUI.getResources().getString(R.string.f46425vi);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        tw4.e1.x(baseConversationUI, "", string, string2, null);
    }

    @Override // mx0.w
    public void b(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenImKefuServiceConversationUI", "startKefuChatting try fetch contact, show loading", null);
        BaseConversationUI baseConversationUI = this.f194911d;
        this.f194909b = tw4.e1.P(baseConversationUI, "", baseConversationUI.getString(R.string.f46576zq), true, true, new j9(this));
    }
}
