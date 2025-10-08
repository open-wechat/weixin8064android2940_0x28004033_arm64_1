package y61;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.HashMap;

/* loaded from: classes15.dex */
public class d {
    public static final d A;
    public static final d B;
    public static final d C;
    public static final d D;
    public static final d E;
    public static final d F;
    public static final d G;
    public static final d H;
    public static final d I;

    /* renamed from: J, reason: collision with root package name */
    public static final d f430172J;
    public static final d K;

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f430173c;

    /* renamed from: d, reason: collision with root package name */
    public static final d f430174d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f430175e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f430176f;

    /* renamed from: g, reason: collision with root package name */
    public static final d f430177g;

    /* renamed from: h, reason: collision with root package name */
    public static final d f430178h;

    /* renamed from: i, reason: collision with root package name */
    public static final d f430179i;

    /* renamed from: j, reason: collision with root package name */
    public static final d f430180j;

    /* renamed from: k, reason: collision with root package name */
    public static final d f430181k;

    /* renamed from: l, reason: collision with root package name */
    public static final d f430182l;

    /* renamed from: m, reason: collision with root package name */
    public static final d f430183m;

    /* renamed from: n, reason: collision with root package name */
    public static final d f430184n;

    /* renamed from: o, reason: collision with root package name */
    public static final d f430185o;

    /* renamed from: p, reason: collision with root package name */
    public static final d f430186p;

    /* renamed from: q, reason: collision with root package name */
    public static final d f430187q;

    /* renamed from: r, reason: collision with root package name */
    public static final d f430188r;

    /* renamed from: s, reason: collision with root package name */
    public static final d f430189s;

    /* renamed from: t, reason: collision with root package name */
    public static final d f430190t;

    /* renamed from: u, reason: collision with root package name */
    public static final d f430191u;

    /* renamed from: v, reason: collision with root package name */
    public static final d f430192v;

    /* renamed from: w, reason: collision with root package name */
    public static final d f430193w;

    /* renamed from: x, reason: collision with root package name */
    public static final d f430194x;

    /* renamed from: y, reason: collision with root package name */
    public static final d f430195y;

    /* renamed from: z, reason: collision with root package name */
    public static final d f430196z;

    /* renamed from: a, reason: collision with root package name */
    public final int f430197a;

    /* renamed from: b, reason: collision with root package name */
    public final String f430198b;

