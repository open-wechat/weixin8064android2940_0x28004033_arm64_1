package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public abstract class nf {

    /* renamed from: a, reason: collision with root package name */
    public static final ia1.p0 f81171a = new hf();

    /* renamed from: b, reason: collision with root package name */
    public static final ia1.p0 f81172b = new Cif();

    /* renamed from: c, reason: collision with root package name */
    public static final ia1.o f81173c = new jf();

    /* renamed from: d, reason: collision with root package name */
    public static final ia1.o f81174d = new kf();

    /* renamed from: e, reason: collision with root package name */
    public static final ia1.e f81175e = new lf();

    /* renamed from: f, reason: collision with root package name */
    public static final ia1.d0 f81176f = new mf();

    public static boolean a(int i16) {
        Boolean boolC = c(i16);
        if (boolC != null) {
            boolean zBooleanValue = boolC.booleanValue();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcWssSwitchLogic", "isABTestOpen commandResult type:%d,flag: %b", Integer.valueOf(i16), Boolean.valueOf(zBooleanValue));
            return zBooleanValue;
        }
        boolean z16 = true;
        if (i16 == 1 && !com.tencent.mm.plugin.appbrand.networking.j0.f81114a.b()) {
            z16 = false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcWssSwitchLogic", "isABTestOpen type:%d,flag: %b", Integer.valueOf(i16), Boolean.valueOf(z16));
        return z16;
    }

    public static boolean b(int i16) {
        Boolean boolC = c(i16);
        if (boolC != null) {
            boolean zBooleanValue = boolC.booleanValue();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcWssSwitchLogic", "isGameABTestOpen commandResult type:%d,flag: %b", Integer.valueOf(i16), Boolean.valueOf(zBooleanValue));
            return zBooleanValue;
        }
        boolean z16 = true;
        if (i16 == 1 && !com.tencent.mm.plugin.appbrand.networking.j0.f81114a.b()) {
            z16 = false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcWssSwitchLogic", "isGameABTestOpen type:%d,flag: %b", Integer.valueOf(i16), Boolean.valueOf(z16));
        return z16;
    }

    public static Boolean c(int i16) {
        if (i16 == 1) {
            String string = com.tencent.mm.sdk.platformtools.a3.l().getString("appbrandgame_open_wcwss", "");
            if (string != null && string.equalsIgnoreCase("wcwss")) {
                return Boolean.TRUE;
            }
            if (string == null || !string.equalsIgnoreCase("websocket")) {
                return null;
            }
            return Boolean.FALSE;
        }
        if (i16 == 2) {
            String string2 = com.tencent.mm.sdk.platformtools.a3.l().getString("appbrandgame_open_cdnrequest", "");
            if (string2 != null && string2.equalsIgnoreCase("chromium")) {
                return Boolean.TRUE;
            }
            if (string2 == null || !string2.equalsIgnoreCase("request")) {
                return null;
            }
            return Boolean.FALSE;
        }
        if (i16 == 3) {
            String string3 = com.tencent.mm.sdk.platformtools.a3.l().getString("appbrandgame_open_cronetdownload", "");
            if (string3 != null && string3.equalsIgnoreCase("open")) {
                return Boolean.TRUE;
            }
            if (string3 == null || !string3.equalsIgnoreCase("close")) {
                return null;
            }
            return Boolean.FALSE;
        }
        if (i16 != 5) {
            return null;
        }
        String string4 = com.tencent.mm.sdk.platformtools.a3.l().getString("appbrandgame_open_cronetupload", "");
        if (string4 != null && string4.equalsIgnoreCase("open")) {
            return Boolean.TRUE;
        }
        if (string4 == null || !string4.equalsIgnoreCase("close")) {
            return null;
        }
        return Boolean.FALSE;
    }
}
