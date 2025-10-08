package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import com.tencent.mm.autogen.mmdata.rpt.AndroidFinderLivePostReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderLiveStreamStruct;

/* loaded from: classes3.dex */
public final class x2 {

    /* renamed from: a, reason: collision with root package name */
    public static final x2 f97169a = new x2();

    /* renamed from: b, reason: collision with root package name */
    public static long f97170b = 18;

    public final void a(FinderLiveStreamStruct finderLiveStreamStruct) {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        finderLiveStreamStruct.f54545d = finderLiveStreamStruct.b("FinderUsrname", np2.c.e(context), true);
        finderLiveStreamStruct.f54547f = j42.r.b() ? 1 : 0;
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        finderLiveStreamStruct.f54548g = finderLiveStreamStruct.b("FinderSessionId", strYa, true);
        finderLiveStreamStruct.f54549h = System.currentTimeMillis();
    }

    public final void b(int i16) {
        FinderLiveStreamStruct finderLiveStreamStruct = new FinderLiveStreamStruct();
        a(finderLiveStreamStruct);
        finderLiveStreamStruct.f54550i = f97170b;
        lf0.g gVar = new lf0.g();
        gVar.o("type", i16);
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        finderLiveStreamStruct.p(wk5.i0.r(string, ",", ";", false));
        finderLiveStreamStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderGameLiveReportUtil", "report21017, " + finderLiveStreamStruct.n() + ' ', null);
        String strN = finderLiveStreamStruct.n();
        kotlin.jvm.internal.o.f(strN, "toShowString(...)");
        String strR = wk5.i0.r(strN, ",", ";", false);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePostReporter", "[reportActionBeforeLive] data = ".concat(strR), null);
        AndroidFinderLivePostReportStruct androidFinderLivePostReportStruct = new AndroidFinderLivePostReportStruct();
        androidFinderLivePostReportStruct.p("21017");
        androidFinderLivePostReportStruct.q(strR);
        androidFinderLivePostReportStruct.k();
    }

    public final void c(int i16, String params) {
        kotlin.jvm.internal.o.g(params, "params");
        FinderLiveStreamStruct finderLiveStreamStruct = new FinderLiveStreamStruct();
        a(finderLiveStreamStruct);
        finderLiveStreamStruct.f54550i = f97170b;
        lf0.g gVar = new lf0.g();
        gVar.o("type", i16);
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        finderLiveStreamStruct.p(wk5.i0.r(string, ",", ";", false));
        finderLiveStreamStruct.f54554m = finderLiveStreamStruct.b("Params", params, true);
        finderLiveStreamStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderGameLiveReportUtil", "report21017, " + finderLiveStreamStruct.n() + ' ', null);
        String strN = finderLiveStreamStruct.n();
        kotlin.jvm.internal.o.f(strN, "toShowString(...)");
        String strR = wk5.i0.r(strN, ",", ";", false);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePostReporter", "[reportActionBeforeLive] data = ".concat(strR), null);
        AndroidFinderLivePostReportStruct androidFinderLivePostReportStruct = new AndroidFinderLivePostReportStruct();
        androidFinderLivePostReportStruct.p("21017");
        androidFinderLivePostReportStruct.q(strR);
        androidFinderLivePostReportStruct.k();
    }

    public final void d(int i16, lf0.g extra) {
        kotlin.jvm.internal.o.g(extra, "extra");
        FinderLiveStreamStruct finderLiveStreamStruct = new FinderLiveStreamStruct();
        a(finderLiveStreamStruct);
        finderLiveStreamStruct.f54550i = f97170b;
        lf0.g gVar = new lf0.g();
        gVar.o("type", i16);
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        finderLiveStreamStruct.p(wk5.i0.r(string, ",", ";", false));
        String string2 = extra.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        finderLiveStreamStruct.f54554m = finderLiveStreamStruct.b("Params", wk5.i0.r(string2, ",", ";", false), true);
        finderLiveStreamStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderGameLiveReportUtil", "report21017, " + finderLiveStreamStruct.n() + ' ', null);
        String strN = finderLiveStreamStruct.n();
        kotlin.jvm.internal.o.f(strN, "toShowString(...)");
        String strR = wk5.i0.r(strN, ",", ";", false);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePostReporter", "[reportActionBeforeLive] data = ".concat(strR), null);
        AndroidFinderLivePostReportStruct androidFinderLivePostReportStruct = new AndroidFinderLivePostReportStruct();
        androidFinderLivePostReportStruct.p("21017");
        androidFinderLivePostReportStruct.q(strR);
        androidFinderLivePostReportStruct.k();
    }

