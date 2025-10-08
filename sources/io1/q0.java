package io1;

import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;

/* loaded from: classes14.dex */
public final class q0 {
    public long A;
    public long B;
    public long C;
    public long D;
    public long E;
    public long F;
    public long G;
    public long H;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public long f271629J;
    public final StringBuilder K;
    public final StringBuilder L;
    public final StringBuilder M;
    public final StringBuilder N;
    public final StringBuilder O;
    public final StringBuilder P;
    public final StringBuilder Q;
    public final StringBuilder R;
    public final StringBuilder S;
    public final StringBuilder T;
    public final StringBuilder U;
    public final StringBuilder V;
    public final StringBuilder W;
    public final StringBuilder X;
    public final StringBuilder Y;
    public final StringBuilder Z;

    /* renamed from: a, reason: collision with root package name */
    public long f271630a;

    /* renamed from: a0, reason: collision with root package name */
    public final StringBuilder f271631a0;

    /* renamed from: b, reason: collision with root package name */
    public long f271632b;

    /* renamed from: b0, reason: collision with root package name */
    public final StringBuilder f271633b0;

    /* renamed from: c, reason: collision with root package name */
    public long f271634c;

    /* renamed from: d, reason: collision with root package name */
    public long f271635d;

    /* renamed from: e, reason: collision with root package name */
    public long f271636e;

    /* renamed from: f, reason: collision with root package name */
    public long f271637f;

    /* renamed from: g, reason: collision with root package name */
    public long f271638g;

    /* renamed from: h, reason: collision with root package name */
    public long f271639h;

    /* renamed from: i, reason: collision with root package name */
    public long f271640i;

    /* renamed from: j, reason: collision with root package name */
    public long f271641j;

    /* renamed from: k, reason: collision with root package name */
    public long f271642k;

    /* renamed from: l, reason: collision with root package name */
    public long f271643l;

    /* renamed from: m, reason: collision with root package name */
    public long f271644m;

    /* renamed from: n, reason: collision with root package name */
    public long f271645n;

    /* renamed from: o, reason: collision with root package name */
    public long f271646o;

    /* renamed from: p, reason: collision with root package name */
    public long f271647p;

    /* renamed from: q, reason: collision with root package name */
    public long f271648q;

    /* renamed from: r, reason: collision with root package name */
    public long f271649r;

    /* renamed from: s, reason: collision with root package name */
    public long f271650s;

    /* renamed from: t, reason: collision with root package name */
    public long f271651t;

    /* renamed from: u, reason: collision with root package name */
    public long f271652u;

    /* renamed from: v, reason: collision with root package name */
    public long f271653v;

    /* renamed from: w, reason: collision with root package name */
    public long f271654w;

    /* renamed from: x, reason: collision with root package name */
    public long f271655x;

    /* renamed from: y, reason: collision with root package name */
    public long f271656y;

    /* renamed from: z, reason: collision with root package name */
    public long f271657z;

