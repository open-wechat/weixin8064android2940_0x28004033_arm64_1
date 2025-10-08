package b45;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.transmit.SelectConversationUI;

/* loaded from: classes7.dex */
public class z2 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f12487a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r7 f12488b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f12489c;

    public z2(SelectConversationUI selectConversationUI, String str, r7 r7Var) {
        this.f12489c = selectConversationUI;
        this.f12487a = str;
        this.f12488b = r7Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        SelectConversationUI selectConversationUI = this.f12489c;
        if (z16) {
            String str2 = this.f12487a;
            if (x8.K0(str2)) {
                int i17 = SelectConversationUI.f197614v2;
                selectConversationUI.O7();
            } else {
                int i18 = SelectConversationUI.f197614v2;
                selectConversationUI.P7(str2);
            }
        }
        selectConversationUI.hideVKB();
        this.f12488b.b(z16, str, i16, false);
    }
}
