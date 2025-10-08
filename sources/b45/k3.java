package b45;

import android.content.Intent;
import android.util.Pair;
import com.tencent.mm.ui.transmit.SelectConversationUI;
import java.util.HashMap;
import nt0.qc;
import un4.v;

/* loaded from: classes7.dex */
public class k3 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HashMap f12170a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f12171b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f12172c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f12173d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f12174e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f12175f;

    public k3(SelectConversationUI selectConversationUI, HashMap map, String str, String str2, String str3, Intent intent) {
        this.f12175f = selectConversationUI;
        this.f12170a = map;
        this.f12171b = str;
        this.f12172c = str2;
        this.f12173d = str3;
        this.f12174e = intent;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        SelectConversationUI selectConversationUI = this.f12175f;
        selectConversationUI.hideVKB();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectConversationUI", "dealRetransmitFromAppBrandShareTextToGroup bOk:%b", Boolean.valueOf(z16));
        Intent intent = this.f12174e;
        if (!z16) {
            int i17 = SelectConversationUI.f197614v2;
            selectConversationUI.S7(0, intent);
            selectConversationUI.finish();
            return;
        }
        HashMap map = this.f12170a;
        boolean zA = qc.a(map.get("useForChatTool"), false);
        boolean zA2 = qc.a(map.get("needShowEntrance"), false);
        qc.c(map.get("entrancePath"), "");
        String strC = qc.c(map.get("srcUsername"), "");
        rn0.q qVar = new rn0.q();
        qVar.f347423f = this.f12171b;
        qVar.f347435i = 1;
        qVar.f347487v = strC;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectConversationUI", "dealRetransmitFromAppBrandShareTextToGroup needShowEntrance:%b useForChatTool:%b", Boolean.valueOf(zA2), Boolean.valueOf(zA));
        rn0.a aVar = new rn0.a();
        aVar.P = this.f12172c;
        if (zA2) {
            v vVar = new v();
            vVar.fromXml(qc.c(map.get("wxaInfo"), ""));
            aVar.N = vVar;
            qVar.f(aVar);
        }
        Pair pairI = com.tencent.mm.pluginsdk.model.app.t0.I(qVar, "", "", this.f12173d, null, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectConversationUI", "dealRetransmitFromAppBrandShareTextToGroup result:%d %d", pairI.first, pairI.second);
        if (str != null && !str.isEmpty()) {
            p53.z0 z0VarA = p53.s1.a();
            String str2 = this.f12173d;
            ((u5) z0VarA).Fa(str2, str, nt0.b2.A(str2), 0);
        }
        int i18 = SelectConversationUI.f197614v2;
        selectConversationUI.S7(-1, intent);
        selectConversationUI.finish();
    }
}