    static {
        HashMap map = new HashMap();
        f430173c = map;
        d dVar = new d(0, "ok");
        f430174d = dVar;
        d dVar2 = new d(10001, "Invalid parameters");
        f430175e = dVar2;
        d dVar3 = new d(10002, "Network unavailable");
        f430176f = dVar3;
        d dVar4 = new d(CodecError.CONFIG_SURFACE_NULL, "NFC not open");
        f430177g = dVar4;
        d dVar5 = new d(CodecError.CONFIG_SURFACE_NOT_VALID, "eSE unsupported");
        f430178h = dVar5;
        d dVar6 = new d(10005, "Internal system error");
        f430179i = dVar6;
        d dVar7 = new d(10006, "Permission not granted");
        f430180j = dVar7;
        d dVar8 = new d(CdnLogic.kMediaTypeFavoriteBigFile, "The wallet account is not logined.");
        f430181k = dVar8;
        d dVar9 = new d(10008, "The card is not supported");
        f430182l = dVar9;
        d dVar10 = new d(10009, "The wallet pay is not default payment application");
        f430183m = dVar10;
        d dVar11 = new d(10010, "NFC is not supported on this device.");
        d dVar12 = new d(CdnLogic.kMediaTypeBeatificFile, "Sign failed");
        d dVar13 = new d(10012, "Time out error.");
        d dVar14 = new d(10013, "The login state is invalid.");
        d dVar15 = new d(10101, "Query CPLC failed");
        f430184n = dVar15;
        d dVar16 = new d(10102, "Total number of card out of max bounds");
        f430185o = dVar16;
        d dVar17 = new d(10103, "The card already issued");
        f430186p = dVar17;
        d dVar18 = new d(10104, "The card is issuing, can not retry issuing");
        f430187q = dVar18;
        d dVar19 = new d(10105, "The Wallet Pay unsupported by this ROM");
        f430188r = dVar19;
        d dVar20 = new d(10106, "The wallet version too low");
        f430189s = dVar20;
        d dVar21 = new d(10107, "The card can not issued");
        f430190t = dVar21;
        d dVar22 = new d(10108, "The issue card service is unavailable");
        f430191u = dVar22;
        d dVar23 = new d(10109, "The recharge service is unavailable");
        f430192v = dVar23;
        d dVar24 = new d(10110, "Check traffic card conditions failed");
        f430193w = dVar24;
        d dVar25 = new d(10201, "Query traffic card info failed");
        f430194x = dVar25;
        d dVar26 = new d(10202, "The card is not issued");
        f430195y = dVar26;
        d dVar27 = new d(10203, "The card is issuing, can retry issuing");
        f430196z = dVar27;
        d dVar28 = new d(10204, "The wallet account is not correct");
        A = dVar28;
        d dVar29 = new d(10205, "The card is shifting.");
        d dVar30 = new d(10206, "The card is deleting, can not perform querying info.");
        B = dVar30;
        d dVar31 = new d(10207, "Card bound by a third party");
        C = dVar31;
        d dVar32 = new d(10301, "Issue card failed");
        D = dVar32;
        d dVar33 = new d(10302, "The orderNo is used");
        E = dVar33;
        d dVar34 = new d(10401, "Recharge traffic card failed");
        F = dVar34;
        d dVar35 = new d(10501, "Set default card failed");
        G = dVar35;
        d dVar36 = new d(10502, "Traffic card already set to default");
        H = dVar36;
        d dVar37 = new d(10601, "Delete card failed.");
        I = dVar37;
        d dVar38 = new d(10602, "The card is deleting.");
        d dVar39 = new d(10603, "Delete service unavailable.");
        f430172J = dVar39;
        K = new d(99999, "Undefined error");
        map.put(0, dVar);
        map.put(10001, dVar2);
        map.put(10002, dVar3);
        map.put(Integer.valueOf(CodecError.CONFIG_SURFACE_NULL), dVar4);
        map.put(Integer.valueOf(CodecError.CONFIG_SURFACE_NOT_VALID), dVar5);
        map.put(10005, dVar6);
        map.put(10006, dVar7);
        map.put(Integer.valueOf(CdnLogic.kMediaTypeFavoriteBigFile), dVar8);
        map.put(10008, dVar9);
        map.put(10009, dVar10);
        map.put(10101, dVar15);
        map.put(10102, dVar16);
        map.put(10103, dVar17);
        map.put(10104, dVar18);
        map.put(10105, dVar19);
        map.put(10106, dVar20);
        map.put(10107, dVar21);
        map.put(10108, dVar22);
        map.put(10109, dVar23);
        map.put(10110, dVar24);
        map.put(10201, dVar25);
        map.put(10202, dVar26);
        map.put(10203, dVar27);
        map.put(10204, dVar28);
        map.put(10301, dVar32);
        map.put(10302, dVar33);
        map.put(10401, dVar34);
        map.put(10501, dVar35);
        map.put(10502, dVar36);
        map.put(10010, dVar11);
        map.put(Integer.valueOf(CdnLogic.kMediaTypeBeatificFile), dVar12);
        map.put(10012, dVar13);
        map.put(10205, dVar29);
        map.put(10013, dVar14);
        map.put(10601, dVar37);
        map.put(10602, dVar38);
        map.put(10603, dVar39);
        map.put(10206, dVar30);
        map.put(10207, dVar31);
    }