    public q0(long j16, long j17, long j18, long j19, long j26, long j27, long j28, long j29, long j36, long j37, long j38, long j39, long j46, long j47, long j48, long j49, long j56, long j57, long j58, long j59, long j66, long j67, long j68, long j69, long j76, long j77, long j78, long j79, long j86, long j87, long j88, long j89, long j96, long j97, long j98, long j99, StringBuilder sb6, StringBuilder sb7, StringBuilder sb8, StringBuilder sb9, StringBuilder sb10, StringBuilder sb11, StringBuilder sb12, StringBuilder sb13, StringBuilder sb14, StringBuilder sb15, StringBuilder sb16, StringBuilder sb17, StringBuilder sb18, StringBuilder sb19, StringBuilder sb20, StringBuilder sb21, StringBuilder sb22, StringBuilder sb23, int i16, int i17, kotlin.jvm.internal.i iVar) {
        long j100;
        StringBuilder sendCompressedVideoFileSizeList;
        long j101;
        StringBuilder recvVoiceFileSizeList;
        long j102 = (i16 & 1) != 0 ? 0L : j16;
        long j103 = (i16 & 2) != 0 ? 0L : j17;
        long j104 = (i16 & 4) != 0 ? 0L : j18;
        long j105 = (i16 & 8) != 0 ? 0L : j19;
        long j106 = (i16 & 16) != 0 ? 0L : j26;
        long j107 = (i16 & 32) != 0 ? 0L : j27;
        long j108 = (i16 & 64) != 0 ? 0L : j28;
        long j109 = (i16 & 128) != 0 ? 0L : j29;
        long j110 = (i16 & 256) != 0 ? 0L : j36;
        long j111 = (i16 & 512) != 0 ? 0L : j37;
        long j112 = (i16 & 1024) != 0 ? 0L : j38;
        long j113 = (i16 & 2048) != 0 ? 0L : j39;
        long j114 = (i16 & 4096) != 0 ? 0L : j46;
        long j115 = (i16 & 8192) != 0 ? 0L : j47;
        long j116 = (i16 & 16384) != 0 ? 0L : j48;
        long j117 = (i16 & 32768) != 0 ? 0L : j49;
        long j118 = (i16 & 65536) != 0 ? 0L : j56;
        long j119 = (i16 & 131072) != 0 ? 0L : j57;
        long j120 = (i16 & 262144) != 0 ? 0L : j58;
        long j121 = (i16 & 524288) != 0 ? 0L : j59;
        long j122 = (i16 & 1048576) != 0 ? 0L : j66;
        long j123 = (i16 & 2097152) != 0 ? 0L : j67;
        long j124 = (i16 & 4194304) != 0 ? 0L : j68;
        long j125 = (i16 & 8388608) != 0 ? 0L : j69;
        long j126 = (i16 & TPMediaCodecProfileLevel.HEVCMainTierLevel62) != 0 ? 0L : j76;
        long j127 = (i16 & TPMediaCodecProfileLevel.HEVCHighTierLevel62) != 0 ? 0L : j77;
        long j128 = (i16 & 67108864) != 0 ? 0L : j78;
        long j129 = (i16 & 134217728) != 0 ? 0L : j79;
        long j130 = (i16 & 268435456) != 0 ? 0L : j86;
        long j131 = (i16 & 536870912) != 0 ? 0L : j87;
        long j132 = (i16 & 1073741824) != 0 ? 0L : j88;
        long j133 = (i16 & Integer.MIN_VALUE) != 0 ? 0L : j89;
        long j134 = (i17 & 1) != 0 ? 0L : j96;
        long j135 = (i17 & 2) != 0 ? 0L : j97;
        long j136 = (i17 & 4) != 0 ? 0L : j98;
        long j137 = (i17 & 8) != 0 ? 0L : j99;
        StringBuilder sendImageThumbFileSizeList = (i17 & 16) != 0 ? new StringBuilder() : sb6;
        StringBuilder sb24 = (i17 & 32) != 0 ? new StringBuilder() : sb7;
        StringBuilder sb25 = (i17 & 64) != 0 ? new StringBuilder() : sb8;
        StringBuilder recvAttachmentFileSizeList = (i17 & 128) != 0 ? new StringBuilder() : sb9;
        long j138 = j107;
        StringBuilder sendHdImageFileSizeList = (i17 & 256) != 0 ? new StringBuilder() : sb10;
        StringBuilder recvHdImageFileSizeList = (i17 & 512) != 0 ? new StringBuilder() : sb11;
        long j139 = j106;
        StringBuilder sendMidImageFileSizeList = (i17 & 1024) != 0 ? new StringBuilder() : sb12;
        StringBuilder recvMidImageFileSizeList = (i17 & 2048) != 0 ? new StringBuilder() : sb13;
        long j140 = j105;
        StringBuilder sendVideoThumbFileSizeList = (i17 & 4096) != 0 ? new StringBuilder() : sb14;
        StringBuilder recvVideoThumbFileSizeList = (i17 & 8192) != 0 ? new StringBuilder() : sb15;
        long j141 = j104;
        StringBuilder sendHdVideoFileSizeList = (i17 & 16384) != 0 ? new StringBuilder() : sb16;
        StringBuilder recvHdVideoFileSizeList = (32768 & i17) != 0 ? new StringBuilder() : sb17;
        if ((i17 & 65536) != 0) {
            j100 = j103;
            sendCompressedVideoFileSizeList = new StringBuilder();
        } else {
            j100 = j103;
            sendCompressedVideoFileSizeList = sb18;
        }
        StringBuilder recvCompressedVideoFileSizeList = (i17 & 131072) != 0 ? new StringBuilder() : sb19;
        StringBuilder sendVoiceFileSizeList = (i17 & 262144) != 0 ? new StringBuilder() : sb20;
        if ((i17 & 524288) != 0) {
            j101 = j102;
            recvVoiceFileSizeList = new StringBuilder();
        } else {
            j101 = j102;
            recvVoiceFileSizeList = sb21;
        }
        StringBuilder sendRecordFileSizeList = (i17 & 1048576) != 0 ? new StringBuilder() : sb22;
        StringBuilder recvRecordFileSizeList = (i17 & 2097152) != 0 ? new StringBuilder() : sb23;
        kotlin.jvm.internal.o.g(sendImageThumbFileSizeList, "sendImageThumbFileSizeList");
        StringBuilder sb26 = sendImageThumbFileSizeList;
        StringBuilder recvImageThumbFileSizeList = sb24;
        kotlin.jvm.internal.o.g(recvImageThumbFileSizeList, "recvImageThumbFileSizeList");
        StringBuilder sendAttachmentFileSizeList = sb25;
        kotlin.jvm.internal.o.g(sendAttachmentFileSizeList, "sendAttachmentFileSizeList");
        kotlin.jvm.internal.o.g(recvAttachmentFileSizeList, "recvAttachmentFileSizeList");
        kotlin.jvm.internal.o.g(sendHdImageFileSizeList, "sendHdImageFileSizeList");
        kotlin.jvm.internal.o.g(recvHdImageFileSizeList, "recvHdImageFileSizeList");
        kotlin.jvm.internal.o.g(sendMidImageFileSizeList, "sendMidImageFileSizeList");
        kotlin.jvm.internal.o.g(recvMidImageFileSizeList, "recvMidImageFileSizeList");
        kotlin.jvm.internal.o.g(sendVideoThumbFileSizeList, "sendVideoThumbFileSizeList");
        kotlin.jvm.internal.o.g(recvVideoThumbFileSizeList, "recvVideoThumbFileSizeList");
        kotlin.jvm.internal.o.g(sendHdVideoFileSizeList, "sendHdVideoFileSizeList");
        kotlin.jvm.internal.o.g(recvHdVideoFileSizeList, "recvHdVideoFileSizeList");
        kotlin.jvm.internal.o.g(sendCompressedVideoFileSizeList, "sendCompressedVideoFileSizeList");
        kotlin.jvm.internal.o.g(recvCompressedVideoFileSizeList, "recvCompressedVideoFileSizeList");
        kotlin.jvm.internal.o.g(sendVoiceFileSizeList, "sendVoiceFileSizeList");
        kotlin.jvm.internal.o.g(recvVoiceFileSizeList, "recvVoiceFileSizeList");
        kotlin.jvm.internal.o.g(sendRecordFileSizeList, "sendRecordFileSizeList");
        kotlin.jvm.internal.o.g(recvRecordFileSizeList, "recvRecordFileSizeList");
        this.f271630a = j101;
        this.f271632b = j100;
        this.f271634c = j141;
        this.f271635d = j140;
        this.f271636e = j139;
        this.f271637f = j138;
        this.f271638g = j108;
        this.f271639h = j109;
        this.f271640i = j110;
        this.f271641j = j111;
        this.f271642k = j112;
        this.f271643l = j113;
        this.f271644m = j114;
        this.f271645n = j115;
        this.f271646o = j116;
        this.f271647p = j117;
        this.f271648q = j118;
        this.f271649r = j119;
        this.f271650s = j120;
        this.f271651t = j121;
        this.f271652u = j122;
        this.f271653v = j123;
        this.f271654w = j124;
        this.f271655x = j125;
        this.f271656y = j126;
        this.f271657z = j127;
        this.A = j128;
        this.B = j129;
        this.C = j130;
        this.D = j131;
        this.E = j132;
        this.F = j133;
        this.G = j134;
        this.H = j135;
        this.I = j136;
        this.f271629J = j137;
        this.K = sb26;
        this.L = recvImageThumbFileSizeList;
        this.M = sendAttachmentFileSizeList;
        this.N = recvAttachmentFileSizeList;
        this.O = sendHdImageFileSizeList;
        this.P = recvHdImageFileSizeList;
        this.Q = sendMidImageFileSizeList;
        this.R = recvMidImageFileSizeList;
        this.S = sendVideoThumbFileSizeList;
        this.T = recvVideoThumbFileSizeList;
        this.U = sendHdVideoFileSizeList;
        this.V = recvHdVideoFileSizeList;
        this.W = sendCompressedVideoFileSizeList;
        this.X = recvCompressedVideoFileSizeList;
        this.Y = sendVoiceFileSizeList;
        this.Z = recvVoiceFileSizeList;
        this.f271631a0 = sendRecordFileSizeList;
        this.f271633b0 = recvRecordFileSizeList;
    }

