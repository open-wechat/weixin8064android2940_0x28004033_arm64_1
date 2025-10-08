package tv2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.game.media.preview.GameVideoPreviewUI;
import tw4.g4;
import tw4.o4;

/* loaded from: classes13.dex */
public class p implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameVideoPreviewUI f367266d;

    public p(GameVideoPreviewUI gameVideoPreviewUI) {
        this.f367266d = gameVideoPreviewUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        GameVideoPreviewUI gameVideoPreviewUI = this.f367266d;
        g4Var.p(2, gameVideoPreviewUI.f131685e.getString(R.string.fph), gameVideoPreviewUI.f131685e.getString(R.string.fpg), R.raw.game_icon_share_wechat);
    }
}
