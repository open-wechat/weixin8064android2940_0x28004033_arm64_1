package com.tencent.mm.flutter.plugin.proto;

import androidx.exifinterface.media.ExifInterface;
import com.google.protobuf.d4;
import com.google.protobuf.j6;
import com.google.protobuf.r3;

/* loaded from: classes14.dex */
public abstract class l0 {

    /* renamed from: a */
    public static final r3 f64024a;

    /* renamed from: b */
    public static final j6 f64025b;

    /* renamed from: c */
    public static final r3 f64026c;

    /* renamed from: d */
    public static final j6 f64027d;

    /* renamed from: e */
    public static final r3 f64028e;

    /* renamed from: f */
    public static final j6 f64029f;

    /* renamed from: g */
    public static final r3 f64030g;

    /* renamed from: h */
    public static final j6 f64031h;

    /* renamed from: i */
    public static final r3 f64032i;

    /* renamed from: j */
    public static final j6 f64033j;

    /* renamed from: k */
    public static final r3 f64034k;

    /* renamed from: l */
    public static final j6 f64035l;

    /* renamed from: m */
    public static final r3 f64036m;

    /* renamed from: n */
    public static final j6 f64037n;

    /* renamed from: o */
    public static final r3 f64038o;

    /* renamed from: p */
    public static final j6 f64039p;

    /* renamed from: q */
    public static final r3 f64040q;

    /* renamed from: r */
    public static final j6 f64041r;

    /* renamed from: s */
    public static final r3 f64042s;

    /* renamed from: t */
    public static final j6 f64043t;

    static {
        d4 d4VarN = d4.n(new String[]{"\n\u0017magic_scl_biz_api.proto\u0012#com.tencent.mm.flutter.plugin.proto\"N\n\u0012MBFrameSetPosition\u0012\f\n\u0004left\u0018\u0001 \u0002(\u0005\u0012\u000b\n\u0003top\u0018\u0002 \u0002(\u0005\u0012\r\n\u0005width\u0018\u0003 \u0002(\u0005\u0012\u000e\n\u0006height\u0018\u0004 \u0002(\u0005\"\u00ba\u0001\n\u0013MBApiInsertFrameSet\u0012\u000e\n\u0006viewId\u0018\u0001 \u0002(\u0005\u0012\u0014\n\fframeSetName\u0018\u0002 \u0002(\t\u0012\u0014\n\fcontainerTag\u0018\u0003 \u0002(\t\u0012I\n\bposition\u0018\u0004 \u0002(\u000b27.com.tencent.mm.flutter.plugin.proto.MBFrameSetPosition\u0012\f\n\u0004hide\u0018\u0005 \u0002(\b\u0012\u000e\n\u0006rootId\u0018\u0006 \u0001(\t\"~\n\u0013MBApiUpdateFrameSet\u0012\u000e\n\u0006viewId\u0018\u0001 \u0002(\u0005\u0012\f\n\u0004hide\u0018\u0002 \u0001(\b\u0012I\n\bposition\u0018\u0003 \u0002(\u000b27.com.tencent.mm.flutter.plugin.proto.MBFrameSetPosition\"\u001f\n\u000fMBApiStringData\u0012\f\n\u0004data\u0018\u0001 \u0002(\t\"Z\n\u000fMBApiScrollData\u0012\u0014\n\foffsetHeight\u0018\u0001 \u0002(\u0005\u0012\u0011\n\toffsetTop\u0018\u0002 \u0002(\u0005\u0012\u001e\n\u0016offsetTopFromListStart\u0018\u0003 \u0001(\u0005\"\u001c\n\fMBApiIntData\u0012\f\n\u0004data\u0018\u0001 \u0001(\u0005\";\n\u0013MBApiStringUIntData\u0012\u0012\n\nstringData\u0018\u0001 \u0002(\t\u0012\u0010\n\buintData\u0018\u0002 \u0002(\u0004\"E\n\u0017MBApiSingleGestureCoord\u0012\t\n\u0001x\u0018\u0001 \u0002(\u0001\u0012\t\n\u0001y\u0018\u0002 \u0002(\u0001\u0012\t\n\u0001w\u0018\u0003 \u0002(\u0001\u0012\t\n\u0001h\u0018\u0004 \u0002(\u0001\"s\n\u0016MBApiSingleGestureRect\u0012\f\n\u0004type\u0018\u0001 \u0002(\t\u0012K\n\u0005coord\u0018\u0002 \u0002(\u000b2<.com.tencent.mm.flutter.plugin.proto.MBApiSingleGestureCoord\"r\n\u0014MBApiSetGestureRects\u0012\u000e\n\u0006viewId\u0018\u0001 \u0002(\t\u0012J\n\u0005rects\u0018\u0002 \u0003(\u000b2;.com.tencent.mm.flutter.plugin.proto.MBApiSingleGestureRect"}, new d4[0]);
        r3 r3Var = (r3) d4VarN.l().get(0);
        f64024a = r3Var;
        f64025b = new j6(r3Var, new String[]{"Left", "Top", "Width", "Height"});
        r3 r3Var2 = (r3) d4VarN.l().get(1);
        f64026c = r3Var2;
        f64027d = new j6(r3Var2, new String[]{"ViewId", "FrameSetName", "ContainerTag", "Position", "Hide", "RootId"});
        r3 r3Var3 = (r3) d4VarN.l().get(2);
        f64028e = r3Var3;
        f64029f = new j6(r3Var3, new String[]{"ViewId", "Hide", "Position"});
        r3 r3Var4 = (r3) d4VarN.l().get(3);
        f64030g = r3Var4;
        f64031h = new j6(r3Var4, new String[]{"Data"});
        r3 r3Var5 = (r3) d4VarN.l().get(4);
        f64032i = r3Var5;
        f64033j = new j6(r3Var5, new String[]{"OffsetHeight", "OffsetTop", "OffsetTopFromListStart"});
        r3 r3Var6 = (r3) d4VarN.l().get(5);
        f64034k = r3Var6;
        f64035l = new j6(r3Var6, new String[]{"Data"});
        r3 r3Var7 = (r3) d4VarN.l().get(6);
        f64036m = r3Var7;
        f64037n = new j6(r3Var7, new String[]{"StringData", "UintData"});
        r3 r3Var8 = (r3) d4VarN.l().get(7);
        f64038o = r3Var8;
        f64039p = new j6(r3Var8, new String[]{"X", "Y", ExifInterface.LONGITUDE_WEST, "H"});
        r3 r3Var9 = (r3) d4VarN.l().get(8);
        f64040q = r3Var9;
        f64041r = new j6(r3Var9, new String[]{"Type", "Coord"});
        r3 r3Var10 = (r3) d4VarN.l().get(9);
        f64042s = r3Var10;
        f64043t = new j6(r3Var10, new String[]{"ViewId", "Rects"});
    }
}
