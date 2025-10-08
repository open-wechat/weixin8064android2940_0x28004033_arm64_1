package wi1;

import android.content.Intent;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.biz.scheme.BizComSchIntermediateUI;
import com.tencent.mm.repairer.config.global.RepairerConfigQQAssistant;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.b2;

/* loaded from: classes4.dex */
public final class j extends a {
    public j() {
        q[] qVarArr = q.f392200d;
    }

    @Override // wi1.g
    public boolean a(BizComSchIntermediateUI ui6, b context, com.tencent.mm.protobuf.g actionBuffer, com.tencent.mm.protobuf.g gVar, String str) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(actionBuffer, "actionBuffer");
        m2.j("MicroMsg.BizSchemeQQAssistantProfile", "handle BizSchemeQQAssistantProfile", null);
        l lVar = l.f392195a;
        if (!lVar.a(c.f392190d, context, lVar.b())) {
            m2.s("MicroMsg.BizSchemeQQAssistantProfile", "contextSelfCheck failed", null);
            return false;
        }
        if (qy1.d.g().c(new RepairerConfigQQAssistant()) != 1 || b2.X()) {
            m2.s("MicroMsg.BizSchemeQQAssistantProfile", "QQAssistant closed", null);
            return false;
        }
        m2.j("MicroMsg.BizSchemeQQAssistantProfile", "ready to jump QQAssistant from deeplink.", null);
        Intent intent = new Intent();
        intent.putExtra("Contact_User", "gh_051d9102de63");
        intent.putExtra("Contact_NeedBackToLauncherUI", true);
        intent.addFlags(268435456);
        oq4.l.j(ui6.getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        m2.j("MicroMsg.BizSchemeQQAssistantProfile", "start QQAssistant from BizSchemeQQAssistantProfile.", null);
        return true;
    }
}
