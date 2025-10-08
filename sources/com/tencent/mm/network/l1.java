package com.tencent.mm.network;

import com.tencent.mars.magicbox.IPxxLogic;
import com.tencent.mm.sdk.platformtools.f8;

/* loaded from: classes11.dex */
public class l1 extends f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f67926h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f67927i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f67928j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f67929k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f67930l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ g1 f67931m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(g1 g1Var, long j16, Integer num, String str, int i16, long j17, String str2, String str3) {
        super(j16, num);
        this.f67931m = g1Var;
        this.f67926h = str;
        this.f67927i = i16;
        this.f67928j = j17;
        this.f67929k = str2;
        this.f67930l = str3;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        g1 g1Var = this.f67931m;
        try {
            g1Var.f67859i.lock(2000L, "MMAutoAuth.uploadFile");
            int iUploadFile = IPxxLogic.uploadFile(this.f67926h, 0, this.f67927i, this.f67928j, this.f67929k, this.f67930l);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "[+] uploadFile triggered, path: %s", this.f67926h);
            g1Var.f67859i.unLock();
            return Integer.valueOf(iUploadFile);
        } catch (Throwable th6) {
            g1Var.f67859i.unLock();
            throw th6;
        }
    }
}
