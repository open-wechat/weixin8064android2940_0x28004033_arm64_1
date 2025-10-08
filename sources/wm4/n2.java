package wm4;

import com.tencent.mm.autogen.mmdata.rpt.WevisionSwitchResStruct;

/* loaded from: classes6.dex */
public final class n2 {

    /* renamed from: a, reason: collision with root package name */
    public static final n2 f393866a = new n2();

    public final void a(int i16, String cgiResult) {
        kotlin.jvm.internal.o.g(cgiResult, "cgiResult");
        WevisionSwitchResStruct wevisionSwitchResStruct = new WevisionSwitchResStruct();
        if (qa5.i.f334114a == 0) {
            qa5.i.f334114a = 2014100;
        }
        wevisionSwitchResStruct.f60076d = qa5.i.f334114a;
        wevisionSwitchResStruct.f60078f = 1;
        wevisionSwitchResStruct.f60077e = i16;
        wevisionSwitchResStruct.f60079g = wevisionSwitchResStruct.b("CgiSwitchRes", cgiResult, true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeVisConfigReporter", "reportCgiResult: " + wevisionSwitchResStruct.n(), null);
        wevisionSwitchResStruct.k();
    }
}
