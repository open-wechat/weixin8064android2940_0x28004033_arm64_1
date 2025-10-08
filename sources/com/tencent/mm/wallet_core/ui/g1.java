package com.tencent.mm.wallet_core.ui;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.ByteArrayInputStream;
import java.io.ObjectInputStream;
import nt0.y9;

/* loaded from: classes4.dex */
public class g1 implements y9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f200826a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p1 f200827b;

    public g1(String str, p1 p1Var) {
        this.f200826a = str;
        this.f200827b = p1Var;
    }

    @Override // nt0.y9
    public void a(com.tencent.mm.network.s sVar) {
        p1 p1Var = this.f200827b;
        if (sVar == null || sVar.B() == null) {
            return;
        }
        String str = this.f200826a;
        if (x8.K0(str)) {
            m2.s("MicroMsg.WalletBaseUtil ", "hy: key is null", null);
            return;
        }
        try {
            byte[] bArrS = sVar.B().s(str);
            if (p1Var != null) {
                if (bArrS != null) {
                    p1Var.a(new ObjectInputStream(new ByteArrayInputStream(bArrS)).readObject());
                } else {
                    p1Var.a(null);
                }
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.WalletBaseUtil ", "hy: deserialize failed: %s", e16.toString());
            if (p1Var != null) {
                p1Var.a(null);
            }
        }
    }
}
