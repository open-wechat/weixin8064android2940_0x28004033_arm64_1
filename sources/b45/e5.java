package b45;

import android.content.Intent;
import com.tencent.mm.ui.transmit.SendAppMessageWrapperUI;

/* loaded from: classes7.dex */
public class e5 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SendAppMessageWrapperUI f12068a;

    public e5(SendAppMessageWrapperUI sendAppMessageWrapperUI) {
        this.f12068a = sendAppMessageWrapperUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        Intent intentPutExtra = new Intent().putExtra("Select_back_to_app", true);
        SendAppMessageWrapperUI sendAppMessageWrapperUI = this.f12068a;
        intentPutExtra.putExtra("scene_select_user_liast", sendAppMessageWrapperUI.f197657g);
        if (sendAppMessageWrapperUI.f197659i == 3) {
            sendAppMessageWrapperUI.setResult(-1);
            sendAppMessageWrapperUI.finish();
            com.tencent.mm.pluginsdk.model.app.d5.c(sendAppMessageWrapperUI, com.tencent.mm.pluginsdk.model.app.d5.a(sendAppMessageWrapperUI.getIntent().getExtras(), 0), true, false);
        } else {
            if (sendAppMessageWrapperUI.getIntent().getExtras() != null) {
                intentPutExtra.putExtras(sendAppMessageWrapperUI.getIntent().getExtras());
            }
            sendAppMessageWrapperUI.setResult(-1, intentPutExtra);
            sendAppMessageWrapperUI.finish();
        }
    }
}
