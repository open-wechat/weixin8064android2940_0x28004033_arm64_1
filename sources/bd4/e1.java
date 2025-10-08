package bd4;

import com.tencent.mm.plugin.voip.floatcard.VoipFloatCardPermissionDialog;
import com.tencent.mm.ui.widget.dialog.m3;

/* loaded from: classes6.dex */
public final class e1 implements m3 {

    /* renamed from: a */
    public final /* synthetic */ VoipFloatCardPermissionDialog f14552a;

    public e1(VoipFloatCardPermissionDialog voipFloatCardPermissionDialog) {
        this.f14552a = voipFloatCardPermissionDialog;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m3
    public final void dismiss() {
        this.f14552a.finish();
    }
}
