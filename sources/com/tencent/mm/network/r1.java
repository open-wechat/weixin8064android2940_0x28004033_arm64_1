package com.tencent.mm.network;

import android.os.RemoteException;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.f8;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes11.dex */
public class r1 extends f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ z0 f67989h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ o0 f67990i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f67991j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ g1 f67992k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(g1 g1Var, long j16, Integer num, z0 z0Var, o0 o0Var, int i16) {
        super(j16, num);
        this.f67992k = g1Var;
        this.f67989h = z0Var;
        this.f67990i = o0Var;
        this.f67991j = i16;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        g1 g1Var = this.f67992k;
        try {
            return Integer.valueOf(g1.d(g1Var, this.f67989h, this.f67990i, this.f67991j));
        } catch (RemoteException e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAutoAuth", "exception:%s", c4.c(e16));
            g1Var.f67855e = 0;
            g1Var.f67856f = 0L;
            g1Var.f67857g = 0L;
            g1Var.A = 0L;
            u2.h().i();
            return -1;
        }
    }
}
