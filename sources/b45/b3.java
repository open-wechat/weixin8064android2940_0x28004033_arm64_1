package b45;

import com.tencent.mm.pluginsdk.model.app.ReportUtil$ReportArgs;
import com.tencent.mm.ui.transmit.SelectConversationUI;

/* loaded from: classes7.dex */
public class b3 implements com.tencent.mm.plugin.base.stub.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f11986a;

    public b3(SelectConversationUI selectConversationUI) {
        this.f11986a = selectConversationUI;
    }

    @Override // com.tencent.mm.plugin.base.stub.j
    public void a(boolean z16) {
        SelectConversationUI selectConversationUI = this.f11986a;
        boolean zIsFinishing = selectConversationUI.isFinishing();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectConversationUI", "onCheckEnd, isPass = " + z16 + ", isFinishing = " + zIsFinishing, null);
        if (z16 || zIsFinishing) {
            return;
        }
        com.tencent.mm.pluginsdk.model.app.d5.c(selectConversationUI, (ReportUtil$ReportArgs) selectConversationUI.getIntent().getParcelableExtra("Select_Report_Args"), true, false);
        selectConversationUI.finish();
    }
}
