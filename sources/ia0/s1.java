package ia0;

import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.TextStateCardExposeStruct;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.kc;

@cv4.b
/* loaded from: classes10.dex */
public final class s1 extends bv4.w implements s44.a1 {

    /* renamed from: d, reason: collision with root package name */
    public final String f268673d = "MicroMsg.TextStatusVisibilityService";

    public void aa(String statusId, int i16, long j16) {
        kotlin.jvm.internal.o.g(statusId, "statusId");
        long j17 = i16 == 1 ? 101L : 100L;
        TextStateCardExposeStruct textStateCardExposeStruct = new TextStateCardExposeStruct();
        textStateCardExposeStruct.f58173f = textStateCardExposeStruct.b("TextStatusID", statusId, true);
        textStateCardExposeStruct.f58188u = j17;
        textStateCardExposeStruct.f58190w = kc.c();
        textStateCardExposeStruct.f58185r = j16;
        textStateCardExposeStruct.k();
        String strN = textStateCardExposeStruct.n();
        kotlin.jvm.internal.o.f(strN, "toShowString(...)");
        m2.j("MicroMsg.TextStatus.tsReport", "report%s %s", 22216, wk5.i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
    }
}
