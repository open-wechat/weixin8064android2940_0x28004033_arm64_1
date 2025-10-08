package kz3;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.storage.d3;
import nt0.w1;
import r53.i3;
import vr.v1;

/* loaded from: classes4.dex */
public final class w0 implements com.tencent.mm.pluginsdk.ui.span.a1 {

    /* renamed from: a, reason: collision with root package name */
    public String f294764a = "";

    @Override // com.tencent.mm.pluginsdk.ui.span.a1
    public void a(View view, Object obj) {
        String str;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveNameClick");
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveNameClick");
            return;
        }
        SnsInfo snsInfo = new SnsInfo();
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            if (!(obj instanceof pw3.g)) {
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveNameClick");
                return;
            }
            pw3.g gVar = (pw3.g) obj;
            SnsInfo snsInfoJ1 = l4.ic().J1(gVar.f331469c);
            if (snsInfoJ1 != null) {
                snsInfo = snsInfoJ1;
            }
            str = gVar.f331468b;
            kotlin.jvm.internal.o.d(str);
        }
        this.f294764a = str;
        snsInfo.setUserName(str);
        SnsMethodCalculate.markStartTimeMs("safeJump", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveNameClick");
        Context context = view.getContext();
        Intent intent = new Intent();
        d3 d3VarQ = ((u1) ((i3) rg0.j1.s(i3.class))).fa().q(this.f294764a);
        intent.putExtra("Contact_User", this.f294764a);
        intent.putExtra("CONTACT_INFO_UI_SOURCE", 0);
        if (d3VarQ != null && d3VarQ.o2()) {
            intent.putExtra("Contact_Scene", 37);
        }
        oz3.b0 b0Var = oz3.b0.f323496a;
        Context context2 = view.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        b0Var.f(intent, snsInfo, context2);
        ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.i(intent, context);
        ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).Ka(this.f294764a, 6L);
        ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).Ka(this.f294764a, 6L);
        String str2 = kotlin.jvm.internal.o.b(this.f294764a, w1.s()) ? "BrowseMyAlbumTime" : "BrowseOtherAlbumTime";
        gr1.f fVar = (gr1.f) ((lq1.x) bv4.n0.c(lq1.x.class));
        fVar.ma(12076, str2);
        String strT0 = pw3.x0.t0(snsInfo.field_snsId);
        kotlin.jvm.internal.o.f(strT0, "longToString(...)");
        fVar.ga(12076, "NickNameFeedIdCount", strT0);
        fVar.ga(12076, "ClickAlbumCount", this.f294764a);
        ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).Ka(this.f294764a, 11L);
        SnsMethodCalculate.markEndTimeMs("safeJump", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveNameClick");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveNameClick");
    }
}
