package ui3;

import android.content.Intent;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.plugin.recordvideo.plugin.parent.WebviewScreenShotPluginLayout;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes.dex */
public final class k2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ WebviewScreenShotPluginLayout f373141d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(WebviewScreenShotPluginLayout webviewScreenShotPluginLayout) {
        super(1);
        this.f373141d = webviewScreenShotPluginLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        CaptureDataManager$CaptureVideoNormalModel it = (CaptureDataManager$CaptureVideoNormalModel) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String str = it.f146448f;
        Intent intent = new Intent();
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 8);
        intent.putExtra("select_is_ret", true);
        intent.putExtra("Select_Conv_Type", 3);
        intent.putExtra("image_path", str);
        intent.putExtra("Retr_Msg_Type", 0);
        oq4.l.v(this.f373141d.getContext(), ".ui.transmit.SelectConversationUI", intent, 4);
        return oh5.f0.f319900a;
    }
}
