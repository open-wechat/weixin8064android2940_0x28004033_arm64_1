package fs4;

import com.tencent.mm.autogen.mmdata.rpt.LivePhotoTecReportStruct;
import wk5.i0;

/* loaded from: classes4.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public static final m f233264a = new m();

    public static /* synthetic */ void b(m mVar, String str, int i16, long j16, String str2, int i17, Object obj) {
        if ((i17 & 4) != 0) {
            j16 = 0;
        }
        long j17 = j16;
        if ((i17 & 8) != 0) {
            str2 = "";
        }
        mVar.a(str, i16, j17, str2);
    }

    public final void a(String funcName, int i16, long j16, String extras) {
        kotlin.jvm.internal.o.g(funcName, "funcName");
        kotlin.jvm.internal.o.g(extras, "extras");
        LivePhotoTecReportStruct livePhotoTecReportStruct = new LivePhotoTecReportStruct();
        livePhotoTecReportStruct.f55791d = livePhotoTecReportStruct.b("FunName", funcName, true);
        livePhotoTecReportStruct.f55792e = i16;
        livePhotoTecReportStruct.f55793f = j16;
        livePhotoTecReportStruct.f55794g = livePhotoTecReportStruct.b("Extras", i0.r(extras, ",", ";", false), true);
        oo.b.f321161a.getClass();
        livePhotoTecReportStruct.f55795h = oo.b.f321163c;
        livePhotoTecReportStruct.f55796i = livePhotoTecReportStruct.b("SysVersion", oo.b.f321164d, true);
        livePhotoTecReportStruct.k();
    }
}
