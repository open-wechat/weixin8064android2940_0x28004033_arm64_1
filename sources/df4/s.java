package df4;

import androidx.lifecycle.c1;
import com.tencent.mm.plugin.wallet.wecoin.model.WecoinEncashKVData;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.j75;
import wq4.kw0;
import wq4.wj2;

/* loaded from: classes6.dex */
public final class s extends c1 {

    /* renamed from: x, reason: collision with root package name */
    public static final p f211046x = new p(null);

    /* renamed from: d, reason: collision with root package name */
    public final int f211047d;

    /* renamed from: p, reason: collision with root package name */
    public boolean f211056p;

    /* renamed from: r, reason: collision with root package name */
    public FinderJumpInfo f211058r;

    /* renamed from: s, reason: collision with root package name */
    public int f211059s;

    /* renamed from: t, reason: collision with root package name */
    public kw0 f211060t;

    /* renamed from: u, reason: collision with root package name */
    public WecoinEncashKVData f211061u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f211062v;

    /* renamed from: e, reason: collision with root package name */
    public final androidx.lifecycle.j0 f211048e = new androidx.lifecycle.j0();

    /* renamed from: f, reason: collision with root package name */
    public final androidx.lifecycle.j0 f211049f = new androidx.lifecycle.j0();

    /* renamed from: g, reason: collision with root package name */
    public final androidx.lifecycle.j0 f211050g = new androidx.lifecycle.j0();

    /* renamed from: h, reason: collision with root package name */
    public final androidx.lifecycle.j0 f211051h = new androidx.lifecycle.j0();

    /* renamed from: i, reason: collision with root package name */
    public final androidx.lifecycle.j0 f211052i = new androidx.lifecycle.j0();

    /* renamed from: m, reason: collision with root package name */
    public final androidx.lifecycle.j0 f211053m = new androidx.lifecycle.j0();

    /* renamed from: n, reason: collision with root package name */
    public final androidx.lifecycle.j0 f211054n = new androidx.lifecycle.j0();

    /* renamed from: o, reason: collision with root package name */
    public final androidx.lifecycle.j0 f211055o = new androidx.lifecycle.j0();

    /* renamed from: q, reason: collision with root package name */
    public String f211057q = "";

    /* renamed from: w, reason: collision with root package name */
    public String f211063w = "";

