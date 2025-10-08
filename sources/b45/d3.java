package b45;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.transmit.SelectConversationUI;

/* loaded from: classes7.dex */
public class d3 implements q7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f12021a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f12022b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f12023c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f12024d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f12025e;

    public d3(SelectConversationUI selectConversationUI, Intent intent, String str, String str2, View view) {
        this.f12025e = selectConversationUI;
        this.f12021a = intent;
        this.f12022b = str;
        this.f12023c = str2;
        this.f12024d = view;
    }

    @Override // b45.q7
    public void a(boolean z16, String str, int i16, boolean z17) {
        Intent intent = this.f12021a;
        intent.putExtra("KSendGroupToDo", z17);
        SelectConversationUI selectConversationUI = this.f12025e;
        if (z16) {
            selectConversationUI.f197640s2 = str;
            String str2 = this.f12022b;
            if (x8.K0(str2)) {
                selectConversationUI.O7();
            } else {
                selectConversationUI.P7(str2);
            }
            intent.putExtra("custom_send_text", str);
            selectConversationUI.S7(-1, intent);
            selectConversationUI.finish();
        } else {
            int i17 = SelectConversationUI.f197614v2;
            selectConversationUI.S7(0, intent);
            if (selectConversationUI.f197620e2) {
                selectConversationUI.finish();
            }
        }
        vt0.n0 n0Var = (vt0.n0) bv4.n0.c(vt0.n0.class);
        ((yb1.j) n0Var).ya(this.f12023c, this.f12024d);
    }
}
