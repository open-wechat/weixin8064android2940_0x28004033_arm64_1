package kz3;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.app.f7;
import com.tencent.mm.plugin.sns.ui.improve.component.w1;
import com.tencent.mm.plugin.sns.ui.mh;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.qh;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.x8;
import vr.v1;
import wq4.d8;

/* loaded from: classes4.dex */
public class c1 extends g {

    /* renamed from: f */
    public final oh5.g f294688f;

    /* renamed from: g */
    public final com.tencent.mm.plugin.sns.ui.listener.h1 f294689g;

    /* renamed from: h */
    public String f294690h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f294688f = oh5.h.a(new a1(context));
        this.f294689g = new b1(context, this);
        this.f294690h = "";
    }

    @Override // kz3.g
    public void a(View view) {
        long j16;
        int i16;
        SnsMethodCalculate.markStartTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveSinglePhotoClick");
        nz3.p pVarC = c();
        if (pVarC == null) {
            SnsMethodCalculate.markEndTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveSinglePhotoClick");
            return;
        }
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveSinglePhotoClick");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("onPhotoClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveSinglePhotoClick");
        Object tag = view.getTag();
        if (tag instanceof qh) {
            qh qhVar = (qh) tag;
            qhVar.f160375c = j();
            Context context = b();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            w1 w1Var = (w1) zVar.a((AppCompatActivity) context).a(w1.class);
            w1Var.getClass();
            SnsMethodCalculate.markStartTimeMs("getAdStatistic", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
            SnsMethodCalculate.markEndTimeMs("getAdStatistic", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
            long j17 = w1Var.f159140d.j(qhVar.f160373a, 6);
            i16 = qhVar.f160374b;
            j16 = j17;
        } else {
            j16 = 0;
            i16 = 0;
        }
        SnsMethodCalculate.markStartTimeMs("getDialogShowerMgr", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveSinglePhotoClick");
        mh mhVar = (mh) ((oh5.n) this.f294688f).getValue();
        SnsMethodCalculate.markEndTimeMs("getDialogShowerMgr", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveSinglePhotoClick");
        mhVar.getClass();
        SnsMethodCalculate.markStartTimeMs("showImg", "com.tencent.mm.plugin.sns.ui.SnsImageDialogShowerMgr");
        mhVar.e(view, 1, 0, null, j16, false, 0);
        SnsMethodCalculate.markEndTimeMs("showImg", "com.tencent.mm.plugin.sns.ui.SnsImageDialogShowerMgr");
        n(i16);
        SnsMethodCalculate.markEndTimeMs("onPhotoClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveSinglePhotoClick");
        TimeLineObject timeLineObjectM1 = pVarC.m1();
        d8 d8Var = timeLineObjectM1.AppInfo;
        String str = d8Var == null ? null : d8Var.f397209d;
        if (!x8.K0(str)) {
            ((f7) ((ur.d) ((v1) bv4.n0.c(v1.class))).aa()).ma(null, str, ((f7) ((ur.d) ((v1) bv4.n0.c(v1.class))).aa()).da(str, false), timeLineObjectM1.UserName, 2, 4, 4, timeLineObjectM1.statisticsData, 0L, timeLineObjectM1.Id);
        }
        SnsMethodCalculate.markEndTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveSinglePhotoClick");
    }

    @Override // kz3.g
    public View.OnCreateContextMenuListener d() {
        SnsMethodCalculate.markStartTimeMs("getMenuListener", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveSinglePhotoClick");
        com.tencent.mm.plugin.sns.ui.listener.h1 h1Var = this.f294689g;
        SnsMethodCalculate.markEndTimeMs("getMenuListener", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveSinglePhotoClick");
        return h1Var;
    }

    @Override // kz3.g
    public boolean i(MenuItem menuItem, int i16) {
        SnsMethodCalculate.markStartTimeMs("handleMenuClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveSinglePhotoClick");
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        int itemId = menuItem.getItemId();
        if (itemId == 2) {
            nz3.p pVarC = c();
            if (pVarC == null) {
                super.i(menuItem, i16);
                SnsMethodCalculate.markEndTimeMs("handleMenuClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveSinglePhotoClick");
                gr1.e.f255482a.e(12076, "ClickImageFeedCount", this.f294690h);
                return false;
            }
            ((gr1.f) ((lq1.x) bv4.n0.c(lq1.x.class))).ga(12076, "FavFeedCount", pVarC.f1());
        } else if (itemId == 21) {
            SnsMethodCalculate.markStartTimeMs("reportClick$default", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveSinglePhotoClick");
            n(0);
            SnsMethodCalculate.markEndTimeMs("reportClick$default", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveSinglePhotoClick");
        }
        super.i(menuItem, i16);
        SnsMethodCalculate.markEndTimeMs("handleMenuClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveSinglePhotoClick");
        return false;
    }

    @Override // kz3.g
    public void m(c75.s0 holder, nz3.p info, int i16) {
        SnsMethodCalculate.markStartTimeMs("update", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveSinglePhotoClick");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(info, "info");
        super.m(holder, info, i16);
        this.f294690h = info.f1();
        SnsMethodCalculate.markEndTimeMs("update", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveSinglePhotoClick");
    }

    public final void n(int i16) {
        SnsMethodCalculate.markStartTimeMs("reportClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveSinglePhotoClick");
        lq1.x xVar = (lq1.x) bv4.n0.c(lq1.x.class);
        nz3.p pVarC = c();
        String strF1 = pVarC != null ? pVarC.f1() : "";
        gr1.f fVar = (gr1.f) xVar;
        fVar.fa(12076, "ClickFeedCount", 1);
        fVar.ga(12076, "ClickFeedId", strF1);
        fVar.ga(12076, "ClickImageFeedCount", strF1);
        fVar.ma(12076, "BrowseFullScreenImageTime");
        oz3.b0 b0Var = oz3.b0.f323496a;
        nz3.p pVarC2 = c();
        b0Var.b(pVarC2 != null ? pVarC2.f1() : "");
        SnsMethodCalculate.markEndTimeMs("reportClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveSinglePhotoClick");
    }
}
