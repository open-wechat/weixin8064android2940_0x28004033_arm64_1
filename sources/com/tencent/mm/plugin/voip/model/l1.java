package com.tencent.mm.plugin.voip.model;

import java.util.Arrays;

/* loaded from: classes13.dex */
public class l1 {
    public int A;
    public long B;
    public long C;
    public long D;
    public long E;
    public long F;
    public long G;
    public long H;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public long f166662J;
    public long K;
    public long L;
    public long M;
    public long N;
    public long O;
    public long P;
    public long Q;
    public long R;
    public long S;
    public long T;
    public long U;
    public long W;

    /* renamed from: a, reason: collision with root package name */
    public int f166663a;

    /* renamed from: a0, reason: collision with root package name */
    public String f166664a0;

    /* renamed from: b, reason: collision with root package name */
    public int f166665b;

    /* renamed from: c, reason: collision with root package name */
    public int f166666c;

    /* renamed from: d, reason: collision with root package name */
    public int f166667d;

    /* renamed from: e, reason: collision with root package name */
    public byte f166668e;

    /* renamed from: f, reason: collision with root package name */
    public byte f166669f;

    /* renamed from: g, reason: collision with root package name */
    public byte f166670g;

    /* renamed from: h, reason: collision with root package name */
    public byte f166671h;

    /* renamed from: i, reason: collision with root package name */
    public byte f166672i;

    /* renamed from: j, reason: collision with root package name */
    public byte f166673j;

    /* renamed from: k, reason: collision with root package name */
    public int f166674k;

    /* renamed from: m, reason: collision with root package name */
    public int f166676m;

    /* renamed from: n, reason: collision with root package name */
    public int f166677n;

    /* renamed from: o, reason: collision with root package name */
    public int f166678o;

    /* renamed from: p, reason: collision with root package name */
    public int f166679p;

    /* renamed from: q, reason: collision with root package name */
    public int f166680q;

    /* renamed from: r, reason: collision with root package name */
    public int f166681r;

    /* renamed from: s, reason: collision with root package name */
    public int f166682s;

    /* renamed from: t, reason: collision with root package name */
    public int f166683t;

    /* renamed from: u, reason: collision with root package name */
    public int f166684u;

    /* renamed from: v, reason: collision with root package name */
    public int f166685v;

    /* renamed from: w, reason: collision with root package name */
    public int f166686w;

    /* renamed from: x, reason: collision with root package name */
    public int f166687x;

    /* renamed from: y, reason: collision with root package name */
    public int f166688y;

    /* renamed from: z, reason: collision with root package name */
    public int f166689z;

    /* renamed from: l, reason: collision with root package name */
    public long f166675l = 0;
    public final long[] V = new long[6];
    public long X = 0;
    public long Y = 0;
    public int Z = 0;

    public l1() {
        f();
    }

    public void a() {
        if (this.f166662J == 0) {
            this.f166686w = 0;
        } else {
            this.f166686w = (int) (System.currentTimeMillis() - this.f166662J);
        }
        nd4.d0.c("MicroMsg.VoipDailReport", "devin:answerInvite current:" + System.currentTimeMillis());
        nd4.d0.c("MicroMsg.VoipDailReport", "devin:answerInvite:" + this.f166686w);
    }

    public void b() {
        this.B = System.currentTimeMillis();
        nd4.d0.c("MicroMsg.VoipDailReport", "devin:beginTalk:" + this.B);
    }

    public void c() {
        if (this.f166675l == 0) {
            this.f166683t = 0;
        } else {
            this.f166683t = (int) (System.currentTimeMillis() - this.f166675l);
        }
        nd4.d0.c("MicroMsg.VoipDailReport", "devin:beginTime:" + this.f166675l + ", CurrentTime: " + System.currentTimeMillis());
        StringBuilder sb6 = new StringBuilder("devin:endNewDial:");
        sb6.append(this.f166683t);
        nd4.d0.c("MicroMsg.VoipDailReport", sb6.toString());
    }

    public String d() {
        return "," + ((int) this.f166673j);
    }

    public void e() {
        if (0 == this.F) {
            this.F = System.currentTimeMillis();
            nd4.d0.c("MicroMsg.VoipDailReport", "rudp accept received timestamp:" + this.F);
        }
    }

    public void f() {
        this.B = 0L;
        this.H = 0L;
        this.I = 0L;
        this.f166662J = 0L;
        this.S = 0L;
        this.T = 0L;
        this.U = 0L;
        this.C = 0L;
        this.D = 0L;
        this.F = 0L;
        this.E = 0L;
        this.G = 0L;
        this.K = 0L;
        this.L = 0L;
        this.M = 0L;
        this.N = 0L;
        this.O = 0L;
        this.P = 0L;
        this.Q = 0L;
        this.R = 0L;
        this.f166676m = 0;
        this.f166677n = 0;
        this.f166678o = 0;
        this.f166679p = 0;
        this.f166680q = 0;
        this.f166681r = 0;
        this.f166682s = 0;
        this.f166683t = 0;
        this.f166684u = 0;
        this.f166685v = 0;
        this.f166686w = 0;
        this.f166687x = 0;
        this.f166688y = 0;
        this.f166689z = 0;
        this.A = 0;
        Arrays.fill(this.V, 0L);
    }

    public void g(long j16) {
        if (j16 > 800000000) {
            return;
        }
        long[] jArr = this.V;
        if (0 <= j16 && j16 <= 500) {
            jArr[0] = jArr[0] + 1;
            return;
        }
        if (500 < j16 && j16 <= 1000) {
            jArr[1] = jArr[1] + 1;
            return;
        }
        if (1000 < j16 && j16 <= 2000) {
            jArr[2] = jArr[2] + 1;
            return;
        }
        if (2000 < j16 && j16 <= 4000) {
            jArr[3] = jArr[3] + 1;
        } else if (4000 >= j16 || j16 > 8000) {
            jArr[5] = jArr[5] + 1;
        } else {
            jArr[4] = jArr[4] + 1;
        }
    }
}
