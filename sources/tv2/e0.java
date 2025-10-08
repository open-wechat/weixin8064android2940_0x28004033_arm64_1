package tv2;

import com.tencent.mm.plugin.game.media.preview.GameVideoView;
import com.tencent.mm.pluginsdk.ui.g1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.HashSet;

/* loaded from: classes4.dex */
public class e0 implements g1 {

    /* renamed from: d */
    public final /* synthetic */ GameVideoView f367242d;

    public e0(GameVideoView gameVideoView) {
        this.f367242d = gameVideoView;
    }

    @Override // com.tencent.mm.pluginsdk.ui.g1
    public void q(String str, boolean z16) {
        m2.j("MicroMsg.Haowan.GameVideoView", "onDownloadFinish path [%s] isPlayNow [%b]", str, Boolean.valueOf(z16));
        if (str == null || !str.endsWith(".temp")) {
            return;
        }
        String strReplace = str.replace(".temp", "");
        w6.c(str, strReplace);
        GameVideoView gameVideoView = this.f367242d;
        gameVideoView.f131709n = true;
        gameVideoView.f131710o = strReplace;
        ((HashSet) GameVideoView.A).add(str);
        m2.j("MicroMsg.Haowan.GameVideoView", "onDownloadFinish tempPath [%s] newPath [%s]", str, strReplace);
    }
}
