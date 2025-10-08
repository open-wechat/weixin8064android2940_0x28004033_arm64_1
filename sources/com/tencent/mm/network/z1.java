package com.tencent.mm.network;

import android.os.RemoteException;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.f8;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes11.dex */
public class z1 extends f8 {

    /* renamed from: h */
    public final /* synthetic */ z0 f68048h;

    /* renamed from: i */
    public final /* synthetic */ int f68049i;

    /* renamed from: j */
    public final /* synthetic */ int f68050j;

    /* renamed from: k */
    public final /* synthetic */ String f68051k;

    /* renamed from: l */
    public final /* synthetic */ a2 f68052l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(a2 a2Var, long j16, Object obj, z0 z0Var, int i16, int i17, String str) {
        super(j16, obj);
        this.f68052l = a2Var;
        this.f68048h = z0Var;
        this.f68049i = i16;
        this.f68050j = i17;
        this.f68051k = str;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        try {
            g1.c(this.f68052l.f67837d, this.f68048h, this.f68049i, this.f68050j, this.f68051k);
            return null;
        } catch (RemoteException e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAutoAuth", "exception:%s", c4.c(e16));
            return null;
        }
    }
}
