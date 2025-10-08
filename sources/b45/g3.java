package b45;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.transmit.SelectConversationUI;

/* loaded from: classes7.dex */
public class g3 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f12102a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f12103b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r7 f12104c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f12105d;

    public g3(SelectConversationUI selectConversationUI, String str, View view, r7 r7Var) {
        this.f12105d = selectConversationUI;
        this.f12102a = str;
        this.f12103b = view;
        this.f12104c = r7Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        SelectConversationUI selectConversationUI = this.f12105d;
        if (z16) {
            String str2 = this.f12102a;
            if (x8.K0(str2)) {
                int i17 = SelectConversationUI.f197614v2;
                selectConversationUI.O7();
            } else {
                int i18 = SelectConversationUI.f197614v2;
                selectConversationUI.P7(str2);
            }
        }
        selectConversationUI.hideVKB();
        Object tag = this.f12103b.getTag(R.id.a0m);
        this.f12104c.b(z16, str, i16, tag == null ? false : ((Boolean) tag).booleanValue());
    }
}
