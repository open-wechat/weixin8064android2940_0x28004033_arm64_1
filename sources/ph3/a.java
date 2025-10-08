package ph3;

import com.tencent.mm.autogen.mmdata.rpt.FileMsgActionReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import java.util.Locale;
import kotlin.jvm.internal.o;
import nt0.kc;
import rg0.j1;
import rn0.q;
import wq4.zk0;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: a */
    public static final a f327337a = new a();

    public final void a(i8 i8Var, q qVar, int i16, long j16) {
        Boolean boolValueOf;
        if (i8Var == null || qVar == null) {
            boolValueOf = null;
        } else {
            FileMsgActionReportStruct fileMsgActionReportStruct = new FileMsgActionReportStruct();
            fileMsgActionReportStruct.f53539g = i16;
            fileMsgActionReportStruct.f53536d = fileMsgActionReportStruct.b("FileId", qVar.K, true);
            fileMsgActionReportStruct.f53537e = qVar.f347479t == 1 ? 7 : 5;
            fileMsgActionReportStruct.f53538f = qVar.f347447l;
            String str = qVar.f347455n;
            if (str == null) {
                str = "";
            }
            Locale locale = Locale.getDefault();
            o.f(locale, "getDefault(...)");
            String lowerCase = str.toLowerCase(locale);
            o.f(lowerCase, "toLowerCase(...)");
            fileMsgActionReportStruct.f53541i = fileMsgActionReportStruct.b("FileExt", lowerCase, true);
            fileMsgActionReportStruct.f53543k = 1L;
            fileMsgActionReportStruct.f53545m = fileMsgActionReportStruct.b("MsgSvrId", String.valueOf(j16), true);
            fileMsgActionReportStruct.f53552t = fileMsgActionReportStruct.b("FileName", w6.r(qVar.f347423f), true);
            f327337a.c(fileMsgActionReportStruct, i8Var);
            fileMsgActionReportStruct.o();
            boolValueOf = Boolean.valueOf(fileMsgActionReportStruct.k());
        }
        if (boolValueOf == null) {
            m2.e("MicroMsg.FileMsgActionReporter", "msg or appContent is null", null);
        }
    }

    public final void b(i8 i8Var, zk0 zk0Var, int i16, int i17) {
        Boolean boolValueOf;
        if (i8Var == null || zk0Var == null) {
            boolValueOf = null;
        } else {
            FileMsgActionReportStruct fileMsgActionReportStruct = new FileMsgActionReportStruct();
            fileMsgActionReportStruct.f53539g = i16;
            fileMsgActionReportStruct.f53536d = fileMsgActionReportStruct.b("FileId", zk0Var.f416107s, true);
            fileMsgActionReportStruct.f53537e = i17;
            fileMsgActionReportStruct.f53538f = zk0Var.R;
            String str = zk0Var.K;
            if (str == null) {
                str = "";
            }
            Locale locale = Locale.getDefault();
            o.f(locale, "getDefault(...)");
            String lowerCase = str.toLowerCase(locale);
            o.f(lowerCase, "toLowerCase(...)");
            fileMsgActionReportStruct.f53541i = fileMsgActionReportStruct.b("FileExt", lowerCase, true);
            fileMsgActionReportStruct.f53543k = 2L;
            fileMsgActionReportStruct.f53544l = fileMsgActionReportStruct.b("DataId", zk0Var.T, true);
            fileMsgActionReportStruct.f53545m = fileMsgActionReportStruct.b("MsgSvrId", String.valueOf(i8Var.P0()), true);
            fileMsgActionReportStruct.f53552t = fileMsgActionReportStruct.b("FileName", w6.r(zk0Var.f416077d), true);
            f327337a.c(fileMsgActionReportStruct, i8Var);
            fileMsgActionReportStruct.o();
            boolValueOf = Boolean.valueOf(fileMsgActionReportStruct.k());
        }
        if (boolValueOf == null) {
            m2.e("MicroMsg.FileMsgActionReporter", "msg or dataItem is null", null);
        }
    }

    public final void c(FileMsgActionReportStruct fileMsgActionReportStruct, i8 i8Var) {
        fileMsgActionReportStruct.f53540h = (kc.c() - i8Var.getCreateTime()) / 1000;
        fileMsgActionReportStruct.f53542j = fileMsgActionReportStruct.b("ChatName", i8Var.V0(), true);
        fileMsgActionReportStruct.f53546n = i8Var.getCreateTime();
        fileMsgActionReportStruct.f53547o = kc.c();
        fileMsgActionReportStruct.f53548p = 202502L;
        fileMsgActionReportStruct.f53549q = fileMsgActionReportStruct.b("SenderUsername", i8Var.Y1(), true);
        Object objL = j1.u().d().l(2, null);
        String str = objL instanceof String ? (String) objL : null;
        if (str == null) {
            str = "";
        }
        fileMsgActionReportStruct.f53550r = fileMsgActionReportStruct.b("ActionUsername", str, true);
        fileMsgActionReportStruct.f53551s = fileMsgActionReportStruct.b("isThisDeviceUpload", i8Var.c2() == 0 ? "1" : "0", true);
    }
}
