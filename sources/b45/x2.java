package b45;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.transmit.SelectConversationUI;

/* loaded from: classes7.dex */
public class x2 implements q7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f12458a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f12459b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f12460c;

    public x2(SelectConversationUI selectConversationUI, Intent intent, String str) {
        this.f12460c = selectConversationUI;
        this.f12458a = intent;
        this.f12459b = str;
    }

    @Override // b45.q7
    public void a(boolean z16, String str, int i16, boolean z17) {
        Intent intent = this.f12458a;
        intent.putExtra("KSendGroupToDo", z17);
        SelectConversationUI selectConversationUI = this.f12460c;
        if (!z16) {
            int i17 = SelectConversationUI.f197614v2;
            selectConversationUI.S7(0, intent);
            if (selectConversationUI.f197620e2) {
                selectConversationUI.finish();
                return;
            }
            return;
        }
        selectConversationUI.f197640s2 = str;
        String str2 = this.f12459b;
        if (x8.K0(str2)) {
            selectConversationUI.O7();
        } else {
            selectConversationUI.P7(str2);
        }
        intent.putExtra("custom_send_text", str);
        selectConversationUI.S7(-1, intent);
        selectConversationUI.finish();
    }
}
