package com.tencent.mm.plugin.profile.ui.tab;

import android.content.Intent;
import android.net.Uri;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.pigeon.biz.PersonalCenterJumpInfo;

/* loaded from: classes13.dex */
public class d0 implements j4 {

    /* renamed from: a */
    public final /* synthetic */ v f145184a;

    public d0(v vVar) {
        this.f145184a = vVar;
    }

    public void a() {
        v vVar = this.f145184a;
        vj.o oVar = vVar.f145376o;
        if (oVar == null || oVar.K0(false) == null || vVar.f145376o.K0(false).h() == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetTabBizHeaderController", "registerSource is null, return", null);
            return;
        }
        String str = vVar.f145376o.K0(false).h().f383182e;
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetTabBizHeaderController", "bizInfo aboutBizUrl is null, will not jump webView", null);
            return;
        }
        String strH1 = vVar.f145374m.h1();
        int i16 = vVar.f145383v;
        long j16 = vVar.D;
        MMActivity mMActivity = vVar.f145371g;
        fg3.g.b(strH1, 1600, i16, j16, mMActivity.getIntent());
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("useJs", true);
        intent.putExtra("vertical_scroll", true);
        intent.putExtra("geta8key_scene", 3);
        oq4.l.j(mMActivity, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    public void b() {
        PersonalCenterJumpInfo personalCenterJumpInfo = new PersonalCenterJumpInfo("wx0b2ec076ec39c786", "pages/image_editor/image_editor.html?biz=" + Uri.encode(m.f145284a.b()) + "&from=profile", 1338L, "5", Boolean.FALSE, null, -1L, "");
        gk1.e eVar = gk1.e.f247856d;
        MMActivity context = this.f145184a.f145371g;
        eVar.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        if (eVar.a(2)) {
            bu0.v0.f17957a.d(context, personalCenterJumpInfo, null);
        } else {
            dv.l.f216220a.a(context, 45, 20, true, new gk1.d(personalCenterJumpInfo, context), false);
        }
        ((rd5.t0) rd5.t0.f344539d).j(new xf3.a(0L, "", 0L, 0L, 0L, 202L), 100L);
    }
}
