package ss0;

import com.google.android.gms.wearable.WearableStatusCodes;
import com.tencent.maas.export.MJExportManager;
import com.tencent.mm.mj_template.sns.backgroundwork.TemplateBackgroundWork;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.vfs.w6;
import gl.ab;
import kk3.c0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import ls0.pc;
import oh5.f0;

/* loaded from: classes4.dex */
public final class c extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f358547d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f358548e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TemplateBackgroundWork f358549f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str, d dVar, TemplateBackgroundWork templateBackgroundWork) {
        super(1);
        this.f358547d = str;
        this.f358548e = dVar;
        this.f358549f = templateBackgroundWork;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ab dbInfo = (ab) obj;
        o.g(dbInfo, "dbInfo");
        String str = dbInfo.field_output_video_path;
        String str2 = this.f358547d;
        w6.c(str2, str);
        w6.h(str2);
        d dVar = this.f358548e;
        m2.j(dVar.f358554e, "successCallback: copy from " + str2 + " to " + str, null);
        TemplateBackgroundWork templateBackgroundWork = this.f358549f;
        String str3 = dVar.f358550a;
        MJExportManager mJExportManager = dVar.f358551b;
        boolean zI = TemplateBackgroundWork.i(templateBackgroundWork, WearableStatusCodes.UNKNOWN_CAPABILITY, 0, str3, mJExportManager);
        pc.i("3003", dVar.f358552c, null, false, 300, 12, null);
        boolean z16 = !(vs4.c.a() || v9.f182561c);
        if (zI) {
            c0 c0Var = c0.f290904a;
            o.d(str);
            c0Var.u(true, "", str, z16, false, true);
        }
        mJExportManager.f29506a.remove(dVar);
        di5.l lVar = dVar.f358553d;
        if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
        return f0.f319900a;
    }
}