    public s(int i16) {
        this.f211047d = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object A3(android.app.Activity r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof df4.r
            if (r0 == 0) goto L13
            r0 = r9
            df4.r r0 = (df4.r) r0
            int r1 = r0.f211045g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f211045g = r1
            goto L18
        L13:
            df4.r r0 = new df4.r
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f211043e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f211045g
            r3 = 1
            r4 = 0
            java.lang.String r5 = "MicroMsg.WeCoinIncomeDetailViewModel"
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r8 = r0.f211042d
            df4.s r8 = (df4.s) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L5b
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L36:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.String r9 = "getRealNameAuthRequest"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r9, r4)
            androidx.lifecycle.j0 r9 = r7.f211055o
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            ff4.a.a(r9, r2)
            java.lang.Class<s00.b1> r9 = s00.b1.class
            bv4.m r9 = bv4.n0.c(r9)
            s00.b1 r9 = (s00.b1) r9
            r0.f211042d = r7
            r0.f211045g = r3
            com.tencent.mm.feature.finder.live.j6 r9 = (com.tencent.mm.feature.finder.live.j6) r9
            java.lang.Object r9 = r9.da(r8, r0)
            if (r9 != r1) goto L5a
            return r1
        L5a:
            r8 = r7
        L5b:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            androidx.lifecycle.j0 r0 = r8.f211055o
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            ff4.a.a(r0, r1)
            if (r9 == 0) goto L77
            java.lang.String r9 = "getRealNameAuthRequest succ."
            com.tencent.mm.sdk.platformtools.m2.j(r5, r9, r4)
            androidx.lifecycle.j0 r8 = r8.f211054n
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            r8.postValue(r9)
            goto L8f
        L77:
            java.lang.String r9 = "getRealNameAuthRequest failed."
            com.tencent.mm.sdk.platformtools.m2.j(r5, r9, r4)
            androidx.lifecycle.j0 r8 = r8.f211053m
            df4.a r9 = new df4.a
            r1 = 3
            r2 = -1
            java.lang.String r3 = ""
            r4 = 0
            r5 = 8
            r6 = 0
            r0 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r8.postValue(r9)
        L8f:
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: df4.s.A3(android.app.Activity, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void B3(boolean z16, kw0 prepareInfo) {
        j75 j75Var;
        kotlin.jvm.internal.o.g(prepareInfo, "prepareInfo");
        this.f211060t = prepareInfo;
        this.f211056p = false;
        m2.j("MicroMsg.WeCoinIncomeDetailViewModel", "refreshData use_studio_new_style:" + z16 + ", tips:" + prepareInfo.getString(7), null);
        if (z16) {
            String string = prepareInfo.getString(7);
            if (!(string == null || string.length() == 0)) {
                this.f211056p = true;
            }
        }
        String string2 = prepareInfo.getString(7);
        if (string2 == null) {
            string2 = "";
        }
        this.f211057q = string2;
        this.f211048e.postValue(prepareInfo.getString(1));
        this.f211049f.postValue(Long.valueOf(prepareInfo.getLong(0)));
        this.f211050g.postValue(Long.valueOf(prepareInfo.getLong(2)));
        androidx.lifecycle.j0 j0Var = this.f211051h;
        wj2 wj2Var = (wj2) prepareInfo.getCustom(5);
        if (wj2Var != null) {
            m2.j("MicroMsg.WeCoinIncomeDetailViewModel", "has_realname_auth:" + wj2Var.getBoolean(5) + " appid:" + wj2Var.getString(0) + ", category_id:" + wj2Var.getList(1), null);
            j75Var = new j75();
            j75Var.f402153d = wj2Var.getString(0);
            j75Var.f402154e = wj2Var.getList(1);
            j75Var.f402155f = wj2Var.getInteger(2);
            j75Var.f402156g = wj2Var.getString(3);
            j75Var.f402157h = wj2Var.getString(4);
            j75Var.f402158i = wj2Var.getBoolean(5) ? 2 : 1;
        } else {
            j75Var = null;
        }
        j0Var.postValue(j75Var);
        this.f211058r = (FinderJumpInfo) prepareInfo.getCustom(3);
        this.f211059s = prepareInfo.getInteger(4);
        StringBuilder sb6 = new StringBuilder("getIncomePageInfoRequest encashScene:");
        sb6.append(this.f211059s);
        sb6.append(", encashInterceptJumpInfo: ");
        FinderJumpInfo finderJumpInfo = this.f211058r;
        sb6.append(finderJumpInfo != null ? f211046x.a(finderJumpInfo) : null);
        m2.j("MicroMsg.WeCoinIncomeDetailViewModel", sb6.toString(), null);
    }

    public final void C3(String str, int i16, int i17, int i18, String str2) {
        String str3;
        WecoinEncashKVData wecoinEncashKVData = this.f211061u;
        if (wecoinEncashKVData == null || (str3 = wecoinEncashKVData.f169121e) == null) {
            str3 = "";
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[7];
        objArr[0] = Integer.valueOf(wecoinEncashKVData != null ? wecoinEncashKVData.f169120d : 1);
        objArr[1] = str3;
        objArr[2] = str;
        objArr[3] = Integer.valueOf(i16);
        objArr[4] = Integer.valueOf(i17);
        objArr[5] = Integer.valueOf(i18);
        objArr[6] = str2;
        g0Var.c(22129, objArr);
    }

    public final void D3(int i16) {
        WecoinEncashKVData wecoinEncashKVData = this.f211061u;
        if (wecoinEncashKVData != null) {
            String str = wecoinEncashKVData.f169121e;
            if (str == null) {
                str = "";
            }
            String str2 = wecoinEncashKVData.f169122f;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21655, Integer.valueOf(wecoinEncashKVData.f169120d), str, Integer.valueOf(i16), str2 != null ? str2 : "");
        }
    }
}
