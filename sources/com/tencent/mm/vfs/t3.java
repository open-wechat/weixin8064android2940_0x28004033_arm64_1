package com.tencent.mm.vfs;

import java.io.IOException;

/* loaded from: classes10.dex */
public class t3 implements b8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean[] f199869a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q2 f199870b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q2 f199871c;

    public t3(u3 u3Var, boolean[] zArr, q2 q2Var, q2 q2Var2) {
        this.f199869a = zArr;
        this.f199870b = q2Var;
        this.f199871c = q2Var2;
    }

    @Override // com.tencent.mm.vfs.b8
    public boolean accept(Object obj) {
        x1 x1Var = (x1) obj;
        boolean[] zArr = this.f199869a;
        try {
            q2 q2Var = this.f199870b;
            String str = x1Var.f199917a;
            boolean zV = q2Var.v(str, this.f199871c, str);
            zArr[0] = zV;
            return true ^ zV;
        } catch (IOException unused) {
            zArr[0] = false;
            return true;
        }
    }
}
