package com.tencent.mm.wallet_core.ui;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import nt0.y9;

/* loaded from: classes10.dex */
public class f1 implements y9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q1[] f200783a;

    public f1(q1[] q1VarArr) {
        this.f200783a = q1VarArr;
    }

    @Override // nt0.y9
    public void a(com.tencent.mm.network.s sVar) throws IOException {
        if (sVar == null || sVar.B() == null) {
            return;
        }
        q1[] q1VarArr = this.f200783a;
        if (q1VarArr == null || q1VarArr.length == 0) {
            m2.s("MicroMsg.WalletBaseUtil ", "hy: kvs is null or length is 0", null);
            return;
        }
        try {
            for (q1 q1Var : q1VarArr) {
                if (q1Var != null) {
                    String str = q1Var.f200859a;
                    if (!x8.K0(str)) {
                        com.tencent.mm.network.o oVarB = sVar.B();
                        Object obj = q1Var.f200860b;
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        new ObjectOutputStream(byteArrayOutputStream).writeObject(obj);
                        oVarB.Z0(str, byteArrayOutputStream.toByteArray());
                    }
                }
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.WalletBaseUtil ", "hy: serialize failed: %s", e16.toString());
        }
    }
}
