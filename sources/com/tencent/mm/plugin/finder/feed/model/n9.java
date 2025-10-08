package com.tencent.mm.plugin.finder.feed.model;

import wq4.a72;
import wq4.al2;
import wq4.hm2;
import wq4.vb5;
import wq4.ws3;

/* loaded from: classes2.dex */
public final class n9 {

    /* renamed from: a */
    public final int f102347a;

    /* renamed from: b */
    public final String f102348b;

    /* renamed from: c */
    public final long f102349c;

    /* renamed from: d */
    public final String f102350d;

    /* renamed from: e */
    public final int f102351e;

    /* renamed from: f */
    public final a72 f102352f;

    /* renamed from: g */
    public final Long f102353g;

    /* renamed from: h */
    public final com.tencent.mm.protobuf.g f102354h;

    /* renamed from: i */
    public final hm2 f102355i;

    /* renamed from: j */
    public final String f102356j;

    /* renamed from: k */
    public final int f102357k;

    /* renamed from: l */
    public final vb5 f102358l;

    /* renamed from: m */
    public final int f102359m;

    /* renamed from: n */
    public final al2 f102360n;

    /* renamed from: o */
    public final String f102361o;

    /* renamed from: p */
    public final long f102362p;

    /* renamed from: q */
    public final com.tencent.mm.protobuf.g f102363q;

    /* renamed from: r */
    public final int f102364r;

    /* renamed from: s */
    public final ws3 f102365s;

    public n9(int i16, String topic, String str, long j16, String str2, int i17, a72 a72Var, Long l16, com.tencent.mm.protobuf.g gVar, hm2 hm2Var, String str3, int i18, vb5 vb5Var, int i19, al2 al2Var, String str4, long j17, com.tencent.mm.protobuf.g gVar2, int i26, ws3 ws3Var, int i27, kotlin.jvm.internal.i iVar) {
        String finderUserName = (i27 & 1024) != 0 ? "" : str3;
        int i28 = (i27 & 2048) != 0 ? -1 : i18;
        vb5 vb5Var2 = (i27 & 4096) != 0 ? null : vb5Var;
        int i29 = (i27 & 8192) != 0 ? 0 : i19;
        String str5 = (32768 & i27) != 0 ? null : str4;
        long j18 = (65536 & i27) != 0 ? 0L : j17;
        com.tencent.mm.protobuf.g gVar3 = (131072 & i27) != 0 ? null : gVar2;
        int i36 = (262144 & i27) == 0 ? i26 : 0;
        ws3 ws3Var2 = (i27 & 524288) == 0 ? ws3Var : null;
        kotlin.jvm.internal.o.g(topic, "topic");
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        this.f102347a = i16;
        this.f102348b = topic;
        this.f102349c = j16;
        this.f102350d = str2;
        this.f102351e = i17;
        this.f102352f = a72Var;
        this.f102353g = l16;
        this.f102354h = gVar;
        this.f102355i = hm2Var;
        this.f102356j = finderUserName;
        this.f102357k = i28;
        this.f102358l = vb5Var2;
        this.f102359m = i29;
        this.f102360n = al2Var;
        this.f102361o = str5;
        this.f102362p = j18;
        this.f102363q = gVar3;
        this.f102364r = i36;
        this.f102365s = ws3Var2;
    }

    public final qp2.u a() {
        qp2.u r5Var;
        int i16 = this.f102347a;
        if (i16 != 1) {
            r5Var = null;
            if (i16 == 2) {
                a72 a72Var = this.f102352f;
                if (a72Var != null) {
                    String string = a72Var.getString(5);
                    if (string == null) {
                        string = "";
                    }
                    r5Var = new g32.r5(string, a72Var.getFloat(0), a72Var.getFloat(1), this.f102353g, this.f102354h, this.f102357k, this.f102358l, this.f102355i, this.f102360n, this.f102361o, this.f102365s);
                }
            } else if (i16 == 3) {
                r5Var = new g32.j5(this.f102354h, this.f102356j);
            } else if (i16 == 4) {
                r5Var = new g32.r5(i16, this.f102362p, this.f102353g, this.f102350d, this.f102351e, this.f102354h, this.f102360n, this.f102361o, this.f102365s);
            } else if (i16 == 5) {
                r5Var = new g32.r5(this.f102348b, this.f102362p, this.f102363q, this.f102353g, this.f102354h, this.f102355i, this.f102360n, (String) null, this.f102365s, 128, (kotlin.jvm.internal.i) null);
            } else if (i16 == 7 || i16 == 12 || i16 == 18 || i16 == 15) {
                int i17 = (i16 != 7 || this.f102351e <= 2) ? i16 : 12;
                long j16 = this.f102362p;
                r5Var = new g32.r5(i17, j16 == 0 ? this.f102349c : j16, this.f102353g, this.f102350d, this.f102351e, this.f102354h, this.f102360n, this.f102361o, this.f102365s);
            } else if (i16 == 16) {
                r5Var = new g32.r5(this.f102348b, this.f102362p, this.f102353g, i16, this.f102354h, this.f102360n, this.f102361o, this.f102356j, null, this.f102363q, this.f102365s, 256, null);
            }
        } else {
            r5Var = new g32.r5(this.f102348b, this.f102353g, this.f102354h, this.f102355i, this.f102360n, this.f102351e, this.f102361o, this.f102364r, this.f102365s);
        }
        if (r5Var instanceof g32.r5) {
            ((g32.r5) r5Var).f235676m = this.f102359m;
        }
        return r5Var;
    }
}
