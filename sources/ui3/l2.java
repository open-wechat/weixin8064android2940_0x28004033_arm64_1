package ui3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.plugin.recordvideo.plugin.parent.WebviewScreenShotPluginLayout;
import com.tencent.mm.ui.widget.dialog.r3;
import tw4.u7;

/* loaded from: classes.dex */
public final class l2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ r3 f373145d;

    /* renamed from: e */
    public final /* synthetic */ WebviewScreenShotPluginLayout f373146e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(r3 r3Var, WebviewScreenShotPluginLayout webviewScreenShotPluginLayout) {
        super(1);
        this.f373145d = r3Var;
        this.f373146e = webviewScreenShotPluginLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        CaptureDataManager$CaptureVideoNormalModel it = (CaptureDataManager$CaptureVideoNormalModel) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f373145d.dismiss();
        WebviewScreenShotPluginLayout webviewScreenShotPluginLayout = this.f373146e;
        u7.i(webviewScreenShotPluginLayout.getContext(), webviewScreenShotPluginLayout.getContext().getResources().getString(R.string.n3g), R.raw.icons_filled_done);
        return oh5.f0.f319900a;
    }
}
