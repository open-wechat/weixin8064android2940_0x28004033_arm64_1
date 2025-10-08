package com.tencent.mm.wallet_core.ui;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.ByteArrayInputStream;
import java.io.ObjectInputStream;
import java.util.HashMap;
import nt0.y9;

/* loaded from: classes4.dex */
public class i1 implements y9 {

    /* renamed from: a */
    public final /* synthetic */ String[] f200833a;

    /* renamed from: b */
    public final /* synthetic */ n1 f200834b;

    public i1(String[] strArr, n1 n1Var) {
        this.f200833a = strArr;
        this.f200834b = n1Var;
    }

    @Override // nt0.y9
    public void a(com.tencent.mm.network.s sVar) {
        n1 n1Var = this.f200834b;
        if (sVar == null || sVar.B() == null) {
            return;
        }
        String[] strArr = this.f200833a;
        if (strArr == null || strArr.length == 0) {
            m2.s("MicroMsg.WalletBaseUtil ", "hy: keys is null", null);
            return;
        }
        HashMap map = new HashMap();
        for (String str : strArr) {
            try {
                if (x8.K0(str)) {
                    m2.e("MicroMsg.WalletBaseUtil ", "hy: key is null", null);
                } else {
                    byte[] bArrS = sVar.B().s(str);
                    if (bArrS != null) {
                        map.put(str, new ObjectInputStream(new ByteArrayInputStream(bArrS)).readObject());
                    }
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.WalletBaseUtil ", "hy: deserialize failed: %s", e16.toString());
                if (n1Var != null) {
                    n1Var.a(null);
                    return;
                }
                return;
            }
        }
        if (n1Var != null) {
            n1Var.a(map);
        }
    }
}
