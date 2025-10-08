package com.tencent.mm.plugin.multitalk.ilinkservice;

import java.util.ArrayList;

/* loaded from: classes13.dex */
public class n1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f140927d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f140928e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i4 f140929f;

    public n1(i4 i4Var, ArrayList arrayList, String str) {
        this.f140929f = i4Var;
        this.f140927d = arrayList;
        this.f140928e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        i4 i4Var = this.f140929f;
        Integer numValueOf = Integer.valueOf(i4Var.f140832n);
        Boolean boolValueOf = Boolean.valueOf(i4Var.S);
        ArrayList arrayList = this.f140927d;
        String str = this.f140928e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "enter inviteSync. %s, %s, %d, %b", arrayList, str, numValueOf, boolValueOf);
        int i16 = i4Var.f140832n;
        if (i16 == 1 || i4Var.S || i16 == 3) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Multitalk.ILinkService", "hy: already in room or callee ack!", null);
            i4Var.Z = null;
            i4Var.V = d4.ILinkErrEnterRepeated;
            i4Var.R();
            return;
        }
        i4Var.f140834p = new String("wechat");
        i4Var.f140833o = c4.ReasonUnknown;
        i4Var.f140835p0 = false;
        i4Var.X = false;
        i4Var.f140850w1 = e4.ILinkMemberRoleCreate;
        i4Var.S = true;
        i4Var.f140846u1 = i4Var.f140855y0;
        i4Var.f140815a2 = System.currentTimeMillis();
        i4Var.H(new e2(i4Var, str, arrayList));
    }
}
