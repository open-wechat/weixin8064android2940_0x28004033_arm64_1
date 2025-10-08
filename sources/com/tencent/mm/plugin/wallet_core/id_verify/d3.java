package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class d3 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f169341a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ pf4.g f169342b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WcPayRealnameVerifyIdInputUI f169343c;

    public d3(WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI, com.tencent.mm.ui.widget.dialog.o3 o3Var, pf4.g gVar) {
        this.f169343c = wcPayRealnameVerifyIdInputUI;
        this.f169341a = o3Var;
        this.f169342b = gVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() throws ClassNotFoundException {
        this.f169341a.z();
        long jI1 = x8.i1();
        WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI = this.f169343c;
        com.tencent.mm.wallet_core.ui.r1.t0(22, 1, jI1, wcPayRealnameVerifyIdInputUI.V);
        wcPayRealnameVerifyIdInputUI.getClass();
        Intent intent = new Intent(wcPayRealnameVerifyIdInputUI.getContext(), (Class<?>) RealnameVerifySelectGuardianUI.class);
        pf4.g gVar = this.f169342b;
        intent.putExtra("under_age_session_id", gVar.f326939p);
        intent.putExtra("under_age_msg_preview_text", gVar.f326940q);
        wcPayRealnameVerifyIdInputUI.startActivityForResult(intent, 5);
    }
}
