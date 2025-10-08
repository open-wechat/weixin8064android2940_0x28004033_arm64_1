package com.tencent.mm.ui.chatting.component;

import android.content.DialogInterface;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class h implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f187459d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f187460e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f187461f;

    public h(com.tencent.mm.storage.i8 i8Var, j jVar, String str) {
        this.f187459d = i8Var;
        this.f187460e = jVar;
        this.f187461f = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.storage.i8 i8Var = this.f187459d;
        nt0.g9.f(i8Var.getMsgId(), i8Var.V0());
        j jVar = this.f187460e;
        HashMap map = jVar.f187557e;
        String frameSetName = this.f187461f;
        map.remove(frameSetName);
        gt1.s sVar = (gt1.s) ((gt1.k) bv4.n0.c(gt1.k.class));
        sVar.getClass();
        kotlin.jvm.internal.o.g(frameSetName, "frameSetName");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MagicEcsKFDynamicCardService", "removeFrameSetViewByName, frameSetName:".concat(frameSetName), null);
        qk0.c cVarFa = sVar.fa();
        bv4.m mVarC = bv4.n0.c(ok0.t.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ok0.t.l6((ok0.t) mVarC, cVarFa, null, frameSetName, 2, null);
        if (jVar.f186947d.z()) {
            jVar.f186947d.H(true);
        }
    }
}
