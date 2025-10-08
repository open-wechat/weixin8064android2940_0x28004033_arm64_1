package com.tencent.mm.plugin.base.stub;

import android.database.MatrixCursor;
import android.net.Uri;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.appbrand.service.r5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import wq4.oc6;

/* loaded from: classes8.dex */
public class w implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f88385d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f88386e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f88387f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f88388g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f88389h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f88390i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f88391m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ MatrixCursor f88392n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f88393o;

    public w(int i16, String str, int i17, String str2, String str3, int i18, boolean z16, MatrixCursor matrixCursor, CountDownLatch countDownLatch) {
        this.f88385d = i16;
        this.f88386e = str;
        this.f88387f = i17;
        this.f88388g = str2;
        this.f88389h = str3;
        this.f88390i = i18;
        this.f88391m = z16;
        this.f88392n = matrixCursor;
        this.f88393o = countDownLatch;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
        Integer numValueOf = Integer.valueOf(i16);
        Integer numValueOf2 = Integer.valueOf(i17);
        int i18 = this.f88385d;
        m2.j("MicroMsg.WXBizLogic", "doMiniProgramTranslateLink, %d, %d, %s, cgiType=%d", numValueOf, numValueOf2, str, Integer.valueOf(i18));
        if (i16 != 0 || i17 != 0) {
            e0.b(false, i18);
            return 0;
        }
        e0.b(true, i18);
        String str2 = ((oc6) oVar.f66621b.f66604a).f406473f;
        Uri uri = Uri.parse(str2);
        uri.getQueryParameter("appid");
        String queryParameter = uri.getQueryParameter("userName");
        String queryParameter2 = uri.getQueryParameter(ConstantsKinda.INTENT_LITEAPP_PATH);
        long jE1 = x8.E1(uri.getQueryParameter("validTime"));
        String str3 = this.f88386e;
        if (!x8.K0(str3)) {
            String strA = z2.a(String.format("%s_%d_%s_%s_%d", str3, Integer.valueOf(this.f88387f), this.f88388g, this.f88389h, Integer.valueOf(this.f88390i)));
            l lVar = new l();
            lVar.f88350b = System.currentTimeMillis();
            lVar.f88349a = str2;
            if (jE1 > 0) {
                lVar.f88351c = jE1 * 1000;
            }
            ((HashMap) e0.f88312a).put(strA, lVar);
        }
        if (i18 != 1) {
            return 0;
        }
        ((f91.h) ((g91.f) bv4.n0.c(g91.f.class))).getClass();
        new f91.n(queryParameter, queryParameter2).j();
        if (this.f88391m) {
            e65.q qVarFa = ((f91.h) ((g91.f) bv4.n0.c(g91.f.class))).fa(queryParameter, queryParameter2, r5.f83597u);
            MatrixCursor matrixCursor = this.f88392n;
            CountDownLatch countDownLatch = this.f88393o;
            ((e65.q) qVarFa.b(new z(matrixCursor, countDownLatch))).p(new y(countDownLatch));
        } else {
            ((f91.h) ((g91.f) bv4.n0.c(g91.f.class))).ga(queryParameter, new v(this));
        }
        return 0;
    }
}
