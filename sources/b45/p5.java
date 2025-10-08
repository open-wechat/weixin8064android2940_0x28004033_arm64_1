package b45;

import android.content.Intent;
import com.tencent.mm.ui.transmit.SendAppMessageWrapperUI;

/* loaded from: classes7.dex */
public class p5 implements com.tencent.mm.ui.widget.dialog.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ rn0.q f12264a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SendAppMessageWrapperUI f12265b;

    public p5(SendAppMessageWrapperUI sendAppMessageWrapperUI, rn0.q qVar) {
        this.f12265b = sendAppMessageWrapperUI;
        this.f12264a = qVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.f
    public void a() {
        Intent intent = new Intent();
        intent.putExtra("record_xml", this.f12264a.f347428g0);
        intent.putExtra("record_show_share", false);
        SendAppMessageWrapperUI sendAppMessageWrapperUI = this.f12265b;
        intent.putExtra("record_app_id", sendAppMessageWrapperUI.f197656f.field_appId);
        oq4.l.j(sendAppMessageWrapperUI.getContext(), "record", ".ui.RecordMsgDetailUI", intent, null);
    }
}
