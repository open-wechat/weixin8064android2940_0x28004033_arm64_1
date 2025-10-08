package pw3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Vibrator;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI;
import com.tencent.mm.plugin.sns.ui.SnsTimeLineUI;
import com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.h7;
import com.tencent.mm.storage.o3;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.lk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.x1;
import org.json.JSONException;
import wq4.mv5;

/* loaded from: classes4.dex */
public final class c1 {
    public c1(kotlin.jvm.internal.i iVar) {
    }

    public static int a(c1 c1Var, int i16, boolean z16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("characterCount2TextCount$default", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        if ((i17 & 2) != 0) {
            z16 = true;
        }
        c1Var.getClass();
        SnsMethodCalculate.markStartTimeMs("characterCount2TextCount", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        int iCeil = (int) (z16 ? Math.ceil(i16 / 2.0d) : Math.floor(i16 / 2.0d));
        SnsMethodCalculate.markEndTimeMs("characterCount2TextCount", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        SnsMethodCalculate.markEndTimeMs("characterCount2TextCount$default", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        return iCeil;
    }

    public final boolean b(int i16) {
        SnsMethodCalculate.markStartTimeMs("checkEnableShowGroupByExtFlag", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        boolean z16 = (i16 & 3) == 3 || (i16 & 5) == 5 || (i16 & 1025) == 1025 || (i16 & 513) == 513;
        SnsMethodCalculate.markEndTimeMs("checkEnableShowGroupByExtFlag", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        return z16;
    }

    public final boolean c(SnsObject snsObject) {
        SnsMethodCalculate.markStartTimeMs("checkHaveBlackContactListOrTagListBySnsObject", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        if (snsObject == null) {
            SnsMethodCalculate.markEndTimeMs("checkHaveBlackContactListOrTagListBySnsObject", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
            return false;
        }
        if ((snsObject.ExtFlag & 2) > 0 && !x8.L0(snsObject.BlackList)) {
            SnsMethodCalculate.markEndTimeMs("checkHaveBlackContactListOrTagListBySnsObject", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
            return true;
        }
        if ((snsObject.ExtFlag & 1024) <= 0 || x8.L0(snsObject.BlackContactTagIdList)) {
            SnsMethodCalculate.markEndTimeMs("checkHaveBlackContactListOrTagListBySnsObject", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
            return false;
        }
        SnsMethodCalculate.markEndTimeMs("checkHaveBlackContactListOrTagListBySnsObject", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        return true;
    }

    public final boolean d(SnsObject snsObject) {
        SnsMethodCalculate.markStartTimeMs("checkHaveBlackTagList", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        if (snsObject == null) {
            SnsMethodCalculate.markEndTimeMs("checkHaveBlackTagList", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
            return false;
        }
        if ((snsObject.ExtFlag & 1024) <= 0 || x8.L0(snsObject.BlackContactTagIdList)) {
            SnsMethodCalculate.markEndTimeMs("checkHaveBlackTagList", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
            return false;
        }
        SnsMethodCalculate.markEndTimeMs("checkHaveBlackTagList", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        return true;
    }

    public final boolean e(SnsObject snsObject) {
        SnsMethodCalculate.markStartTimeMs("checkHaveGroupContactListOrTagListBySnsObject", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        if (snsObject == null) {
            SnsMethodCalculate.markEndTimeMs("checkHaveGroupContactListOrTagListBySnsObject", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
            return false;
        }
        if ((snsObject.ExtFlag & 4) > 0 && !x8.L0(snsObject.GroupUser)) {
            SnsMethodCalculate.markEndTimeMs("checkHaveGroupContactListOrTagListBySnsObject", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
            return true;
        }
        if ((snsObject.ExtFlag & 512) <= 0 || x8.L0(snsObject.GroupContactTagIdList)) {
            SnsMethodCalculate.markEndTimeMs("checkHaveGroupContactListOrTagListBySnsObject", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
            return false;
        }
        SnsMethodCalculate.markEndTimeMs("checkHaveGroupContactListOrTagListBySnsObject", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        return true;
    }

    public final boolean f(SnsObject snsObject) {
        SnsMethodCalculate.markStartTimeMs("checkHaveGroupTagList", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        if (snsObject == null) {
            SnsMethodCalculate.markEndTimeMs("checkHaveGroupTagList", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
            return false;
        }
        if ((snsObject.ExtFlag & 512) <= 0 || x8.L0(snsObject.GroupContactTagIdList)) {
            SnsMethodCalculate.markEndTimeMs("checkHaveGroupTagList", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
            return false;
        }
        SnsMethodCalculate.markEndTimeMs("checkHaveGroupTagList", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        return true;
    }

    public final void g(SnsInfo snsInfo, CharSequence charSequence) {
        SnsMethodCalculate.markStartTimeMs("checkStyleAndReplaceClickSpanColor", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("checkStyleAndReplaceClickSpanColor", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
            return;
        }
        if (snsInfo.isAd()) {
            SnsMethodCalculate.markEndTimeMs("checkStyleAndReplaceClickSpanColor", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
            return;
        }
        TimeLineObject timeLine = snsInfo.getTimeLine();
        SnsMethodCalculate.markStartTimeMs("checkStyleAndReplaceClickSpanColor", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        h(charSequence, kx3.g.f294502d.y(timeLine));
        SnsMethodCalculate.markEndTimeMs("checkStyleAndReplaceClickSpanColor", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        SnsMethodCalculate.markEndTimeMs("checkStyleAndReplaceClickSpanColor", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
    }

    public final void h(CharSequence charSequence, boolean z16) {
        int i16;
        SnsMethodCalculate.markStartTimeMs("checkStyleAndReplaceClickSpanColor", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        SnsMethodCalculate.markStartTimeMs("getLinkSpanColor", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        if (z16) {
            kx3.g.t();
            i16 = R.color.af9;
        } else {
            q();
            i16 = R.color.Link_100;
        }
        SnsMethodCalculate.markEndTimeMs("getLinkSpanColor", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        int iD = is4.a.d(a3.f181960a, i16);
        SnsMethodCalculate.markStartTimeMs("forceReplaceClickSpanTextColor", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        if (charSequence instanceof Spannable) {
            Spannable spannable = (Spannable) charSequence;
            com.tencent.mm.pluginsdk.ui.span.x0[] x0VarArr = (com.tencent.mm.pluginsdk.ui.span.x0[]) spannable.getSpans(0, spannable.length(), com.tencent.mm.pluginsdk.ui.span.x0.class);
            kotlin.jvm.internal.o.d(x0VarArr);
            for (com.tencent.mm.pluginsdk.ui.span.x0 x0Var : x0VarArr) {
                x0Var.setColor(iD, x0Var.getBgColor());
            }
        }
        SnsMethodCalculate.markEndTimeMs("forceReplaceClickSpanTextColor", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        SnsMethodCalculate.markEndTimeMs("checkStyleAndReplaceClickSpanColor", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
    }

    public final void i(String tag, SnsObject snsObject, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("debugPrintSnsObjectVisibilityInfo", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        kotlin.jvm.internal.o.g(tag, "tag");
        if (snsObject == null) {
            SnsMethodCalculate.markEndTimeMs("debugPrintSnsObjectVisibilityInfo", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
            return;
        }
        String str = z16 ? ", " : "\n ";
        StringBuilder sb6 = new StringBuilder("debugPrintSnsObjectVisibilityInfo:");
        sb6.append(str);
        sb6.append("SnsObject#Id=" + snsObject.Id);
        sb6.append(str);
        sb6.append("ExtFlag=" + snsObject.ExtFlag);
        sb6.append(str);
        StringBuilder sb7 = new StringBuilder("showGroupList=");
        sb7.append((snsObject.ExtFlag & 4) > 0);
        sb6.append(sb7.toString());
        sb6.append(str);
        StringBuilder sb8 = new StringBuilder("showGroupTagList=");
        sb8.append((snsObject.ExtFlag & 512) > 0);
        sb6.append(sb8.toString());
        sb6.append(str);
        StringBuilder sb9 = new StringBuilder("showBlackList=");
        sb9.append((snsObject.ExtFlag & 2) > 0);
        sb6.append(sb9.toString());
        sb6.append(str);
        StringBuilder sb10 = new StringBuilder("showBlackTagList=");
        sb10.append((snsObject.ExtFlag & 1024) > 0);
        sb6.append(sb10.toString());
        sb6.append(str);
        sb6.append("GroupUser Size: " + snsObject.GroupUser.size());
        sb6.append(str);
        sb6.append("BlackList Size: " + snsObject.BlackList.size());
        sb6.append(str);
        sb6.append("BlackContactTagIdList:" + snsObject.BlackContactTagIdList);
        sb6.append(str);
        sb6.append("GroupContactTagIdList:" + snsObject.GroupContactTagIdList);
        sb6.append(str);
        sb6.append("IsStar:" + snsObject.InTopList);
        m2.j(tag, sb6.toString(), null);
        SnsMethodCalculate.markEndTimeMs("debugPrintSnsObjectVisibilityInfo", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean j(com.tencent.mm.plugin.sns.storage.SnsInfo r10) {
        /*
            r9 = this;
            java.lang.String r0 = "enableShowCommentEntrance"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            r2 = 0
            if (r10 != 0) goto Le
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        Le:
            boolean r3 = r10.isExtFlag()
            java.lang.String r4 = r10.getUserName()
            java.lang.String r5 = "isUserChatOnlyOrBlackContact"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r1)
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.K0(r4)
            r7 = 1
            if (r6 == 0) goto L28
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r1)
        L26:
            r4 = r2
            goto L54
        L28:
            java.lang.Class<r53.i3> r6 = r53.i3.class
            wg0.a r6 = rg0.j1.s(r6)
            r53.i3 r6 = (r53.i3) r6
            com.tencent.mm.plugin.messenger.foundation.u1 r6 = (com.tencent.mm.plugin.messenger.foundation.u1) r6
            com.tencent.mm.storage.o3 r6 = r6.fa()
            com.tencent.mm.storage.d3 r4 = r6.q(r4)
            if (r4 == 0) goto L50
            boolean r6 = r4.r2()
            if (r6 != 0) goto L4b
            boolean r4 = r4.B2()
            if (r4 == 0) goto L49
            goto L4b
        L49:
            r4 = r2
            goto L4c
        L4b:
            r4 = r7
        L4c:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r1)
            goto L54
        L50:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r1)
            goto L26
        L54:
            if (r3 == 0) goto L5a
            if (r4 == 0) goto L5a
            r3 = r2
            goto L5f
        L5a:
            if (r3 != 0) goto L5f
            if (r4 != 0) goto L5f
            r3 = r7
        L5f:
            java.lang.String r5 = r10.getUserName()
            java.lang.String r6 = com.tencent.mm.plugin.sns.model.l4.lb()
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.D0(r5, r6)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r8 = "enableShowCommentEntrance: "
            r6.<init>(r8)
            java.lang.String r8 = r10.getSnsId()
            r6.append(r8)
            java.lang.String r8 = ", "
            r6.append(r8)
            boolean r10 = r10.isExtFlag()
            r6.append(r10)
            r6.append(r8)
            r6.append(r4)
            r6.append(r8)
            r6.append(r5)
            java.lang.String r10 = r6.toString()
            r4 = 0
            java.lang.String r6 = "MicroMsg.SnsUtilExt"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r10, r4)
            if (r3 != 0) goto L9f
            if (r5 == 0) goto La0
        L9f:
            r2 = r7
        La0:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: pw3.c1.j(com.tencent.mm.plugin.sns.storage.SnsInfo):boolean");
    }

    public final Drawable k(Context context, TimeLineObject timeLineObject) {
        Drawable drawableD;
        SnsMethodCalculate.markStartTimeMs("getCommentButtonIconDrawable", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        kotlin.jvm.internal.o.g(context, "context");
        if (kx3.g.f294502d.y(timeLineObject)) {
            drawableD = is4.a.i(context, R.drawable.icon_spring2024_comment);
            kotlin.jvm.internal.o.d(drawableD);
        } else {
            drawableD = lk.d(context, R.attr.iu);
            kotlin.jvm.internal.o.d(drawableD);
        }
        SnsMethodCalculate.markEndTimeMs("getCommentButtonIconDrawable", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        return drawableD;
    }

    public final int l(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("getCommentLikeIconColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        if (z16) {
            kx3.g.t();
            SnsMethodCalculate.markEndTimeMs("getCommentLikeIconColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
            return R.color.af9;
        }
        q();
        SnsMethodCalculate.markEndTimeMs("getCommentLikeIconColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        return R.color.Link_100;
    }

    public final int m(TimeLineObject timeLineObject) {
        SnsMethodCalculate.markStartTimeMs("getDeleteIconColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        if (kx3.g.f294502d.y(timeLineObject)) {
            kx3.g.t();
            SnsMethodCalculate.markEndTimeMs("getDeleteIconColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
            return R.color.af9;
        }
        q();
        SnsMethodCalculate.markEndTimeMs("getDeleteIconColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        return R.color.Link_100;
    }

    public final CharSequence n(String remarkname, String username, di5.p clickCb) {
        SnsMethodCalculate.markStartTimeMs("getDisplayRemarkSpan", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        kotlin.jvm.internal.o.g(remarkname, "remarkname");
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(clickCb, "clickCb");
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = a3.f181960a;
        ((w90.e) xVar).getClass();
        SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(context, remarkname);
        com.tencent.mm.pluginsdk.ui.span.b1 b1Var = new com.tencent.mm.pluginsdk.ui.span.b1(remarkname, new y0(clickCb, username));
        b1Var.f180728f = Boolean.FALSE;
        spannableStringI.setSpan(b1Var, 0, remarkname.length(), 33);
        SnsMethodCalculate.markEndTimeMs("getDisplayRemarkSpan", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        return spannableStringI;
    }

    public final int o(TimeLineObject timeLineObject) {
        SnsMethodCalculate.markStartTimeMs("getGroupPermissionIconColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        if (kx3.g.f294502d.y(timeLineObject)) {
            kx3.g.t();
            SnsMethodCalculate.markEndTimeMs("getGroupPermissionIconColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
            return R.color.af9;
        }
        q();
        SnsMethodCalculate.markEndTimeMs("getGroupPermissionIconColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        return R.color.Link_100;
    }

    public final Drawable p(Context context, boolean z16, int i16, int i17) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("getLikeIconDrawable", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        kotlin.jvm.internal.o.g(context, "context");
        int color = context.getResources().getColor(l(z16));
        if (z16) {
            Drawable drawableS = kx3.g.s(color, i16, i17);
            SnsMethodCalculate.markEndTimeMs("getLikeIconDrawable", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
            return drawableS;
        }
        SnsMethodCalculate.markStartTimeMs("getLikeIconResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        SnsMethodCalculate.markEndTimeMs("getLikeIconResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        Drawable drawableE = gk.e(context, R.raw.friendactivity_likeicon, color);
        drawableE.setBounds(0, 0, i16, i17);
        drawableE.clearColorFilter();
        SnsMethodCalculate.markEndTimeMs("getLikeIconDrawable", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        return drawableE;
    }

    public final int q() {
        SnsMethodCalculate.markStartTimeMs("getNormalLinkColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        SnsMethodCalculate.markEndTimeMs("getNormalLinkColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        return R.color.Link_100;
    }

    public final int r(Context context) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("getPLTextWidthOnLargeWindow", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        boolean z17 = context instanceof SnsTimeLineUI;
        int iE = 0;
        if (z17 || (context instanceof ImproveSnsTimelineUI)) {
            if (z17) {
                SnsMethodCalculate.markStartTimeMs("getEnableLargeUI", "com.tencent.mm.plugin.sns.ui.improve.component.old.TimelineFeedImproveConfigUIC$Companion");
                SnsMethodCalculate.markStartTimeMs("access$getEnableLargeUI$cp", "com.tencent.mm.plugin.sns.ui.improve.component.old.TimelineFeedImproveConfigUIC");
                z16 = cz3.a.f207036d;
                SnsMethodCalculate.markEndTimeMs("access$getEnableLargeUI$cp", "com.tencent.mm.plugin.sns.ui.improve.component.old.TimelineFeedImproveConfigUIC");
                SnsMethodCalculate.markEndTimeMs("getEnableLargeUI", "com.tencent.mm.plugin.sns.ui.improve.component.old.TimelineFeedImproveConfigUIC$Companion");
            } else {
                SnsMethodCalculate.markStartTimeMs("getEnableLargeUI", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveConfigUIC$Companion");
                SnsMethodCalculate.markStartTimeMs("access$getEnableLargeUI$cp", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveConfigUIC");
                z16 = com.tencent.mm.plugin.sns.ui.improve.component.m.f159050d;
                SnsMethodCalculate.markEndTimeMs("access$getEnableLargeUI$cp", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveConfigUIC");
                SnsMethodCalculate.markEndTimeMs("getEnableLargeUI", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveConfigUIC$Companion");
            }
            if (z16) {
                iE = lk.e(a3.f181960a, R.dimen.aav);
            }
        } else {
            z16 = false;
        }
        m2.j("MicroMsg.SnsUtilExt", "getPLTextViewHeightOnLargeWindow=" + iE + ", inLargeWindow=" + z16 + ' ', null);
        SnsMethodCalculate.markEndTimeMs("getPLTextWidthOnLargeWindow", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        return iE;
    }

    public final int s(TimeLineObject timeLineObject) {
        SnsMethodCalculate.markStartTimeMs("getStarIconColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        if (kx3.g.f294502d.y(timeLineObject)) {
            kx3.g.t();
            SnsMethodCalculate.markEndTimeMs("getStarIconColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
            return R.color.af9;
        }
        q();
        SnsMethodCalculate.markEndTimeMs("getStarIconColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        return R.color.Link_100;
    }

    public final CharSequence t(Context context, String snsId, boolean z16, LinkedList withTaList) throws JSONException {
        String strJ;
        String str;
        Iterator it;
        boolean z17;
        String str2;
        String str3;
        CharSequence charSequenceN;
        String str4 = "getWithTaText";
        String str5 = "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion";
        SnsMethodCalculate.markStartTimeMs("getWithTaText", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        kotlin.jvm.internal.o.g(snsId, "snsId");
        kotlin.jvm.internal.o.g(withTaList, "withTaList");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a3.j(R.string.jge));
        StringBuffer stringBuffer = new StringBuffer();
        Boolean boolValueOf = Boolean.valueOf(z16);
        Vibrator vibrator = x0.f331597a;
        SnsMethodCalculate.markStartTimeMs("getWithTaUsernameList", "com.tencent.mm.plugin.sns.data.SnsUtil");
        ArrayList arrayList = new ArrayList();
        h7 h7VarTa = l4.Ta();
        String strLb = l4.lb();
        Iterator it5 = withTaList.iterator();
        boolean z18 = false;
        while (it5.hasNext()) {
            String str6 = ((mv5) it5.next()).f405204d;
            h7 h7Var = h7VarTa;
            d3 d3VarN = ((o3) h7VarTa).n(str6, true);
            if (str6.equals(strLb)) {
                h7VarTa = h7Var;
                z18 = true;
            } else {
                if (boolValueOf.booleanValue() || (!d3VarN.r2() && d3VarN.u2())) {
                    arrayList.add(str6);
                }
                h7VarTa = h7Var;
            }
        }
        if (z18) {
            arrayList.add(0, strLb);
        }
        SnsMethodCalculate.markEndTimeMs("getWithTaUsernameList", "com.tencent.mm.plugin.sns.data.SnsUtil");
        String strLb2 = l4.lb();
        Iterator it6 = arrayList.iterator();
        boolean z19 = false;
        while (it6.hasNext()) {
            String str7 = (String) it6.next();
            if (z19) {
                spannableStringBuilder.append((CharSequence) "\u3001");
                stringBuffer.append("#");
            } else {
                spannableStringBuilder.append((CharSequence) "");
                z19 = true;
            }
            z0 z0Var = new z0(snsId);
            if (kotlin.jvm.internal.o.b(str7, strLb2)) {
                String strJ2 = a3.j(R.string.w1);
                kotlin.jvm.internal.o.f(strJ2, "getString(...)");
                kotlin.jvm.internal.o.d(strLb2);
                charSequenceN = n(strJ2, strLb2, z0Var);
                str2 = str4;
                str3 = str5;
                str = strLb2;
                it = it6;
                z17 = z19;
            } else {
                ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
                str = strLb2;
                String strE = x1.e(str7);
                kotlin.jvm.internal.o.d(strE);
                it = it6;
                z17 = z19;
                SnsMethodCalculate.markStartTimeMs("withFriends", "com.tencent.mm.plugin.sns.model.withta.UtilsKt");
                ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
                String strE2 = x1.e(strE);
                dx3.k kVar = dx3.k.f216975a;
                str2 = str4;
                if (!kVar.s().contains(strE2)) {
                    kVar.s().add(strE2);
                }
                Collection collectionS = kVar.s();
                if (kVar.s().size() > 3) {
                    ArrayList arrayListS = kVar.s();
                    str3 = str5;
                    Collection collectionSubList = arrayListS.subList(0, 3);
                    kotlin.jvm.internal.o.f(collectionSubList, "subList(...)");
                    collectionS = collectionSubList;
                } else {
                    str3 = str5;
                }
                String strJ3 = a3.j(R.string.jhy);
                kotlin.jvm.internal.o.f(strJ3, "getString(...)");
                String str8 = String.format(strJ3, Arrays.copyOf(new Object[]{ph5.n0.e0(collectionS, "\u3001", null, null, 0, null, null, 62, null)}, 1));
                kotlin.jvm.internal.o.f(str8, "format(...)");
                SnsMethodCalculate.markStartTimeMs("setWithFriendsStr", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
                dx3.k.f216977c = str8;
                SnsMethodCalculate.markEndTimeMs("setWithFriendsStr", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp");
                SnsMethodCalculate.markEndTimeMs("withFriends", "com.tencent.mm.plugin.sns.model.withta.UtilsKt");
                kotlin.jvm.internal.o.d(str7);
                charSequenceN = n(strE, str7, z0Var);
            }
            spannableStringBuilder.append(charSequenceN);
            stringBuffer.append(str7);
            strLb2 = str;
            it6 = it;
            z19 = z17;
            str5 = str3;
            str4 = str2;
        }
        String str9 = str4;
        String str10 = str5;
        if (context instanceof SnsTimeLineUI) {
            lp1.g.f299044a.p("MomentsTogetherTailActionTimeline", snsId, "CCUserList", stringBuffer);
        } else if (context instanceof SnsCommentDetailUI) {
            lp1.g.f299044a.p("MomentsTogetherTailActionFeed", snsId, "CCUserList", stringBuffer);
        }
        if (arrayList.isEmpty()) {
            spannableStringBuilder.clear();
        }
        int size = withTaList.size();
        int size2 = arrayList.size();
        SnsMethodCalculate.markStartTimeMs("getWithTaStr", "com.tencent.mm.plugin.sns.data.SnsUtil");
        if (size2 == 1) {
            if (size2 < size) {
                strJ = a3.j(R.string.jgh);
                SnsMethodCalculate.markEndTimeMs("getWithTaStr", "com.tencent.mm.plugin.sns.data.SnsUtil");
            } else {
                strJ = a3.j(R.string.jgg);
                SnsMethodCalculate.markEndTimeMs("getWithTaStr", "com.tencent.mm.plugin.sns.data.SnsUtil");
            }
        } else if (size2 <= 1) {
            strJ = a3.j(R.string.j9q);
            SnsMethodCalculate.markEndTimeMs("getWithTaStr", "com.tencent.mm.plugin.sns.data.SnsUtil");
        } else if (size2 < size) {
            strJ = a3.j(R.string.jgf);
            SnsMethodCalculate.markEndTimeMs("getWithTaStr", "com.tencent.mm.plugin.sns.data.SnsUtil");
        } else {
            strJ = a3.j(R.string.jgg);
            SnsMethodCalculate.markEndTimeMs("getWithTaStr", "com.tencent.mm.plugin.sns.data.SnsUtil");
        }
        spannableStringBuilder.append((CharSequence) strJ);
        SnsMethodCalculate.markEndTimeMs(str9, str10);
        return spannableStringBuilder;
    }

    public final boolean u(Context context) {
        SnsMethodCalculate.markStartTimeMs("isTimelineUIContext", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        boolean z16 = (context instanceof SnsTimeLineUI) || (context instanceof ImproveSnsTimelineUI);
        SnsMethodCalculate.markEndTimeMs("isTimelineUIContext", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        return z16;
    }
}
