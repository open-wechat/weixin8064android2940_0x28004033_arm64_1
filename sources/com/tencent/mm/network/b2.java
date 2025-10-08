package com.tencent.mm.network;

import android.os.RemoteException;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.f8;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes11.dex */
public class b2 extends f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ z0 f67840h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f67841i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f67842j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ c2 f67843k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(c2 c2Var, long j16, Object obj, z0 z0Var, int i16, int i17) {
        super(j16, obj);
        this.f67843k = c2Var;
        this.f67840h = z0Var;
        this.f67841i = i16;
        this.f67842j = i17;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        try {
            g1.e(this.f67843k.f67845d, this.f67840h, this.f67841i, this.f67842j);
            return null;
        } catch (RemoteException e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAutoAuth", "exception:%s", c4.c(e16));
            return null;
        }
    }
}
