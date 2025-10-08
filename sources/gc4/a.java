package gc4;

import com.tencent.mm.autogen.mmdata.rpt.ImproveTemplateRecordLogStruct;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f237246a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static String f237247b = "";

    /* renamed from: c, reason: collision with root package name */
    public static String f237248c = "";

    /* renamed from: d, reason: collision with root package name */
    public static String f237249d = "";

    /* renamed from: e, reason: collision with root package name */
    public static String f237250e = "";

    public final void a(int i16) {
        m2.j("MicroMsg.ImproveFinderRecordTemplateReporter", "report >> " + i16 + "  " + f237247b + ' ' + f237248c + " 0 0 " + f237249d + ' ' + f237250e, null);
        ImproveTemplateRecordLogStruct improveTemplateRecordLogStruct = new ImproveTemplateRecordLogStruct();
        improveTemplateRecordLogStruct.f55662e = 0;
        improveTemplateRecordLogStruct.f55664g = improveTemplateRecordLogStruct.b("FollowTemplateId", f237247b, true);
        improveTemplateRecordLogStruct.f55666i = improveTemplateRecordLogStruct.b("FollowMusicId", f237248c, true);
        improveTemplateRecordLogStruct.f55667j = 0;
        improveTemplateRecordLogStruct.f55663f = improveTemplateRecordLogStruct.b("TemplateId", f237249d, true);
        improveTemplateRecordLogStruct.f55665h = improveTemplateRecordLogStruct.b("MusicId", f237250e, true);
        improveTemplateRecordLogStruct.f55661d = i16;
        improveTemplateRecordLogStruct.k();
        if (i16 == 3) {
            f237247b = "";
            f237248c = "";
            f237249d = "";
            f237250e = "";
        }
    }
}
