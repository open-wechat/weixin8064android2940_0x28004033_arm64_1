package ss0;

import com.tencent.mm.mj_template.sns.backgroundwork.TemplateBackgroundWork;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import gl.ab;

/* loaded from: classes4.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TemplateBackgroundWork f358571d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f358572e;

    public j(TemplateBackgroundWork templateBackgroundWork, di5.l lVar) {
        this.f358571d = templateBackgroundWork;
        this.f358572e = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TemplateBackgroundWork templateBackgroundWork = this.f358571d;
        String strC = templateBackgroundWork.f8141e.f8148b.c("KEY_EXPORT_BACKGROUND_WORK_TAG_ID");
        if (strC == null) {
            strC = "";
        }
        m2.j("MicroMsg.TemplateBackgroundWork", "onFinish: workTagId=".concat(strC), null);
        oh5.l lVarJ = templateBackgroundWork.j(strC);
        boolean zBooleanValue = ((Boolean) lVarJ.f319907d).booleanValue();
        ab abVar = (ab) lVarJ.f319908e;
        if (!zBooleanValue || abVar == null) {
            m2.e("MicroMsg.TemplateBackgroundWork", "checkDataBeforeRemux is false", null);
            m.f358584a.a(strC);
            return;
        }
        templateBackgroundWork.getClass();
        int i16 = abVar.field_work_type;
        if (i16 == 4002 || i16 == 4004) {
            String str = abVar.field_output_video_path;
            String str2 = abVar.field_output_thumb_path;
            m2.j("MicroMsg.TemplateBackgroundWork", "dealFileByLastWorkType >> " + i16 + "videoPath:  " + str + " thumbPath: " + str2 + " realVideoPath: " + w6.i(str, false) + "realThumbPath: " + w6.i(str2, false), null);
            w6.h(str);
            w6.h(str2);
        }
        di5.l lVar = this.f358572e;
        if (lVar != null) {
            lVar.invoke(abVar);
        }
    }
}
