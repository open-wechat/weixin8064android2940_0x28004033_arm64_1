package kz3;

import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SnsJumpPermissionSettingEvent;
import com.tencent.mm.autogen.events.SnsJumpProfileEvent;
import com.tencent.mm.autogen.events.SnsJumpReportEvent;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI;
import com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.aw;
import dl.bw;
import dl.zv;
import java.util.LinkedList;
import wq4.q84;
import wq4.r50;

/* loaded from: classes4.dex */
public final class o extends g {

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f294740f;

    /* renamed from: g, reason: collision with root package name */
    public String f294741g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f294740f = oh5.h.a(new k(this, context));
        this.f294741g = "";
    }

    @Override // kz3.g
    public void a(View view) {
        String userName;
        TimeLineObject timeLineObjectM1;
        r50 r50Var;
        SnsMethodCalculate.markStartTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveAvatarClick");
        nz3.p pVarC = c();
        String userName2 = pVarC != null ? pVarC.getUserName() : null;
        if (userName2 == null) {
            SnsMethodCalculate.markEndTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveAvatarClick");
            return;
        }
        this.f294741g = userName2;
        SnsJumpProfileEvent snsJumpProfileEvent = new SnsJumpProfileEvent();
        String str = this.f294741g;
        aw awVar = snsJumpProfileEvent.f52160g;
        awVar.f212342a = str;
        nz3.p pVarC2 = c();
        awVar.f212346e = pVarC2 != null ? pVarC2.f1() : "";
        nz3.p pVarC3 = c();
        awVar.f212345d = (pVarC3 == null || (timeLineObjectM1 = pVarC3.m1()) == null || (r50Var = timeLineObjectM1.ContentObj) == null) ? 0 : r50Var.f408747e;
        nz3.p pVarC4 = c();
        awVar.f212344c = pVarC4 != null ? pVarC4.isWsFold() : false;
        nz3.p pVarC5 = c();
        if (pVarC5 == null || (userName = pVarC5.getUserName()) == null) {
            userName = "";
        }
        awVar.f212347f = userName;
        if (b() instanceof ImproveSnsTimelineUI) {
            awVar.f212343b = 1;
        } else if ((b() instanceof SnsWsFoldDetailUI) || (b() instanceof SnsWsFoldDetailUIV3)) {
            awVar.f212343b = 2;
        }
        snsJumpProfileEvent.e();
        SnsMethodCalculate.markStartTimeMs("clickReport", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveAvatarClick");
        nz3.p pVarC6 = c();
        String strF1 = pVarC6 != null ? pVarC6.f1() : "";
        ((gr1.f) ((lq1.x) bv4.n0.c(lq1.x.class))).ga(12076, "ClickAlbumCount", this.f294741g);
        ((gr1.f) ((lq1.x) bv4.n0.c(lq1.x.class))).ga(12076, "ClickAvatarFeedIdCount", strF1);
        ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).Ka(this.f294741g, 6L);
        ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).Ka(this.f294741g, 11L);
        SnsMethodCalculate.markEndTimeMs("clickReport", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveAvatarClick");
        SnsMethodCalculate.markEndTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveAvatarClick");
    }

    @Override // kz3.g
    public View.OnCreateContextMenuListener d() {
        SnsMethodCalculate.markStartTimeMs("getMenuListener", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveAvatarClick");
        SnsMethodCalculate.markStartTimeMs("getMenuCreator", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveAvatarClick");
        View.OnCreateContextMenuListener onCreateContextMenuListener = (View.OnCreateContextMenuListener) ((oh5.n) this.f294740f).getValue();
        SnsMethodCalculate.markEndTimeMs("getMenuCreator", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveAvatarClick");
        SnsMethodCalculate.markEndTimeMs("getMenuListener", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveAvatarClick");
        return onCreateContextMenuListener;
    }

    @Override // kz3.g
    public boolean i(MenuItem menuItem, int i16) {
        SnsMethodCalculate.markStartTimeMs("handleMenuClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveAvatarClick");
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        nz3.p pVarC = c();
        if (pVarC == null) {
            SnsMethodCalculate.markEndTimeMs("handleMenuClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveAvatarClick");
            return false;
        }
        String userName = pVarC.getUserName();
        if (x8.K0(userName)) {
            SnsMethodCalculate.markEndTimeMs("handleMenuClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveAvatarClick");
            return true;
        }
        int itemId = menuItem.getItemId();
        if (itemId == 0) {
            g.g();
            m2.j("MicroMsg.Improve.Click", "click AVATER_MENU_ID_PERMISSION", null);
            SnsJumpPermissionSettingEvent snsJumpPermissionSettingEvent = new SnsJumpPermissionSettingEvent();
            zv zvVar = snsJumpPermissionSettingEvent.f52159g;
            zvVar.f214783a = userName;
            zvVar.f214784b = pVarC.G0();
            snsJumpPermissionSettingEvent.e();
        } else if (itemId == 1) {
            g.g();
            m2.j("MicroMsg.Improve.Click", "click AVATER_MENU_ID_EXPOSE", null);
            SnsJumpReportEvent snsJumpReportEvent = new SnsJumpReportEvent();
            long jG0 = pVarC.G0();
            bw bwVar = snsJumpReportEvent.f52161g;
            bwVar.f212448b = jG0;
            bwVar.f212447a = pVarC.getUserName();
            snsJumpReportEvent.e();
        } else if (itemId == 2) {
            g.g();
            m2.j("MicroMsg.Improve.Click", "click AVATER_MENU_ID_DETAIL", null);
            n();
        }
        SnsMethodCalculate.markEndTimeMs("handleMenuClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveAvatarClick");
        return true;
    }

    @Override // kz3.g
    public void m(c75.s0 holder, nz3.p info, int i16) {
        View viewH;
        SnsMethodCalculate.markStartTimeMs("update", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveAvatarClick");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(info, "info");
        super.m(holder, info, i16);
        if (kotlin.jvm.internal.o.b(info.getUserName(), l4.lb())) {
            View viewH2 = h();
            if (viewH2 != null) {
                viewH2.setOnLongClickListener(null);
            }
            int i17 = com.tencent.mm.sdk.platformtools.z.f182623h;
            if (((i17 == 788529167 || i17 == 788529166) || vs4.c.a()) && (viewH = h()) != null) {
                viewH.setOnLongClickListener(new n(this));
            }
        } else {
            g.l(this, h(), true, true, false, 8, null);
        }
        SnsMethodCalculate.markEndTimeMs("update", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveAvatarClick");
    }

    public final void n() {
        r50 r50Var;
        SnsMethodCalculate.markStartTimeMs("showFeedDetailDialog", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveAvatarClick");
        nz3.p pVarC = c();
        if (pVarC == null) {
            SnsMethodCalculate.markEndTimeMs("showFeedDetailDialog", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveAvatarClick");
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append("position:" + j() + '\n');
        sb6.append("hash:" + hashCode() + '\n');
        sb6.append("displayName:" + pVarC.V0() + '\n');
        sb6.append("username:" + pVarC.getUserName() + '\n');
        sb6.append("sns_id:" + pVarC.f1() + '\n');
        sb6.append("local_id:" + pVarC.c1() + '\n');
        TimeLineObject timeLineObjectM1 = pVarC.m1();
        com.tencent.mm.ui.widget.dialog.g0 g0Var = null;
        LinkedList<q84> linkedList = (timeLineObjectM1 == null || (r50Var = timeLineObjectM1.ContentObj) == null) ? null : r50Var.f408750h;
        StringBuilder sb7 = new StringBuilder();
        if (linkedList != null) {
            for (q84 q84Var : linkedList) {
                sb7.append(q84Var.f408099d);
                if (!TextUtils.isEmpty(q84Var.f408130y0)) {
                    sb7.append(" [uhd]");
                }
                if (!TextUtils.isEmpty(q84Var.f408119t1)) {
                    sb7.append(" [hd]");
                }
                if (!TextUtils.isEmpty(q84Var.f408102g)) {
                    sb7.append(" [0]");
                }
                sb7.append("\n");
            }
        }
        sb6.append("media_list:\n" + ((Object) sb7) + '\n');
        TextView textView = new TextView(b());
        textView.setText(sb6);
        textView.setGravity(19);
        textView.setTextSize(1, 13.0f);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        textView.setTextColor(is4.a.d(b(), R.color.FG_0));
        textView.setTypeface(Typeface.MONOSPACE);
        int iH = is4.a.h(b(), R.dimen.f36677hf);
        textView.setPadding(iH, iH, iH, iH);
        Context contextB = b();
        l lVar = l.f294731d;
        if (!(contextB instanceof Activity) || !((Activity) contextB).isFinishing()) {
            com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
            aVar.f198315a = null;
            aVar.L = textView;
            aVar.G = lVar;
            g0Var = new com.tencent.mm.ui.widget.dialog.g0(contextB, R.style.f50314wd);
            g0Var.e(aVar);
            com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
            if (a0Var != null) {
                a0Var.a(g0Var.f198412r);
            }
            g0Var.show();
            tw4.e1.a(contextB, g0Var);
        }
        g0Var.x("\u590d\u5236", true, new m(this, sb6));
        SnsMethodCalculate.markEndTimeMs("showFeedDetailDialog", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveAvatarClick");
    }
}