    public final StringBuilder A() {
        return this.Z;
    }

    public final long B() {
        return this.f271656y;
    }

    public final long C() {
        return this.f271657z;
    }

    public final StringBuilder D() {
        return this.M;
    }

    public final long E() {
        return this.f271648q;
    }

    public final long F() {
        return this.f271649r;
    }

    public final StringBuilder G() {
        return this.W;
    }

    public final long H() {
        return this.f271630a;
    }

    public final long I() {
        return this.f271632b;
    }

    public final StringBuilder J() {
        return this.O;
    }

    public final long K() {
        return this.f271644m;
    }

    public final long L() {
        return this.f271645n;
    }

    public final StringBuilder M() {
        return this.U;
    }

    public final StringBuilder N() {
        return this.K;
    }

    public final long O() {
        return this.f271636e;
    }

    public final long P() {
        return this.f271637f;
    }

    public final StringBuilder Q() {
        return this.Q;
    }

    public final long R() {
        return this.G;
    }

    public final long S() {
        return this.H;
    }

    public final StringBuilder T() {
        return this.f271631a0;
    }

    public final long U() {
        return this.f271640i;
    }

    public final long V() {
        return this.f271641j;
    }

    public final long W() {
        return this.f271652u;
    }

    public final long X() {
        return this.f271653v;
    }