    public final void e(String actionJson) {
        kotlin.jvm.internal.o.g(actionJson, "actionJson");
        FinderLiveStreamStruct finderLiveStreamStruct = new FinderLiveStreamStruct();
        a(finderLiveStreamStruct);
        finderLiveStreamStruct.f54550i = f97170b;
        finderLiveStreamStruct.p(wk5.i0.r(actionJson, ",", ";", false));
        finderLiveStreamStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderGameLiveReportUtil", "report21017, " + finderLiveStreamStruct.n() + ' ', null);
        String strN = finderLiveStreamStruct.n();
        kotlin.jvm.internal.o.f(strN, "toShowString(...)");
        String strR = wk5.i0.r(strN, ",", ";", false);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePostReporter", "[reportActionBeforeLive] data = ".concat(strR), null);
        AndroidFinderLivePostReportStruct androidFinderLivePostReportStruct = new AndroidFinderLivePostReportStruct();
        androidFinderLivePostReportStruct.p("21017");
        androidFinderLivePostReportStruct.q(strR);
        androidFinderLivePostReportStruct.k();
    }

    public final void f(int i16, String str, String str2) {
        FinderLiveStreamStruct finderLiveStreamStruct = new FinderLiveStreamStruct();
        a(finderLiveStreamStruct);
        yc2.a1 a1Var = yc2.a1.f433727e;
        finderLiveStreamStruct.f54550i = 18L;
        lf0.g gVar = new lf0.g();
        gVar.o("type", i16);
        if (str == null) {
            str = "";
        }
        gVar.h("activityid", str);
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        finderLiveStreamStruct.p(wk5.i0.r(string, ",", ";", false));
        finderLiveStreamStruct.f54554m = finderLiveStreamStruct.b("Params", "{\"gameappid\":\"" + str2 + "\"}", true);
        finderLiveStreamStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderGameLiveReportUtil", "report21017, " + finderLiveStreamStruct.n() + ' ', null);
        String strN = finderLiveStreamStruct.n();
        kotlin.jvm.internal.o.f(strN, "toShowString(...)");
        String strR = wk5.i0.r(strN, ",", ";", false);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePostReporter", "[reportActionBeforeLive] data = ".concat(strR), null);
        AndroidFinderLivePostReportStruct androidFinderLivePostReportStruct = new AndroidFinderLivePostReportStruct();
        androidFinderLivePostReportStruct.p("21017");
        androidFinderLivePostReportStruct.q(strR);
        androidFinderLivePostReportStruct.k();
    }

    public final void g(int i16, String str) {
        FinderLiveStreamStruct finderLiveStreamStruct = new FinderLiveStreamStruct();
        a(finderLiveStreamStruct);
        yc2.a1 a1Var = yc2.a1.f433727e;
        finderLiveStreamStruct.f54550i = 25L;
        lf0.g gVar = new lf0.g();
        gVar.o("type", i16);
        if (str == null) {
            str = "";
        }
        gVar.h("result", str);
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        finderLiveStreamStruct.p(wk5.i0.r(string, ",", ";", false));
        finderLiveStreamStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderGameLiveReportUtil", "report21017, " + finderLiveStreamStruct.n() + ' ', null);
        String strN = finderLiveStreamStruct.n();
        kotlin.jvm.internal.o.f(strN, "toShowString(...)");
        String strR = wk5.i0.r(strN, ",", ";", false);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePostReporter", "[reportActionBeforeLive] data = ".concat(strR), null);
        AndroidFinderLivePostReportStruct androidFinderLivePostReportStruct = new AndroidFinderLivePostReportStruct();
        androidFinderLivePostReportStruct.p("21017");
        androidFinderLivePostReportStruct.q(strR);
        androidFinderLivePostReportStruct.k();
    }
}
