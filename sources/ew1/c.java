package ew1;

import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.WeSportFinderStruct;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import wk5.i0;

/* loaded from: classes7.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f224352a = new c();

    public final void a(int i16, int i17, String infoSourceName, int i18, int i19, String viewedUser) {
        o.g(infoSourceName, "infoSourceName");
        o.g(viewedUser, "viewedUser");
        WeSportFinderStruct weSportFinderStruct = new WeSportFinderStruct();
        weSportFinderStruct.f60015h = i19;
        weSportFinderStruct.f60014g = i18;
        weSportFinderStruct.f60012e = i17;
        weSportFinderStruct.f60013f = weSportFinderStruct.b("infoSourceName", infoSourceName, true);
        weSportFinderStruct.f60011d = i16;
        weSportFinderStruct.f60016i = weSportFinderStruct.b("viewedUser", viewedUser, true);
        weSportFinderStruct.k();
        Integer numValueOf = Integer.valueOf(weSportFinderStruct.g());
        String strN = weSportFinderStruct.n();
        o.f(strN, "toShowString(...)");
        m2.j("MicroMsg.SportReporter", "report%s %s", numValueOf, i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
    }
}
