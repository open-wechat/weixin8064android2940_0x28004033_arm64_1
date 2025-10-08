package ss0;

import com.google.android.gms.wearable.WearableStatusCodes;
import com.tencent.maas.export.MJExportManager;
import com.tencent.maas.instamovie.base.MJError;
import com.tencent.mm.mj_template.sns.backgroundwork.TemplateBackgroundWork;
import gl.ab;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import ls0.pc;
import oh5.f0;

/* loaded from: classes4.dex */
public final class b extends q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ TemplateBackgroundWork f358545d;

    /* renamed from: e */
    public final /* synthetic */ d f358546e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(TemplateBackgroundWork templateBackgroundWork, d dVar) {
        super(1);
        this.f358545d = templateBackgroundWork;
        this.f358546e = dVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ab it = (ab) obj;
        o.g(it, "it");
        d dVar = this.f358546e;
        String str = dVar.f358550a;
        TemplateBackgroundWork templateBackgroundWork = this.f358545d;
        MJExportManager mJExportManager = dVar.f358551b;
        TemplateBackgroundWork.i(templateBackgroundWork, WearableStatusCodes.WIFI_CREDENTIAL_SYNC_NO_CREDENTIAL_FETCHED, -2, str, mJExportManager);
        mJExportManager.f29506a.remove(dVar);
        pc.i("3003", dVar.f358552c, new MJError(WearableStatusCodes.WIFI_CREDENTIAL_SYNC_NO_CREDENTIAL_FETCHED, ""), false, 300, 8, null);
        return f0.f319900a;
    }
}
