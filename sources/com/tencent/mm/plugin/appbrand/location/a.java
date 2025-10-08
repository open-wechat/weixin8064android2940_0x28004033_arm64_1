package com.tencent.mm.plugin.appbrand.location;

import com.tencent.mm.autogen.events.SaveLocationForAppBrandReportEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.ns;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class a {

    /* renamed from: a */
    public static final a f80601a = new a();

    /* renamed from: b */
    public static String f80602b = "";

    /* renamed from: c */
    public static String f80603c = "";

    /* renamed from: d */
    public static int f80604d;

    /* renamed from: e */
    public static double f80605e;

    /* renamed from: f */
    public static double f80606f;

    /* renamed from: g */
    public static int f80607g;

    /* renamed from: h */
    public static double f80608h;

    /* renamed from: i */
    public static double f80609i;

    /* renamed from: j */
    public static double f80610j;

    /* renamed from: k */
    public static long f80611k;

    /* renamed from: l */
    public static boolean f80612l;

    public final void a(SaveLocationForAppBrandReportEvent event) {
        o.g(event, "event");
        ns nsVar = event.f52070g;
        String str = nsVar.f213701a;
        f80602b = str;
        String str2 = nsVar.f213702b;
        f80603c = str2;
        int i16 = nsVar.f213703c;
        f80604d = i16;
        f80605e = nsVar.f213705e;
        f80606f = nsVar.f213704d;
        f80607g = nsVar.f213706f;
        f80608h = nsVar.f213707g;
        f80609i = nsVar.f213708h;
        f80610j = nsVar.f213709i;
        f80611k = nsVar.f213710j;
        f80612l = true;
        Object[] objArr = {str, str2, Integer.valueOf(i16), Double.valueOf(f80605e), Double.valueOf(f80606f), Integer.valueOf(f80607g), Double.valueOf(f80609i), Double.valueOf(f80610j)};
        int i17 = uk.b.f373543a;
        m2.j("MicroMsg.AppBrandLocationInfoTemporaryStorage", "saveLocationInfo appId:%s, username:%s, scene:%d, longitude:%f, latitude:%f, locType:%d, accuracy:%f, altitude:%f", objArr);
    }
}
