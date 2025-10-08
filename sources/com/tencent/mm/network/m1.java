package com.tencent.mm.network;

import com.tencent.mars.magicbox.IPxxLogic;
import com.tencent.mm.sdk.platformtools.f8;

/* loaded from: classes11.dex */
public class m1 extends f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f67942h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f67943i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int[] f67944j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f67945k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ long f67946l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f67947m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f67948n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f67949o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ g1 f67950p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(g1 g1Var, long j16, Integer num, int i16, int i17, int[] iArr, boolean z16, long j17, String str, String str2, String str3) {
        super(j16, num);
        this.f67950p = g1Var;
        this.f67942h = i16;
        this.f67943i = i17;
        this.f67944j = iArr;
        this.f67945k = z16;
        this.f67946l = j17;
        this.f67947m = str;
        this.f67948n = str2;
        this.f67949o = str3;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        g1 g1Var = this.f67950p;
        try {
            g1Var.f67859i.lock(2000L, "MMAutoAuth.uploadLog");
            com.tencent.mm.sdk.platformtools.m2.b();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "[+] uploadLog triggered, hours: [%s, %s].", Integer.valueOf(this.f67942h), Integer.valueOf(this.f67943i));
            int iUploadLog = IPxxLogic.uploadLog(0, this.f67944j, this.f67945k, this.f67946l, "", this.f67947m, this.f67942h, this.f67943i, this.f67948n, this.f67949o);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "[+] uploadLog triggered.", null);
            g1Var.f67859i.unLock();
            return Integer.valueOf(iUploadLog);
        } catch (Throwable th6) {
            g1Var.f67859i.unLock();
            throw th6;
        }
    }
}
