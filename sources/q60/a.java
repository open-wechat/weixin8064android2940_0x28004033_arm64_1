package q60;

import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.OpenIMOpenServiceForOtherLogStruct;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import wk5.i0;

/* loaded from: classes7.dex */
public abstract class a {
    public static final void a(int i16, int i17, int i18) {
        OpenIMOpenServiceForOtherLogStruct openIMOpenServiceForOtherLogStruct = new OpenIMOpenServiceForOtherLogStruct();
        openIMOpenServiceForOtherLogStruct.f56868d = i16;
        openIMOpenServiceForOtherLogStruct.f56869e = i17;
        openIMOpenServiceForOtherLogStruct.f56870f = i18;
        openIMOpenServiceForOtherLogStruct.f56871g = 1L;
        openIMOpenServiceForOtherLogStruct.k();
        Integer numValueOf = Integer.valueOf(openIMOpenServiceForOtherLogStruct.g());
        String strN = openIMOpenServiceForOtherLogStruct.n();
        o.f(strN, "toShowString(...)");
        m2.j("OpenIMJumpProfileReporter", "report%s %s", numValueOf, i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
    }
}
