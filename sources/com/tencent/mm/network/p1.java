package com.tencent.mm.network;

import android.os.RemoteException;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.f8;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes11.dex */
public class p1 extends f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f67981h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ g1 f67982i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(g1 g1Var, long j16, Object obj, int i16) {
        super(j16, obj);
        this.f67982i = g1Var;
        this.f67981h = i16;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        try {
            g1.g(this.f67982i, this.f67981h);
            return null;
        } catch (RemoteException e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAutoAuth", "exception:%s", c4.c(e16));
            return null;
        }
    }
}
