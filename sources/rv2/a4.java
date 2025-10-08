package rv2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.SparseArray;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.api.GameShareOption;
import com.tencent.mm.plugin.game.media.GameVideoEditorProxyUI;
import com.tencent.mm.plugin.mmsight.SightCaptureResult;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.vfs.w6;
import tw4.u7;
import wq4.e74;

/* loaded from: classes10.dex */
public class a4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f349758d;

    /* renamed from: e */
    public final /* synthetic */ CaptureDataManager$CaptureVideoNormalModel f349759e;

    /* renamed from: f */
    public final /* synthetic */ Bundle f349760f;

    /* renamed from: g */
    public final /* synthetic */ d4 f349761g;

    public a4(d4 d4Var, Context context, CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel, Bundle bundle) {
        this.f349761g = d4Var;
        this.f349758d = context;
        this.f349759e = captureDataManager$CaptureVideoNormalModel;
        this.f349760f = bundle;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        GameVideoEditorProxyUI gameVideoEditorProxyUI = this.f349761g.f349802d;
        int i16 = gameVideoEditorProxyUI.f131668v;
        Bundle bundle = this.f349760f;
        bundle.putInt("game_haowan_source_scene_id", i16);
        CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel = this.f349759e;
        sv2.d.e(captureDataManager$CaptureVideoNormalModel, bundle);
        if (!captureDataManager$CaptureVideoNormalModel.f146446d.booleanValue()) {
            u7.makeText(gameVideoEditorProxyUI.f131655f, R.string.fpy, 1).show();
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Haowan.GameVideoEditorProxyUI", "video remux error", null);
            return;
        }
        sv2.d.g(gameVideoEditorProxyUI.f131664r, captureDataManager$CaptureVideoNormalModel);
        sv2.d.f(gameVideoEditorProxyUI.f131665s, captureDataManager$CaptureVideoNormalModel);
        int i17 = gameVideoEditorProxyUI.f131656g;
        Context context = this.f349758d;
        if (i17 != 2) {
            boolean zBooleanValue = ((Boolean) captureDataManager$CaptureVideoNormalModel.a().b("KEY_VIDEO_IS_EDITED_BOOLEAN", Boolean.TRUE)).booleanValue();
            if (gameVideoEditorProxyUI.f131666t && zBooleanValue) {
                String str = captureDataManager$CaptureVideoNormalModel.f146447e;
                String strB = mt4.c.b("mp4");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.ActionAfterVideoEdited", "auto save video :%s", strB);
                w6.c(str, strB);
                mt4.c.f(strB, com.tencent.mm.sdk.platformtools.a3.f181960a);
            }
            String strA = sv2.d.a(captureDataManager$CaptureVideoNormalModel);
            if (strA == null) {
                gameVideoEditorProxyUI.finish();
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("key_video_info", strA);
            Activity activity = (Activity) context;
            activity.setResult(-1, intent);
            activity.finish();
            return;
        }
        e74 e74Var = new e74();
        e74Var.f397992e = false;
        e74Var.f397991d = false;
        String strR = w6.r(captureDataManager$CaptureVideoNormalModel.f146447e);
        String str2 = captureDataManager$CaptureVideoNormalModel.f146447e;
        SightCaptureResult sightCaptureResult = new SightCaptureResult(true, str2, captureDataManager$CaptureVideoNormalModel.f146448f, strR, w6.q(str2), (int) (captureDataManager$CaptureVideoNormalModel.f146449g.longValue() / 1000), e74Var);
        if (captureDataManager$CaptureVideoNormalModel.f146450h.booleanValue()) {
            sightCaptureResult.f140004e = true;
            sightCaptureResult.f140003d = false;
            sightCaptureResult.f140012p = captureDataManager$CaptureVideoNormalModel.f146448f;
        }
        int i18 = bundle.getInt("key_selected_item", 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameVideoEditorProxyUI", "hy: generated video, selected item is %d", Integer.valueOf(i18));
        SparseArray sparseArray = gameVideoEditorProxyUI.f131660n;
        GameShareOption gameShareOption = sparseArray == null ? null : (GameShareOption) sparseArray.get(i18);
        Intent intent2 = new Intent();
        if (gameShareOption != null && gameShareOption.f130291f) {
            intent2.putExtra("key_ext_url", gameVideoEditorProxyUI.F6(null, sv2.d.a(captureDataManager$CaptureVideoNormalModel)));
        }
        intent2.putExtra("key_req_result", sightCaptureResult);
        intent2.putExtra("key_selected_item", i18);
        Activity activity2 = (Activity) context;
        activity2.setResult(-1, intent2);
        activity2.finish();
    }
}