    public d(int i16, String str) {
        this.f430197a = i16;
        this.f430198b = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static y61.d a(int r1) {
        /*
            r0 = 10099(0x2773, float:1.4152E-41)
            if (r1 == r0) goto L9f
            r0 = 10101(0x2775, float:1.4155E-41)
            if (r1 == r0) goto L9c
            r0 = 10213(0x27e5, float:1.4311E-41)
            if (r1 == r0) goto L99
            r0 = 10299(0x283b, float:1.4432E-41)
            if (r1 == r0) goto L96
            r0 = 10705(0x29d1, float:1.5001E-41)
            if (r1 == r0) goto L93
            r0 = 10901(0x2a95, float:1.5276E-41)
            if (r1 == r0) goto L90
            r0 = 10207(0x27df, float:1.4303E-41)
            if (r1 == r0) goto L8d
            r0 = 10208(0x27e0, float:1.4304E-41)
            if (r1 == r0) goto L96
            r0 = 10301(0x283d, float:1.4435E-41)
            if (r1 == r0) goto L8a
            r0 = 10302(0x283e, float:1.4436E-41)
            if (r1 == r0) goto L87
            r0 = 10701(0x29cd, float:1.4995E-41)
            if (r1 == r0) goto L84
            r0 = 10702(0x29ce, float:1.4997E-41)
            if (r1 == r0) goto L81
            switch(r1) {
                case 10001: goto L7e;
                case 10002: goto L7b;
                case 10003: goto L78;
                case 10004: goto L75;
                case 10005: goto L75;
                case 10006: goto L72;
                case 10007: goto L6f;
                case 10008: goto L75;
                case 10009: goto L6c;
                case 10010: goto L69;
                default: goto L33;
            }
        L33:
            switch(r1) {
                case 10201: goto L90;
                case 10202: goto L66;
                case 10203: goto L96;
                case 10204: goto L81;
                case 10205: goto L75;
                default: goto L36;
            }
        L36:
            switch(r1) {
                case 10401: goto L63;
                case 10402: goto L60;
                case 10403: goto L5d;
                case 10404: goto L5a;
                case 10405: goto L5a;
                case 10406: goto L57;
                case 10407: goto L54;
                case 10408: goto L57;
                default: goto L39;
            }
        L39:
            switch(r1) {
                case 10501: goto L51;
                case 10502: goto L54;
                case 10503: goto L4e;
                default: goto L3c;
            }
        L3c:
            switch(r1) {
                case 10601: goto L4b;
                case 10602: goto L81;
                case 10603: goto L4e;
                case 10604: goto L4b;
                case 10605: goto L4b;
                case 10606: goto L4b;
                case 10607: goto L4b;
                default: goto L3f;
            }
        L3f:
            switch(r1) {
                case 10801: goto L90;
                case 10802: goto L48;
                case 10803: goto L81;
                case 10804: goto L75;
                case 10805: goto L45;
                default: goto L42;
            }
        L42:
            y61.d r1 = y61.d.K
            return r1
        L45:
            y61.d r1 = y61.d.G
            return r1
        L48:
            y61.d r1 = y61.d.H
            return r1
        L4b:
            y61.d r1 = y61.d.F
            return r1
        L4e:
            y61.d r1 = y61.d.E
            return r1
        L51:
            y61.d r1 = y61.d.D
            return r1
        L54:
            y61.d r1 = y61.d.f430187q
            return r1
        L57:
            y61.d r1 = y61.d.f430186p
            return r1
        L5a:
            y61.d r1 = y61.d.f430185o
            return r1
        L5d:
            y61.d r1 = y61.d.f430190t
            return r1
        L60:
            y61.d r1 = y61.d.f430189s
            return r1
        L63:
            y61.d r1 = y61.d.f430188r
            return r1
        L66:
            y61.d r1 = y61.d.f430196z
            return r1
        L69:
            y61.d r1 = y61.d.f430183m
            return r1
        L6c:
            y61.d r1 = y61.d.f430182l
            return r1
        L6f:
            y61.d r1 = y61.d.f430178h
            return r1
        L72:
            y61.d r1 = y61.d.f430181k
            return r1
        L75:
            y61.d r1 = y61.d.f430180j
            return r1
        L78:
            y61.d r1 = y61.d.f430177g
            return r1
        L7b:
            y61.d r1 = y61.d.f430176f
            return r1
        L7e:
            y61.d r1 = y61.d.f430175e
            return r1
        L81:
            y61.d r1 = y61.d.A
            return r1
        L84:
            y61.d r1 = y61.d.I
            return r1
        L87:
            y61.d r1 = y61.d.f430192v
            return r1
        L8a:
            y61.d r1 = y61.d.f430191u
            return r1
        L8d:
            y61.d r1 = y61.d.B
            return r1
        L90:
            y61.d r1 = y61.d.f430195y
            return r1
        L93:
            y61.d r1 = y61.d.f430172J
            return r1
        L96:
            y61.d r1 = y61.d.f430194x
            return r1
        L99:
            y61.d r1 = y61.d.C
            return r1
        L9c:
            y61.d r1 = y61.d.f430184n
            return r1
        L9f:
            y61.d r1 = y61.d.f430179i
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: y61.d.a(int):y61.d");
    }

    public static d b(int i16) {
        d dVar = (d) f430173c.get(Integer.valueOf(i16));
        return dVar == null ? K : dVar;
    }
}
