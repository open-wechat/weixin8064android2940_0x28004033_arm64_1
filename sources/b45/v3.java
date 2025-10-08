package b45;

import android.content.Intent;
import com.tencent.mm.ui.transmit.SelectConversationUI;
import com.tencent.youtu.sdkkitframework.common.StateEvent;

/* loaded from: classes7.dex */
public class v3 implements com.tencent.mm.ui.widget.dialog.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ rn0.q f12414a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f12415b;

    public v3(SelectConversationUI selectConversationUI, rn0.q qVar) {
        this.f12415b = selectConversationUI;
        this.f12414a = qVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.f
    public void a() {
        rn0.q qVar = this.f12414a;
        int i16 = qVar.f347435i;
        if (i16 == 92 || i16 == 76) {
            return;
        }
        String strAa = ((cs.e) ((ds.m0) bv4.n0.c(ds.m0.class))).aa(qVar.f347439j, StateEvent.Name.MESSAGE);
        String strAa2 = ((cs.e) ((ds.m0) bv4.n0.c(ds.m0.class))).aa(qVar.f347443k, StateEvent.Name.MESSAGE);
        SelectConversationUI selectConversationUI = this.f12415b;
        if (!com.tencent.mm.sdk.platformtools.w4.t(selectConversationUI.getContext()) ? strAa == null || strAa.length() <= 0 : strAa2 != null && strAa2.length() > 0) {
            strAa = strAa2;
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", strAa);
        intent.putExtra("showShare", false);
        oq4.l.j(selectConversationUI.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