    public final StringBuilder Y() {
        return this.S;
    }

    public final long Z() {
        return this.C;
    }

    public final long a() {
        return this.A;
    }

    public final long a0() {
        return this.D;
    }

    public final long b() {
        return this.B;
    }

    public final StringBuilder b0() {
        return this.Y;
    }

    public final StringBuilder c() {
        return this.N;
    }

    public final long d() {
        return this.f271650s;
    }

    public final long e() {
        return this.f271651t;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return this.f271630a == q0Var.f271630a && this.f271632b == q0Var.f271632b && this.f271634c == q0Var.f271634c && this.f271635d == q0Var.f271635d && this.f271636e == q0Var.f271636e && this.f271637f == q0Var.f271637f && this.f271638g == q0Var.f271638g && this.f271639h == q0Var.f271639h && this.f271640i == q0Var.f271640i && this.f271641j == q0Var.f271641j && this.f271642k == q0Var.f271642k && this.f271643l == q0Var.f271643l && this.f271644m == q0Var.f271644m && this.f271645n == q0Var.f271645n && this.f271646o == q0Var.f271646o && this.f271647p == q0Var.f271647p && this.f271648q == q0Var.f271648q && this.f271649r == q0Var.f271649r && this.f271650s == q0Var.f271650s && this.f271651t == q0Var.f271651t && this.f271652u == q0Var.f271652u && this.f271653v == q0Var.f271653v && this.f271654w == q0Var.f271654w && this.f271655x == q0Var.f271655x && this.f271656y == q0Var.f271656y && this.f271657z == q0Var.f271657z && this.A == q0Var.A && this.B == q0Var.B && this.C == q0Var.C && this.D == q0Var.D && this.E == q0Var.E && this.F == q0Var.F && this.G == q0Var.G && this.H == q0Var.H && this.I == q0Var.I && this.f271629J == q0Var.f271629J && kotlin.jvm.internal.o.b(this.K, q0Var.K) && kotlin.jvm.internal.o.b(this.L, q0Var.L) && kotlin.jvm.internal.o.b(this.M, q0Var.M) && kotlin.jvm.internal.o.b(this.N, q0Var.N) && kotlin.jvm.internal.o.b(this.O, q0Var.O) && kotlin.jvm.internal.o.b(this.P, q0Var.P) && kotlin.jvm.internal.o.b(this.Q, q0Var.Q) && kotlin.jvm.internal.o.b(this.R, q0Var.R) && kotlin.jvm.internal.o.b(this.S, q0Var.S) && kotlin.jvm.internal.o.b(this.T, q0Var.T) && kotlin.jvm.internal.o.b(this.U, q0Var.U) && kotlin.jvm.internal.o.b(this.V, q0Var.V) && kotlin.jvm.internal.o.b(this.W, q0Var.W) && kotlin.jvm.internal.o.b(this.X, q0Var.X) && kotlin.jvm.internal.o.b(this.Y, q0Var.Y) && kotlin.jvm.internal.o.b(this.Z, q0Var.Z) && kotlin.jvm.internal.o.b(this.f271631a0, q0Var.f271631a0) && kotlin.jvm.internal.o.b(this.f271633b0, q0Var.f271633b0);
    }

