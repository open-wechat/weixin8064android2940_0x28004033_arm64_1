package ha4;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.TranslateFeedbackReportStruct;
import java.util.Objects;

@cv4.b
/* loaded from: classes3.dex */
public class b0 extends bv4.w implements ea4.f {
    public void aa(ea4.e eVar, String str, String str2, String str3, String str4) {
        Objects.toString(eVar);
        if (eVar == null) {
            eVar = ea4.e.DEFAULT;
        }
        TranslateFeedbackReportStruct translateFeedbackReportStruct = new TranslateFeedbackReportStruct();
        translateFeedbackReportStruct.f58417d = eVar.f220039d;
        translateFeedbackReportStruct.f58418e = translateFeedbackReportStruct.b("OrigImgFileId", str, true);
        translateFeedbackReportStruct.f58419f = translateFeedbackReportStruct.b("OrigImgAesKey", str2, true);
        translateFeedbackReportStruct.f58422i = translateFeedbackReportStruct.b("TransImgFileId", str3, true);
        translateFeedbackReportStruct.f58423j = translateFeedbackReportStruct.b("TransImgAesKey", str4, true);
        translateFeedbackReportStruct.k();
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        n0.c(il.l.class);
    }
}
