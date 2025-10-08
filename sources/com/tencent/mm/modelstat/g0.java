package com.tencent.mm.modelstat;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import rg0.j1;
import wq4.t75;

/* loaded from: classes8.dex */
public class g0 implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t75 f67373d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String[] f67374e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f67375f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f67376g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f67377h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f67378i;

    public g0(long j16, t75 t75Var, String[] strArr, float f16, float f17, int i16, long j17) {
        this.f67373d = t75Var;
        this.f67374e = strArr;
        this.f67375f = f16;
        this.f67376g = f17;
        this.f67377h = i16;
        this.f67378i = j17;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
        String str2;
        boolean z16 = x8.f182599a;
        System.currentTimeMillis();
        String str3 = this.f67373d.f410545m;
        if (i16 != 0 || i17 != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - l0.f67397h;
            if (jCurrentTimeMillis > 600000 || jCurrentTimeMillis < 0) {
                jCurrentTimeMillis = 0;
            }
            ql3.f fVar = ql3.f.INSTANCE;
            StringBuilder sb6 = new StringBuilder();
            String[] strArr = this.f67374e;
            sb6.append(strArr[0]);
            sb6.append("1,");
            sb6.append(this.f67375f);
            sb6.append(",");
            sb6.append(this.f67376g);
            sb6.append(",");
            sb6.append(this.f67377h);
            sb6.append(",");
            sb6.append(this.f67378i);
            sb6.append(",");
            if (vs4.c.f385905a) {
                str2 = "1";
            } else {
                str2 = "" + jCurrentTimeMillis;
            }
            sb6.append(str2);
            sb6.append(",");
            sb6.append(strArr[1]);
            sb6.append(",");
            sb6.append(strArr[2]);
            sb6.append(",");
            sb6.append(strArr[3]);
            fVar.kvStat(11747, sb6.toString());
        }
        j1.u().d().x(y2.USERINFO_REPORTNETTYPE_LASTREPORT_LONG, Long.valueOf(System.currentTimeMillis()));
        return 0;
    }
}
