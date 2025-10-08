package rv2;

import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import com.tencent.mm.plugin.game.api.GameShareOption;
import com.tencent.mm.plugin.game.media.GameVideoEditorProxyUI;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.vfs.w6;

/* loaded from: classes10.dex */
public class d4 extends gi3.d {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameVideoEditorProxyUI f349802d;

    public d4(GameVideoEditorProxyUI gameVideoEditorProxyUI) {
        this.f349802d = gameVideoEditorProxyUI;
    }

    @Override // gi3.c
    public boolean F0(Context context, Bundle bundle, gi3.b bVar) {
        SparseArray sparseArray;
        GameVideoEditorProxyUI gameVideoEditorProxyUI = this.f349802d;
        bundle.putInt("key_video_from", gameVideoEditorProxyUI.f131656g);
        bundle.putString("key_raw_video_path", gameVideoEditorProxyUI.f131659m);
        bundle.putInt("key_raw_video_duration", gameVideoEditorProxyUI.f131663q.a());
        bundle.putInt("key_raw_video_size", (int) w6.l(gameVideoEditorProxyUI.f131659m));
        bundle.putInt("key_game_haowan_flag", 10);
        bundle.putInt("game_haowan_source_scene_id", gameVideoEditorProxyUI.f131668v);
        if (gameVideoEditorProxyUI.f131656g == 2 && (sparseArray = gameVideoEditorProxyUI.f131660n) != null) {
            if (sparseArray.size() > 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameVideoEditorProxyUI", "hy: more than 1 share options and need to show actionsheet", null);
                com.tencent.mm.ui.widget.dialog.i1 i1Var = gameVideoEditorProxyUI.f131662p;
                if (i1Var != null) {
                    i1Var.t();
                }
                gameVideoEditorProxyUI.f131662p = new com.tencent.mm.ui.widget.dialog.i1(context, 1, false);
                com.tencent.mm.ui.widget.dialog.i1 i1Var2 = gameVideoEditorProxyUI.f131662p;
                i1Var2.f198461i = new b4(this);
                i1Var2.f198469q = new c4(this, bundle, bVar);
                i1Var2.u();
                return true;
            }
            GameShareOption gameShareOption = gameVideoEditorProxyUI.f131661o;
            if (gameShareOption != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameVideoEditorProxyUI", "hy: only 1 option. use default, dafault id is %d", Integer.valueOf(gameShareOption.f130289d));
                bundle.putInt("key_selected_item", gameVideoEditorProxyUI.f131661o.f130289d);
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Haowan.GameVideoEditorProxyUI", "hy: no default option!", null);
            }
        }
        return false;
    }

    @Override // gi3.c
    public void h3(Context context, CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putAll(bundle);
        iv4.a.a(new a4(this, context, captureDataManager$CaptureVideoNormalModel, bundle2));
    }
}
