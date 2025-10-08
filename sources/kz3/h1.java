package kz3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.plugin.sns.model.f6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.r2;
import com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity;
import com.tencent.mm.plugin.sns.ui.flexible.SnsFlexibleVideoActivity;
import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.m1;
import wq4.q84;

/* loaded from: classes4.dex */
public final class h1 extends g {

    /* renamed from: f */
    public final g1 f294720f;

    /* renamed from: g */
    public int f294721g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f294720f = new g1(this, context);
    }

    @Override // kz3.g
    public void a(View view) {
        SnsMethodCalculate.markStartTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveVideoClick");
        super.a(view);
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveVideoClick");
            return;
        }
        nz3.p pVarC = c();
        if (pVarC == null) {
            SnsMethodCalculate.markEndTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveVideoClick");
            return;
        }
        StringBuilder sb6 = new StringBuilder("onsight click ");
        nz3.p pVarC2 = c();
        sb6.append(pVarC2 != null ? pVarC2.c1() : null);
        sb6.append(' ');
        nz3.p pVarC3 = c();
        sb6.append(pVarC3 != null ? pVarC3.f1() : null);
        sb6.append(' ');
        nz3.p pVarC4 = c();
        sb6.append(pVarC4 != null ? Integer.valueOf(pVarC4.hashCode()) : null);
        m2.j("MicroMsg.Improve.VideoClick", sb6.toString(), null);
        TimeLineObject timeLineObjectM1 = pVarC.m1();
        LinkedList linkedList = timeLineObjectM1.ContentObj.f408750h;
        if (linkedList == null || linkedList.size() == 0) {
            m2.e("MicroMsg.Improve.VideoClick", "the obj.ContentObj.MediaObjList is null", null);
            SnsMethodCalculate.markEndTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveVideoClick");
            return;
        }
        q84 q84Var = (q84) timeLineObjectM1.ContentObj.f408750h.get(0);
        String strD = f6.d(l4.ga(), q84Var.f408099d);
        kotlin.jvm.internal.o.f(strD, "getMediaFilePath(...)");
        String strT = pw3.x0.T(q84Var);
        kotlin.jvm.internal.o.f(strT, "getSnsSightName(...)");
        String str = "";
        String strConcat = w6.k(strD.concat(strT)) ? strD.concat(strT) : "";
        if (w6.k(strD + pw3.x0.W(q84Var))) {
            str = strD + pw3.x0.W(q84Var);
        }
        if (w6.k(strD + pw3.x0.a0(q84Var))) {
            strConcat = strD + pw3.x0.a0(q84Var);
            str = strD + pw3.x0.c0(q84Var);
        }
        m2.j("MicroMsg.Improve.VideoClick", "click: sight:" + strConcat + ", thumb:" + str, null);
        int[] iArr = new int[2];
        if (oj.y()) {
            view.getLocationOnScreen(iArr);
        } else {
            view.getLocationInWindow(iArr);
        }
        int width = view.getWidth();
        int height = view.getHeight();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11444, 3);
        if (q84Var.f408100e == 8) {
            m2.j("MicroMsg.Improve.VideoClick", "click to play fake sns video", null);
            Intent intent = new Intent();
            if (timeLineObjectM1.videoTemplate == null) {
                intent.setClassName(b(), "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoActivity");
            } else {
                intent.setClassName(b(), "com.tencent.mm.mj_template.sns.backgroundwork.ui.MaasFakeVideoActivity");
            }
            intent.putExtra("intent_video_is_preview", false);
            intent.putExtra("intent_video_sns_local_id", r2.m(pVarC.c1()));
            intent.putExtra("intent_video_sns_create_time", pVarC.getCreateTime());
            intent.putExtra("intent_left", iArr[0]);
            intent.putExtra("intent_top", iArr[1]);
            intent.putExtra("intent_width", width);
            intent.putExtra("intent_height", height);
            intent.putExtra("intent_video_thumb_path", str);
            intent.putExtra("sns_position", this.f294721g);
            Context contextB = b();
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(contextB, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/improve/item/click/ImproveVideoClick", "click", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            contextB.startActivity((Intent) arrayList.get(0));
            ie0.a.f(contextB, "com/tencent/mm/plugin/sns/ui/improve/item/click/ImproveVideoClick", "click", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            m2.j("MicroMsg.Improve.VideoClick", "it not ad video, use online video activity to play.", null);
            SnsMethodCalculate.markStartTimeMs("jumpToFullScreenUI", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveVideoClick");
            Intent intent2 = new Intent();
            intent2.putExtra("intent_videopath", strConcat);
            intent2.putExtra("intent_thumbpath", str);
            intent2.putExtra("intent_localid", pVarC.c1());
            intent2.putExtra("intent_isad", false);
            intent2.putExtra("intent_from_scene", 0);
            intent2.putExtra("sns_video_scene", 2);
            uy3.l lVar = uy3.l.f376931a;
            m1 m1Var = timeLineObjectM1.actionInfo.f407899m;
            intent2.putExtra("intent_third_sdk_msg", lVar.b(m1Var.f404578d, m1Var.f404580f));
            intent2.putExtra("intent_publish_id", pw3.x0.s0(pVarC.G0()));
            intent2.putExtra("intent_bottom_height", nk.c(b()));
            intent2.putExtra("img_gallery_left", iArr[0]);
            intent2.putExtra("img_gallery_top", iArr[1]);
            intent2.putExtra("img_gallery_width", width);
            intent2.putExtra("img_gallery_height", height);
            intent2.putExtra("sns_position", this.f294721g);
            if (!fz3.d.f234378a.c(pVarC.m1()) || pVarC.isAd()) {
                intent2.setClass(b(), SnsOnlineVideoActivity.class);
                SnsTimelineVideoView snsTimelineVideoViewB = n04.e0.d().b(timeLineObjectM1.Id);
                if (snsTimelineVideoViewB != null && snsTimelineVideoViewB.t()) {
                    intent2.putExtra("intent_fromplayingvideo", true);
                    intent2.putExtra("intent_fromplayingvideo_tlobjid", timeLineObjectM1.Id);
                    intent2.putExtra("intent_session_id", snsTimelineVideoViewB.getSessionId());
                    intent2.putExtra("intent_session_timestamp", snsTimelineVideoViewB.getSessionTimestamp());
                }
                Context contextB2 = b();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent2);
                Collections.reverse(arrayList2);
                ie0.a.d(contextB2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/improve/item/click/ImproveVideoClick", "jumpToFullScreenUI", "(Landroid/view/View;Lcom/tencent/mm/plugin/sns/ui/improve/model/ImproveSnsInfo;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;Ljava/lang/String;Ljava/lang/String;[III)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                contextB2.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(contextB2, "com/tencent/mm/plugin/sns/ui/improve/item/click/ImproveVideoClick", "jumpToFullScreenUI", "(Landroid/view/View;Lcom/tencent/mm/plugin/sns/ui/improve/model/ImproveSnsInfo;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;Ljava/lang/String;Ljava/lang/String;[III)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                Context contextB3 = b();
                kotlin.jvm.internal.o.e(contextB3, "null cannot be cast to non-null type android.app.Activity");
                ((Activity) contextB3).overridePendingTransition(0, 0);
            } else {
                if (view instanceof FlexibleVideoView) {
                    intent2.putExtra("intent_fromplayingvideo", ((FlexibleVideoView) view).getFirstFrameRender());
                }
                SnsFlexibleVideoActivity.f158575e.a(b(), intent2);
            }
            com.tencent.mm.plugin.sns.ui.listener.i.R(b(), pVarC.m1());
            SnsMethodCalculate.markEndTimeMs("jumpToFullScreenUI", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveVideoClick");
        }
        n();
        SnsMethodCalculate.markEndTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveVideoClick");
    }

    @Override // kz3.g
    public View.OnCreateContextMenuListener d() {
        SnsMethodCalculate.markStartTimeMs("getMenuListener", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveVideoClick");
        SnsMethodCalculate.markEndTimeMs("getMenuListener", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveVideoClick");
        return this.f294720f;
    }

    @Override // kz3.g
    public boolean i(MenuItem menuItem, int i16) {
        SnsMethodCalculate.markStartTimeMs("handleMenuClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveVideoClick");
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        if (menuItem.getItemId() == 18 || menuItem.getItemId() == 19) {
            n();
        } else if (menuItem.getItemId() == 10) {
            nz3.p pVarC = c();
            if (pVarC == null) {
                super.i(menuItem, i16);
                SnsMethodCalculate.markEndTimeMs("handleMenuClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveVideoClick");
                return false;
            }
            ((gr1.f) ((lq1.x) bv4.n0.c(lq1.x.class))).ga(12076, "FavFeedCount", pVarC.f1());
        }
        super.i(menuItem, i16);
        SnsMethodCalculate.markEndTimeMs("handleMenuClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveVideoClick");
        return false;
    }

    @Override // kz3.g
    public void m(c75.s0 holder, nz3.p info, int i16) {
        SnsMethodCalculate.markStartTimeMs("update", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveVideoClick");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(info, "info");
        super.m(holder, info, i16);
        this.f294721g = i16;
        SnsMethodCalculate.markEndTimeMs("update", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveVideoClick");
    }

    public final void n() {
        String str;
        SnsMethodCalculate.markStartTimeMs("clickReport", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveVideoClick");
        nz3.p pVarC = c();
        if (pVarC == null) {
            SnsMethodCalculate.markEndTimeMs("clickReport", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveVideoClick");
            return;
        }
        String strF1 = pVarC.f1();
        nz3.p pVarC2 = c();
        Integer numValueOf = pVarC2 != null ? Integer.valueOf(pVarC2.getType()) : null;
        if (numValueOf != null && numValueOf.intValue() == 15) {
            str = "ClickSightFeedCount";
        } else {
            if (numValueOf == null || numValueOf.intValue() != 5) {
                SnsMethodCalculate.markEndTimeMs("clickReport", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveVideoClick");
                return;
            }
            str = "ClickVideoFeedCount";
        }
        gr1.f fVar = (gr1.f) ((lq1.x) bv4.n0.c(lq1.x.class));
        fVar.fa(12076, "ClickFeedCount", 1);
        fVar.ga(12076, "ClickFeedId", strF1);
        fVar.ga(12076, str, strF1);
        fVar.ma(12076, "BrowseFullScreenSightTime");
        oz3.b0 b0Var = oz3.b0.f323496a;
        nz3.p pVarC3 = c();
        b0Var.b(pVarC3 != null ? pVarC3.f1() : "");
        nz3.p pVarC4 = c();
        b0Var.c(pVarC4 != null ? pVarC4.f1() : "", 1);
        SnsMethodCalculate.markEndTimeMs("clickReport", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveVideoClick");
    }
}
