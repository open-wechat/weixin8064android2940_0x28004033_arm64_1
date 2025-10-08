package b45;

import android.content.Intent;
import com.tencent.mm.ui.transmit.SendAppMessageWrapperUI;

/* loaded from: classes7.dex */
public class d5 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SendAppMessageWrapperUI f12027a;

    public d5(SendAppMessageWrapperUI sendAppMessageWrapperUI) {
        this.f12027a = sendAppMessageWrapperUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        Intent intent = new Intent();
        intent.putExtra("Select_stay_in_wx", true);
        SendAppMessageWrapperUI sendAppMessageWrapperUI = this.f12027a;
        intent.putExtra("scene_select_user_liast", sendAppMessageWrapperUI.f197657g);
        sendAppMessageWrapperUI.setResult(-1, intent);
        sendAppMessageWrapperUI.finish();
    }
}