    public final StringBuilder f() {
        return this.X;
    }

    public final long g() {
        return this.f271634c;
    }

    public final long h() {
        return this.f271635d;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((Long.hashCode(this.f271630a) * 31) + Long.hashCode(this.f271632b)) * 31) + Long.hashCode(this.f271634c)) * 31) + Long.hashCode(this.f271635d)) * 31) + Long.hashCode(this.f271636e)) * 31) + Long.hashCode(this.f271637f)) * 31) + Long.hashCode(this.f271638g)) * 31) + Long.hashCode(this.f271639h)) * 31) + Long.hashCode(this.f271640i)) * 31) + Long.hashCode(this.f271641j)) * 31) + Long.hashCode(this.f271642k)) * 31) + Long.hashCode(this.f271643l)) * 31) + Long.hashCode(this.f271644m)) * 31) + Long.hashCode(this.f271645n)) * 31) + Long.hashCode(this.f271646o)) * 31) + Long.hashCode(this.f271647p)) * 31) + Long.hashCode(this.f271648q)) * 31) + Long.hashCode(this.f271649r)) * 31) + Long.hashCode(this.f271650s)) * 31) + Long.hashCode(this.f271651t)) * 31) + Long.hashCode(this.f271652u)) * 31) + Long.hashCode(this.f271653v)) * 31) + Long.hashCode(this.f271654w)) * 31) + Long.hashCode(this.f271655x)) * 31) + Long.hashCode(this.f271656y)) * 31) + Long.hashCode(this.f271657z)) * 31) + Long.hashCode(this.A)) * 31) + Long.hashCode(this.B)) * 31) + Long.hashCode(this.C)) * 31) + Long.hashCode(this.D)) * 31) + Long.hashCode(this.E)) * 31) + Long.hashCode(this.F)) * 31) + Long.hashCode(this.G)) * 31) + Long.hashCode(this.H)) * 31) + Long.hashCode(this.I)) * 31) + Long.hashCode(this.f271629J)) * 31) + this.K.hashCode()) * 31) + this.L.hashCode()) * 31) + this.M.hashCode()) * 31) + this.N.hashCode()) * 31) + this.O.hashCode()) * 31) + this.P.hashCode()) * 31) + this.Q.hashCode()) * 31) + this.R.hashCode()) * 31) + this.S.hashCode()) * 31) + this.T.hashCode()) * 31) + this.U.hashCode()) * 31) + this.V.hashCode()) * 31) + this.W.hashCode()) * 31) + this.X.hashCode()) * 31) + this.Y.hashCode()) * 31) + this.Z.hashCode()) * 31) + this.f271631a0.hashCode()) * 31) + this.f271633b0.hashCode();
    }

    public final StringBuilder i() {
        return this.P;
    }

    public final long j() {
        return this.f271646o;
    }

    public final long k() {
        return this.f271647p;
    }

    public final StringBuilder l() {
        return this.V;
    }

    public final StringBuilder m() {
        return this.L;
    }

    public final long n() {
        return this.f271638g;
    }

    public final long o() {
        return this.f271639h;
    }

    public final StringBuilder p() {
        return this.R;
    }

    public final long q() {
        return this.I;
    }

    public final long r() {
        return this.f271629J;
    }

    public final StringBuilder s() {
        return this.f271633b0;
    }

    public final long t() {
        return this.f271642k;
    }

    public String toString() {
        return "C2CFileReportData(sendHdImageFileCount=" + this.f271630a + ", sendHdImageFileSize=" + this.f271632b + ", recvHdImageFileCount=" + this.f271634c + ", recvHdImageFileSize=" + this.f271635d + ", sendMidImageFileCount=" + this.f271636e + ", sendMidImageFileSize=" + this.f271637f + ", recvMidImageFileCount=" + this.f271638g + ", recvMidImageFileSize=" + this.f271639h + ", sendThumbImageFileCount=" + this.f271640i + ", sendThumbImageFileSize=" + this.f271641j + ", recvThumbImageFileCount=" + this.f271642k + ", recvThumbImageFileSize=" + this.f271643l + ", sendHdVideoFileCount=" + this.f271644m + ", sendHdVideoFileSize=" + this.f271645n + ", recvHdVideoFileCount=" + this.f271646o + ", recvHdVideoFileSize=" + this.f271647p + ", sendCompressedVideoFileCount=" + this.f271648q + ", sendCompressedVideoFileSize=" + this.f271649r + ", recvCompressedVideoFileCount=" + this.f271650s + ", recvCompressedVideoFileSize=" + this.f271651t + ", sendThumbVideoFileCount=" + this.f271652u + ", sendThumbVideoFileSize=" + this.f271653v + ", recvThumbVideoFileCount=" + this.f271654w + ", recvThumbVideoFileSize=" + this.f271655x + ", sendAttachmentFileCount=" + this.f271656y + ", sendAttachmentFileSize=" + this.f271657z + ", recvAttachmentFileCount=" + this.A + ", recvAttachmentFileSize=" + this.B + ", sendVoiceFileCount=" + this.C + ", sendVoiceFileSize=" + this.D + ", recvVoiceFileCount=" + this.E + ", recvVoiceFileSize=" + this.F + ", sendRecordFileCount=" + this.G + ", sendRecordFileSize=" + this.H + ", recvRecordFileCount=" + this.I + ", recvRecordFileSize=" + this.f271629J + ", sendImageThumbFileSizeList=" + ((Object) this.K) + ", recvImageThumbFileSizeList=" + ((Object) this.L) + ", sendAttachmentFileSizeList=" + ((Object) this.M) + ", recvAttachmentFileSizeList=" + ((Object) this.N) + ", sendHdImageFileSizeList=" + ((Object) this.O) + ", recvHdImageFileSizeList=" + ((Object) this.P) + ", sendMidImageFileSizeList=" + ((Object) this.Q) + ", recvMidImageFileSizeList=" + ((Object) this.R) + ", sendVideoThumbFileSizeList=" + ((Object) this.S) + ", recvVideoThumbFileSizeList=" + ((Object) this.T) + ", sendHdVideoFileSizeList=" + ((Object) this.U) + ", recvHdVideoFileSizeList=" + ((Object) this.V) + ", sendCompressedVideoFileSizeList=" + ((Object) this.W) + ", recvCompressedVideoFileSizeList=" + ((Object) this.X) + ", sendVoiceFileSizeList=" + ((Object) this.Y) + ", recvVoiceFileSizeList=" + ((Object) this.Z) + ", sendRecordFileSizeList=" + ((Object) this.f271631a0) + ", recvRecordFileSizeList=" + ((Object) this.f271633b0) + ')';
    }

    public final long u() {
        return this.f271643l;
    }

    public final long v() {
        return this.f271654w;
    }

    public final long w() {
        return this.f271655x;
    }

    public final StringBuilder x() {
        return this.T;
    }

    public final long y() {
        return this.E;
    }

    public final long z() {
        return this.F;
    }
}
