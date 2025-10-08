package m04;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.service.m4;
import com.tencent.mm.plugin.sns.model.d7;
import com.tencent.mm.plugin.sns.ui.OnlineVideoView;
import com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import wq4.q84;

/* loaded from: classes4.dex */
public final class z2 implements c {

    /* renamed from: a */
    public final /* synthetic */ SnsOnlineVideoActivity f301889a;

    public z2(SnsOnlineVideoActivity snsOnlineVideoActivity) {
        this.f301889a = snsOnlineVideoActivity;
    }

    @Override // m04.c
    public Object a(m4 m4Var, h hVar, Continuation continuation) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("isGranted", "com.tencent.mm.plugin.sns.ui.sheet.SnsOnlineVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$3");
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        String materialPath = hVar.b().a().f81229f;
        kotlin.jvm.internal.o.f(materialPath, "materialPath");
        SnsOnlineVideoActivity snsOnlineVideoActivity = this.f301889a;
        snsOnlineVideoActivity.getClass();
        SnsMethodCalculate.markStartTimeMs("startDownload", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        OnlineVideoView onlineVideoView = snsOnlineVideoActivity.f157554s;
        if (onlineVideoView == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsOnlineVideoActivity", "startDownload, videoView is null", null);
            SnsMethodCalculate.markEndTimeMs("startDownload", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
            z16 = false;
        } else {
            boolean zQ = onlineVideoView.Q(materialPath);
            SnsMethodCalculate.markEndTimeMs("startDownload", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
            z16 = zQ;
        }
        if (!z16) {
            Result.Companion companion = Result.INSTANCE;
            nVar.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
        }
        y2 y2Var = new y2(materialPath, nVar, snsOnlineVideoActivity);
        SnsMethodCalculate.markStartTimeMs("addDownloadListener", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        OnlineVideoView onlineVideoView2 = snsOnlineVideoActivity.f157554s;
        if (onlineVideoView2 == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsOnlineVideoActivity", "addDownloadListener, videoView is null", null);
            SnsMethodCalculate.markEndTimeMs("addDownloadListener", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        } else {
            SnsMethodCalculate.markStartTimeMs("addDownloadListener", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            if (onlineVideoView2.Z1 == null) {
                onlineVideoView2.Z1 = new ArrayList();
            }
            ((ArrayList) onlineVideoView2.Z1).add(y2Var);
            SnsMethodCalculate.markEndTimeMs("addDownloadListener", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            SnsMethodCalculate.markEndTimeMs("addDownloadListener", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        }
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        SnsMethodCalculate.markEndTimeMs("isGranted", "com.tencent.mm.plugin.sns.ui.sheet.SnsOnlineVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$3");
        return objA;
    }

    @Override // m04.c
    public Boolean b(m4 openMaterialService, h params) {
        boolean z16;
        q84 q84Var;
        SnsMethodCalculate.markStartTimeMs("isGrantedOrNull", "com.tencent.mm.plugin.sns.ui.sheet.SnsOnlineVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$3");
        kotlin.jvm.internal.o.g(openMaterialService, "openMaterialService");
        kotlin.jvm.internal.o.g(params, "params");
        SnsOnlineVideoActivity snsOnlineVideoActivity = this.f301889a;
        snsOnlineVideoActivity.getClass();
        SnsMethodCalculate.markStartTimeMs("getDownloadResult", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        String str = snsOnlineVideoActivity.f157539f;
        if (str == null || (q84Var = snsOnlineVideoActivity.f157547p) == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsOnlineVideoActivity", "getDownloadResult, localId or media is null", null);
            SnsMethodCalculate.markEndTimeMs("getDownloadResult", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
            z16 = false;
        } else {
            String strI = d7.i(str, q84Var);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsOnlineVideoActivity", "getDownloadResult, downloadedPath: %s", strI);
            z16 = !TextUtils.isEmpty(strI);
            SnsMethodCalculate.markEndTimeMs("getDownloadResult", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        }
        Boolean bool = z16 ? Boolean.TRUE : null;
        SnsMethodCalculate.markEndTimeMs("isGrantedOrNull", "com.tencent.mm.plugin.sns.ui.sheet.SnsOnlineVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$3");
        return bool;
    }

    @Override // m04.e
    public String getName() {
        SnsMethodCalculate.markStartTimeMs("getName", "com.tencent.mm.plugin.sns.ui.sheet.SnsOnlineVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$3");
        SnsMethodCalculate.markEndTimeMs("getName", "com.tencent.mm.plugin.sns.ui.sheet.SnsOnlineVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$3");
        return "SnsOnlineVideoActivity$Open";
    }
}
