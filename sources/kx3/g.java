package kx3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.a4;
import com.tencent.mm.app.m0;
import com.tencent.mm.app.x;
import com.tencent.mm.app.z3;
import com.tencent.mm.plugin.sns.config.RCSnsSpring2024RedDotVisibility;
import com.tencent.mm.plugin.sns.statistics.b0;
import com.tencent.mm.plugin.sns.statistics.c0;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.SnsSpringUploadUI;
import com.tencent.mm.plugin.sns.ui.SnsUploadUI;
import com.tencent.mm.plugin.sns.ui.SnsUserUI;
import com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import dz0.w6;
import iw1.e0;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import kotlin.jvm.internal.o;
import pp2.f5;
import rg0.j1;
import tw4.h4;
import v52.f1;
import v55.c1;
import wq4.d06;
import wq4.e06;
import wq4.kx5;
import wq4.r50;
import wq4.s12;
import wq4.zg0;
import wq4.zv5;
import y00.h0;

/* loaded from: classes4.dex */
public final class g implements z3 {

    /* renamed from: d */
    public static final g f294502d;

    /* renamed from: e */
    public static final String f294503e;

    /* renamed from: f */
    public static final r4 f294504f;

    /* renamed from: g */
    public static e06 f294505g;

    /* renamed from: h */
    public static int f294506h;

    /* renamed from: i */
    public static String f294507i;

    /* renamed from: m */
    public static final boolean f294508m;

    static {
        g gVar = new g();
        f294502d = gVar;
        String str = h0.f428584a;
        f294503e = h0.f428585b;
        r4 r4VarG = r4.G();
        f294504f = r4VarG;
        f294505g = new e06();
        f294507i = "sns_normal_mode";
        try {
            byte[] bArrJ = r4VarG.j("SnsSpring2024Config_V0");
            if (bArrJ != null) {
                f294505g.parseFrom(bArrJ);
            }
            boolean z16 = System.currentTimeMillis() - r4VarG.p("sns_spring_ui_crash_time_ms", 0L) <= 3600000;
            f294508m = z16;
            f294507i = I() ? "sns_spring_mode" : "sns_normal_mode";
            a4.a(gVar);
            m2.j("MicroMsg.SnsSpringLogic", "init config=" + gVar.J(f294505g) + " snsProtectForUICrash:" + z16, null);
            if (vs4.c.a()) {
                int iR = j1.u().d().r(y2.USERINFO_SNS_CRASH_PROTECT_INT_SYNC, 0);
                if (iR == 1) {
                    f294508m = false;
                } else {
                    if (iR != 3) {
                        return;
                    }
                    f294508m = false;
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.SnsSpringLogic", e16, "SnsSpringLogic init Error", new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void D(android.content.Context r36, com.tencent.mm.protocal.protobuf.TimeLineObject r37, boolean r38) {
        /*
            Method dump skipped, instructions count: 843
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kx3.g.D(android.content.Context, com.tencent.mm.protocal.protobuf.TimeLineObject, boolean):void");
    }

    public static final void E(Activity activity) {
        SnsMethodCalculate.markStartTimeMs("launchUploadSnsSpring", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        o.g(activity, "activity");
        h[] hVarArr = h.f294509d;
        SnsMethodCalculate.markStartTimeMs("buildIntentForLaunchUploadSnsSpring$default", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        Intent intent = new Intent();
        d(activity, intent, 1);
        SnsMethodCalculate.markEndTimeMs("buildIntentForLaunchUploadSnsSpring$default", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(1006);
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/sns/spring/SnsSpringLogic", "launchUploadSnsSpring", "(Landroid/app/Activity;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        if (activity instanceof ImproveSnsTimelineUI) {
            b0 b0Var = c0.f155083a;
            SnsMethodCalculate.markStartTimeMs("fromSpringSheetOnTimeline", "com.tencent.mm.plugin.sns.statistics.SnsPublishProcessReport$Companion");
            lp1.f fVar = lp1.g.f299044a;
            fVar.i("SnsPublishProcess", "fromPage", 1);
            fVar.i("SnsPublishProcess", "source_", 10L);
            SnsMethodCalculate.markEndTimeMs("fromSpringSheetOnTimeline", "com.tencent.mm.plugin.sns.statistics.SnsPublishProcessReport$Companion");
        } else if (activity instanceof SnsUserUI) {
            b0 b0Var2 = c0.f155083a;
            SnsMethodCalculate.markStartTimeMs("fromSpringSheetOnUserPage", "com.tencent.mm.plugin.sns.statistics.SnsPublishProcessReport$Companion");
            lp1.f fVar2 = lp1.g.f299044a;
            fVar2.i("SnsPublishProcess", "fromPage", 2);
            fVar2.i("SnsPublishProcess", "source_", 10L);
            SnsMethodCalculate.markEndTimeMs("fromSpringSheetOnUserPage", "com.tencent.mm.plugin.sns.statistics.SnsPublishProcessReport$Companion");
        }
        a aVar = a.f294491a;
        SnsMethodCalculate.markStartTimeMs("markClickActivityPostEntrance", "com.tencent.mm.plugin.sns.spring.SnsActivityPostAction31314Reporter");
        if (a.f294492b) {
            SnsMethodCalculate.markStartTimeMs("markClickActivityPostEntranceAfterConsume", "com.tencent.mm.plugin.sns.spring.SnsActivityPostAction31314Reporter");
            aVar.a(3);
            SnsMethodCalculate.markEndTimeMs("markClickActivityPostEntranceAfterConsume", "com.tencent.mm.plugin.sns.spring.SnsActivityPostAction31314Reporter");
            a.f294492b = false;
        }
        aVar.a(5);
        SnsMethodCalculate.markEndTimeMs("markClickActivityPostEntrance", "com.tencent.mm.plugin.sns.spring.SnsActivityPostAction31314Reporter");
        SnsMethodCalculate.markEndTimeMs("launchUploadSnsSpring", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void H(android.content.Context r18, android.view.View r19, int r20, boolean r21, java.lang.Integer r22, java.lang.Integer r23, android.view.View.OnClickListener r24) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 415
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kx3.g.H(android.content.Context, android.view.View, int, boolean, java.lang.Integer, java.lang.Integer, android.view.View$OnClickListener):void");
    }

    public static final boolean I() {
        SnsMethodCalculate.markStartTimeMs("snsSpringStyleEnable", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        if (f294508m) {
            SnsMethodCalculate.markEndTimeMs("snsSpringStyleEnable", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return false;
        }
        int iR = j1.u().d().r(y2.USERINFO_SNS_SPRING_2024_STYLE_STATUS_INT_SYNC, -1);
        if (iR == 0) {
            m2.j("MicroMsg.SnsSpringLogic", "local set not show spring style", null);
            SnsMethodCalculate.markEndTimeMs("snsSpringStyleEnable", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return false;
        }
        if (iR == 1) {
            m2.j("MicroMsg.SnsSpringLogic", "local set show spring style", null);
            SnsMethodCalculate.markEndTimeMs("snsSpringStyleEnable", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return true;
        }
        if (!f294502d.B()) {
            m2.j("MicroMsg.SnsSpringLogic", "snsSpringStyleEnable: xconfig failed", null);
            SnsMethodCalculate.markEndTimeMs("snsSpringStyleEnable", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return false;
        }
        int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("SnsSpringFestivalYear", 0);
        if (iB != f294506h) {
            f294506h = iB;
            m2.j("MicroMsg.SnsSpringLogic", "AV_Item_Key_SnsSpringFestivalYear:" + f294506h, null);
        }
        boolean z16 = iB == 2025 || f294505g.f397820g == 2025;
        SnsMethodCalculate.markEndTimeMs("snsSpringStyleEnable", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        return z16;
    }

    public static final void K(kx5 kx5Var) {
        SnsMethodCalculate.markStartTimeMs("updateSnsServerConfig", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        e06 e06Var = kx5Var != null ? kx5Var.f403569t : null;
        m2.j("MicroMsg.SnsSpringLogic", "updateSnsServerConfig: " + f294502d.J(e06Var), null);
        if (e06Var != null) {
            f294505g = e06Var;
        } else {
            f294505g = new e06();
        }
        f294507i = I() ? "sns_spring_mode" : "sns_normal_mode";
        f294504f.D("SnsSpring2024Config_V0", f294505g.toByteArray());
        SnsMethodCalculate.markEndTimeMs("updateSnsServerConfig", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
    }

    public static final Intent c(Context context, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("buildIntentForLaunchUploadSnsNormal", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        o.g(context, "context");
        o.g(intent, "intent");
        m2.j("MicroMsg.SnsSpringLogic", "buildIntentForLaunchUploadSnsNormal: from " + context, null);
        intent.setClass(context, SnsUploadUI.class);
        intent.putExtra("KSnsPostManu", true);
        intent.putExtra("KTouchCameraTime", x8.i1());
        intent.putExtra("sns_comment_type", 1);
        intent.putExtra("is_spring", false);
        SnsMethodCalculate.markEndTimeMs("buildIntentForLaunchUploadSnsNormal", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        return intent;
    }

    public static final Intent d(Context context, Intent intent, int i16) {
        SnsMethodCalculate.markStartTimeMs("buildIntentForLaunchUploadSnsSpring", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        o.g(context, "context");
        o.g(intent, "intent");
        m2.j("MicroMsg.SnsSpringLogic", "buildIntentForLaunchUploadSnsSpring: from " + context + ", feedType=" + i16, null);
        intent.setClass(context, SnsSpringUploadUI.class);
        intent.putExtra("KSnsPostManu", true);
        intent.putExtra("KTouchCameraTime", x8.i1());
        intent.putExtra("sns_comment_type", 1);
        intent.putExtra("is_spring", true);
        intent.putExtra("spring_feed_type", i16);
        SnsMethodCalculate.markEndTimeMs("buildIntentForLaunchUploadSnsSpring", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        return intent;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean f() {
        /*
            java.lang.String r0 = "canNowShowRedDotForTimeLinePost"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.spring.SnsSpringLogic"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            boolean r2 = v()
            if (r2 == 0) goto L1d
            kx3.g r2 = kx3.g.f294502d
            boolean r3 = r2.u()
            if (r3 != 0) goto L1d
            boolean r2 = r2.j()
            if (r2 == 0) goto L1d
            r2 = 1
            goto L1e
        L1d:
            r2 = 0
        L1e:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kx3.g.f():boolean");
    }

    public static final boolean i(Integer num) {
        SnsMethodCalculate.markStartTimeMs("checkYearValid", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        boolean z16 = false;
        if (num == null) {
            SnsMethodCalculate.markEndTimeMs("checkYearValid", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return false;
        }
        SnsMethodCalculate.markStartTimeMs("isLocalDebugConfigOpen", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        boolean z17 = j1.u().d().r(y2.USERINFO_SNS_SPRING_2024_STYLE_STATUS_INT_SYNC, -1) == 1;
        SnsMethodCalculate.markEndTimeMs("isLocalDebugConfigOpen", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        if (z17 && num.intValue() == 2025) {
            SnsMethodCalculate.markEndTimeMs("checkYearValid", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return true;
        }
        int i16 = f294505g.f397820g;
        if (i16 != 0 && i16 == num.intValue()) {
            SnsMethodCalculate.markEndTimeMs("checkYearValid", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return true;
        }
        int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("SnsSpringFestivalYear", 0);
        if (iB != 0 && iB == num.intValue()) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("checkYearValid", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        return z16;
    }

    public static final h4 k(Context context) {
        SnsMethodCalculate.markStartTimeMs("createPostSheetSpringMenuItem", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        o.g(context, "context");
        m2.j("MicroMsg.SnsSpringLogic", "createPostSheetSpringMenuItem: ", null);
        h4 h4Var = new h4(context, 8, 0);
        h4Var.f367656i = f294502d.m(context);
        h4Var.f367660p = context.getString(R.string.m6q);
        h4Var.H = new e(context);
        SnsMethodCalculate.markEndTimeMs("createPostSheetSpringMenuItem", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        return h4Var;
    }

    public static final void l(WeImageView weImageView, TextView textView, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("doSpringUnLike", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        if (textView != null) {
            textView.setImportantForAccessibility(2);
            textView.setText(R.string.m6s);
            textView.announceForAccessibility(is4.a.r(textView.getContext(), R.string.ma0));
            textView.setImportantForAccessibility(1);
        }
        if (weImageView == null) {
            m2.j("MicroMsg.SnsSpringLogic", "doSpringLikeAnim: failed", null);
            SnsMethodCalculate.markEndTimeMs("doSpringUnLike", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        } else {
            Drawable drawableI = is4.a.i(weImageView.getContext(), R.drawable.icon_soring_2024_firecracker_outlined);
            drawableI.setAlpha(255);
            weImageView.setImageDrawable(drawableI);
            SnsMethodCalculate.markEndTimeMs("doSpringUnLike", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        }
    }

    public static final s12 r() {
        byte[] bArrJ;
        SnsMethodCalculate.markStartTimeMs("getSharedFinderLive", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        s12 s12Var = null;
        try {
            bArrJ = f294504f.j(f294503e);
        } catch (Exception e16) {
            m2.n("MicroMsg.SnsSpringLogic", e16, "unable to parse saved finder live", new Object[0]);
        }
        if (bArrJ == null) {
            SnsMethodCalculate.markEndTimeMs("getSharedFinderLive", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return null;
        }
        s12 s12Var2 = new s12();
        s12Var2.parseFrom(bArrJ);
        s12Var = s12Var2;
        SnsMethodCalculate.markEndTimeMs("getSharedFinderLive", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        return s12Var;
    }

    public static final Drawable s(int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("getSpringLikeDrawable", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        Drawable drawableE = fv4.a.e(a3.f181960a.getResources(), R.raw.icon_spring_2024_firecracker_outlined, (i17 * 1.0f) / is4.a.i(r2, R.raw.icon_spring_2024_firecracker_outlined).getIntrinsicWidth());
        drawableE.setColorFilter(new PorterDuffColorFilter(i16, PorterDuff.Mode.SRC_ATOP));
        drawableE.setBounds(0, 0, i17, i18);
        SnsMethodCalculate.markEndTimeMs("getSpringLikeDrawable", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        return drawableE;
    }

    public static final int t() {
        SnsMethodCalculate.markStartTimeMs("getSpringThemeMainColorId", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        SnsMethodCalculate.markEndTimeMs("getSpringThemeMainColorId", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        return R.color.af9;
    }

    public static final boolean v() {
        SnsMethodCalculate.markStartTimeMs("isEntryOptionVisible", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        int iR = j1.u().d().r(y2.USERINFO_SNS_SPRING_2024_POST_STATUS_INT_SYNC, -1);
        if (iR == 0) {
            m2.j("MicroMsg.SnsSpringLogic", "local set disable entry", null);
            SnsMethodCalculate.markEndTimeMs("isEntryOptionVisible", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return false;
        }
        g gVar = f294502d;
        if (iR == 1) {
            m2.j("MicroMsg.SnsSpringLogic", "local set show entry if u had enter live room,and feed with live tail", null);
            boolean zH = gVar.h();
            SnsMethodCalculate.markEndTimeMs("isEntryOptionVisible", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return zH;
        }
        if (iR == 2) {
            m2.j("MicroMsg.SnsSpringLogic", "local set show entry,show live tail if u had enter live room", null);
            SnsMethodCalculate.markEndTimeMs("isEntryOptionVisible", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return true;
        }
        if (iR == 3) {
            m2.j("MicroMsg.SnsSpringLogic", "local set show entry,without live tail", null);
            SnsMethodCalculate.markEndTimeMs("isEntryOptionVisible", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return true;
        }
        SnsMethodCalculate.markStartTimeMs("isXConfigSnsSpringPostSheetEntranceEnable", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        boolean z16 = gVar.B() && gVar.A(iw1.c0.clicfg_sns_cny_post_sheet_entrance_enable);
        SnsMethodCalculate.markEndTimeMs("isXConfigSnsSpringPostSheetEntranceEnable", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        if (!z16) {
            m2.j("MicroMsg.SnsSpringLogic", "isEntryOptionVisible: xconfig failed", null);
            SnsMethodCalculate.markEndTimeMs("isEntryOptionVisible", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return false;
        }
        int i16 = f294505g.f397817d;
        boolean zH2 = i16 != 0 ? i16 != 1 ? true : gVar.h() : false;
        m2.j("MicroMsg.SnsSpringLogic", "isEntryOptionVisible: result:" + zH2 + ", postStatus:" + f294505g.f397817d, null);
        SnsMethodCalculate.markEndTimeMs("isEntryOptionVisible", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        return zH2;
    }

    public static final boolean w(TimeLineObject timeLineObject, boolean z16, boolean z17) {
        r50 r50Var;
        d06 d06Var;
        SnsMethodCalculate.markStartTimeMs("isFeedShouldShowSpringLink", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        if (z17) {
            StringBuilder sb6 = new StringBuilder("isFeedShouldShowSpringLink: FoldFeed failed, ");
            sb6.append(timeLineObject != null ? timeLineObject.Id : null);
            sb6.append(", ");
            sb6.append(timeLineObject != null ? Integer.valueOf(timeLineObject.CreateTime) : null);
            m2.j("MicroMsg.SnsSpringLogic", sb6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("isFeedShouldShowSpringLink", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return false;
        }
        g gVar = f294502d;
        if (!gVar.y(timeLineObject)) {
            StringBuilder sb7 = new StringBuilder("isFeedShouldShowSpringLink: not spring, ");
            sb7.append(timeLineObject != null ? timeLineObject.Id : null);
            sb7.append(", ");
            sb7.append(timeLineObject != null ? Integer.valueOf(timeLineObject.CreateTime) : null);
            m2.j("MicroMsg.SnsSpringLogic", sb7.toString(), null);
            SnsMethodCalculate.markEndTimeMs("isFeedShouldShowSpringLink", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return false;
        }
        if (((timeLineObject == null || (r50Var = timeLineObject.ContentObj) == null || (d06Var = r50Var.B) == null) ? null : d06Var.f396947d) == null) {
            StringBuilder sb8 = new StringBuilder("isFeedShouldShowSpringLink: SpringFinderLive null, ");
            sb8.append(timeLineObject != null ? timeLineObject.Id : null);
            sb8.append(", ");
            sb8.append(timeLineObject != null ? Integer.valueOf(timeLineObject.CreateTime) : null);
            m2.j("MicroMsg.SnsSpringLogic", sb8.toString(), null);
            SnsMethodCalculate.markEndTimeMs("isFeedShouldShowSpringLink", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return false;
        }
        int iR = j1.u().d().r(y2.USERINFO_SNS_SPRING_2024_LINK_STATUS_INT_SYNC, -1);
        if (iR == 0) {
            m2.j("MicroMsg.SnsSpringLogic", "isFeedShouldShowSpringLink: debug hide", null);
            SnsMethodCalculate.markEndTimeMs("isFeedShouldShowSpringLink", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return false;
        }
        if (iR == 1) {
            m2.j("MicroMsg.SnsSpringLogic", "isFeedShouldShowSpringLink: debug show", null);
            SnsMethodCalculate.markEndTimeMs("isFeedShouldShowSpringLink", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return true;
        }
        SnsMethodCalculate.markStartTimeMs("isXConfigSnsSpringFeedLiveLinkEnable", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        boolean z18 = gVar.B() && gVar.A(iw1.c0.clicfg_sns_cny_feed_live_link_enable);
        SnsMethodCalculate.markEndTimeMs("isXConfigSnsSpringFeedLiveLinkEnable", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        if (!z18) {
            m2.j("MicroMsg.SnsSpringLogic", "isFeedShouldShowSpringLink: xConfig hide", null);
            SnsMethodCalculate.markEndTimeMs("isFeedShouldShowSpringLink", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return false;
        }
        if (f294505g.f397818e == 0) {
            SnsMethodCalculate.markEndTimeMs("isFeedShouldShowSpringLink", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return false;
        }
        int iN = gVar.n();
        boolean zG = gVar.g(iN, timeLineObject, z16);
        m2.j("MicroMsg.SnsSpringLogic", "isFeedShouldShowSpringLink: enable=" + zG + ", jumpType=" + iN, null);
        SnsMethodCalculate.markEndTimeMs("isFeedShouldShowSpringLink", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        return zG;
    }

    public static final boolean x(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("isFeedSpringVisible", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("isFeedSpringVisible", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return false;
        }
        if (snsInfo.isAd()) {
            SnsMethodCalculate.markEndTimeMs("isFeedSpringVisible", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return false;
        }
        boolean zY = f294502d.y(snsInfo.getTimeLine());
        SnsMethodCalculate.markEndTimeMs("isFeedSpringVisible", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        return zY;
    }

    public final boolean A(iw1.c0 c0Var) {
        SnsMethodCalculate.markStartTimeMs("isXConfigOpen", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(c0Var, "", true);
        o.d(strFa);
        if (wk5.n0.y(strFa, "CloseCny", false)) {
            SnsMethodCalculate.markEndTimeMs("isXConfigOpen", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return false;
        }
        if (TextUtils.isEmpty(strFa)) {
            SnsMethodCalculate.markEndTimeMs("isXConfigOpen", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return true;
        }
        Set setB0 = ph5.n0.b0(wk5.n0.b0(strFa, new String[]{";"}, false, 0, 6, null), m0.b());
        m2.j("MicroMsg.SnsSpringLogic", "xconfig:" + strFa + " crash list:" + m0.b() + " intersect:" + setB0, null);
        boolean zIsEmpty = setB0.isEmpty();
        SnsMethodCalculate.markEndTimeMs("isXConfigOpen", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        return zIsEmpty;
    }

    public final boolean B() {
        SnsMethodCalculate.markStartTimeMs("isXConfigSnsSpringGlobalEnable", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        boolean zA = A(iw1.c0.clicfg_sns_cny_global_enable);
        SnsMethodCalculate.markEndTimeMs("isXConfigSnsSpringGlobalEnable", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        return zA;
    }

    public final boolean C(Context context, String str) {
        SnsMethodCalculate.markStartTimeMs("jumpFinderLiveUIWithUserName", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        m2.j("MicroMsg.SnsSpringLogic", "jumpFinderLiveUIWithUserName finderUserName:" + str, null);
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("jumpFinderLiveUIWithUserName", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return false;
        }
        zb5.e0 e0Var = (zb5.e0) n0.c(zb5.e0.class);
        Intent intentQ = q();
        o.d(str);
        ((f1) e0Var).ga(context, intentQ, str, null, b(), null);
        SnsMethodCalculate.markEndTimeMs("jumpFinderLiveUIWithUserName", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        return true;
    }

    public final void F(WeImageView weImageView, TextView textView, Animation.AnimationListener lastAnimListener, long j16) {
        SnsMethodCalculate.markStartTimeMs("refreshSpringLikedView", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        o.g(lastAnimListener, "lastAnimListener");
        if (textView != null) {
            textView.setImportantForAccessibility(2);
            textView.setText(R.string.o9w);
            textView.announceForAccessibility(is4.a.r(textView.getContext(), R.string.ma1));
            textView.setImportantForAccessibility(1);
        }
        if (weImageView == null) {
            m2.j("MicroMsg.SnsSpringLogic", "doSpringLikeAnim: failed", null);
            SnsMethodCalculate.markEndTimeMs("refreshSpringLikedView", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return;
        }
        weImageView.setImageDrawable(null);
        weImageView.setEnableColorFilter(false);
        weImageView.setImageDrawable(is4.a.i(weImageView.getContext(), R.drawable.icon_spring_2024_firecracker_filled));
        SnsMethodCalculate.markStartTimeMs("doSpringLikeAnim", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.5f, 1.0f, 1.5f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(j16);
        scaleAnimation.setFillAfter(true);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(scaleAnimation);
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(1.5f, 1.0f, 1.5f, 1.0f, 1, 0.5f, 1, 0.5f);
        scaleAnimation2.setDuration(100L);
        scaleAnimation2.setFillAfter(true);
        animationSet.setAnimationListener(new f(weImageView, scaleAnimation2));
        scaleAnimation2.setAnimationListener(lastAnimListener);
        weImageView.clearAnimation();
        weImageView.startAnimation(animationSet);
        SnsMethodCalculate.markEndTimeMs("doSpringLikeAnim", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        SnsMethodCalculate.markEndTimeMs("refreshSpringLikedView", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
    }

    public final void G(String str) {
        SnsMethodCalculate.markStartTimeMs("saveSnsCrashInfo", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        m2.e("MicroMsg.SnsSpringLogic", "dumpContent:" + str, null);
        String strH = x.INSTANCE.h();
        if ((strH != null && wk5.n0.y(strH, "SnsTimelineUI", false)) && o.b(f294507i, "sns_spring_mode")) {
            r4 r4Var = f294504f;
            int iN = r4Var.n("sns_spring_mode", 0) + 1;
            if (iN >= 3) {
                r4Var.y("sns_spring_ui_crash_time_ms", System.currentTimeMillis());
                r4Var.x("sns_spring_mode", 0);
                SnsMethodCalculate.markEndTimeMs("saveSnsCrashInfo", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
                return;
            }
            r4Var.x("sns_spring_mode", iN);
        }
        SnsMethodCalculate.markEndTimeMs("saveSnsCrashInfo", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
    }

    public final String J(e06 e06Var) {
        SnsMethodCalculate.markStartTimeMs("springServerConfigToString", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        if (e06Var == null) {
            SnsMethodCalculate.markEndTimeMs("springServerConfigToString", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return "null";
        }
        zv5 zv5Var = e06Var.f397819f;
        StringBuilder sb6 = new StringBuilder("SpringServerConfig(Year:");
        sb6.append(e06Var.f397820g);
        sb6.append(", PostStatus:");
        sb6.append(e06Var.f397817d);
        sb6.append(", LinkVisible:");
        sb6.append(e06Var.f397818e);
        sb6.append(",DisableLikeBack:");
        sb6.append(e06Var.f397822i);
        sb6.append(" ForceFinderUserName:");
        sb6.append(zv5Var != null ? zv5Var.f416418f : null);
        sb6.append(" ObjId:");
        sb6.append(zv5Var != null ? zv5Var.f416416d : null);
        sb6.append(" FinderNonceID:");
        sb6.append(zv5Var != null ? zv5Var.f416417e : null);
        sb6.append(" ForceLiveId:");
        sb6.append(zv5Var != null ? zv5Var.f416421i : null);
        sb6.append("  JoinLiveMode:");
        sb6.append(e06Var.f397821h);
        sb6.append(')');
        String string = sb6.toString();
        SnsMethodCalculate.markEndTimeMs("springServerConfigToString", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        return string;
    }

    @Override // com.tencent.mm.app.z3
    public void a(Thread crashThread, String str, Throwable thr) {
        SnsMethodCalculate.markStartTimeMs("onJavaCrash", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        o.g(crashThread, "crashThread");
        o.g(thr, "thr");
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        thr.printStackTrace(printWriter);
        printWriter.close();
        G(str + '\n' + stringWriter);
        SnsMethodCalculate.markEndTimeMs("onJavaCrash", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
    }

    public final zg0 b() {
        SnsMethodCalculate.markStartTimeMs("buildFinderEnterLiveParam", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        String strLc = ((w6) ((f5) n0.c(f5.class))).lc(4, 2, 65);
        zg0 zg0Var = new zg0();
        zg0Var.set(0, strLc);
        zg0Var.set(1, "");
        zg0Var.set(3, -1);
        zg0Var.set(4, -1);
        zg0Var.set(5, 1);
        SnsMethodCalculate.markEndTimeMs("buildFinderEnterLiveParam", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        return zg0Var;
    }

    @Override // com.tencent.mm.app.z3
    public void e(int i16, String str) {
        SnsMethodCalculate.markStartTimeMs("onNativeCrash", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        G(str);
        SnsMethodCalculate.markEndTimeMs("onNativeCrash", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
    }

    public final boolean g(int i16, TimeLineObject timeLineObject, boolean z16) {
        r50 r50Var;
        d06 d06Var;
        r50 r50Var2;
        d06 d06Var2;
        SnsMethodCalculate.markStartTimeMs("checkFinderLiveJumpEnable", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        s12 s12Var = null;
        boolean z17 = false;
        if (i16 == 0) {
            if (timeLineObject != null && (r50Var = timeLineObject.ContentObj) != null && (d06Var = r50Var.B) != null) {
                s12Var = d06Var.f396947d;
            }
            if (s12Var == null) {
                SnsMethodCalculate.markEndTimeMs("checkFinderLiveJumpEnable", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
                return false;
            }
            if (!TextUtils.isEmpty(s12Var.getString(1)) && !TextUtils.isEmpty(s12Var.getString(2)) && !TextUtils.isEmpty(s12Var.getString(0)) && !TextUtils.isEmpty(s12Var.getString(12))) {
                z17 = true;
            }
            SnsMethodCalculate.markEndTimeMs("checkFinderLiveJumpEnable", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return z17;
        }
        if (i16 == 1) {
            if (timeLineObject != null && (r50Var2 = timeLineObject.ContentObj) != null && (d06Var2 = r50Var2.B) != null) {
                s12Var = d06Var2.f396947d;
            }
            if (s12Var == null) {
                SnsMethodCalculate.markEndTimeMs("checkFinderLiveJumpEnable", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
                return false;
            }
            boolean z18 = !TextUtils.isEmpty(s12Var.getString(1));
            SnsMethodCalculate.markEndTimeMs("checkFinderLiveJumpEnable", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return z18;
        }
        if (i16 == 2) {
            zv5 zv5Var = f294505g.f397819f;
            if (zv5Var != null && !TextUtils.isEmpty(zv5Var.f416418f) && !TextUtils.isEmpty(zv5Var.f416416d) && !TextUtils.isEmpty(zv5Var.f416417e) && !TextUtils.isEmpty(zv5Var.f416421i)) {
                z17 = true;
            }
            SnsMethodCalculate.markEndTimeMs("checkFinderLiveJumpEnable", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return z17;
        }
        if (i16 != 3) {
            SnsMethodCalculate.markEndTimeMs("checkFinderLiveJumpEnable", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return false;
        }
        zv5 zv5Var2 = f294505g.f397819f;
        if (zv5Var2 == null) {
            SnsMethodCalculate.markEndTimeMs("checkFinderLiveJumpEnable", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return false;
        }
        boolean z19 = !TextUtils.isEmpty(zv5Var2.f416418f);
        SnsMethodCalculate.markEndTimeMs("checkFinderLiveJumpEnable", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        return z19;
    }

    public final boolean h() {
        SnsMethodCalculate.markStartTimeMs("checkHadEnterSpringLive", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        boolean z16 = r() != null;
        m2.j("MicroMsg.SnsSpringLogic", "checkHadEnterSpringLive:" + z16, null);
        SnsMethodCalculate.markEndTimeMs("checkHadEnterSpringLive", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        return z16;
    }

    public final boolean j() {
        SnsMethodCalculate.markStartTimeMs("configEnableNowShowRedDotForTimeLinePost", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        Object objC = c1.f378898a.c(new RCSnsSpring2024RedDotVisibility());
        if (o.b(objC, 2)) {
            SnsMethodCalculate.markEndTimeMs("configEnableNowShowRedDotForTimeLinePost", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return true;
        }
        if (o.b(objC, 3)) {
            SnsMethodCalculate.markEndTimeMs("configEnableNowShowRedDotForTimeLinePost", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return false;
        }
        int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("SnsSpringFestivalPostRedDot", 0);
        m2.j("MicroMsg.SnsSpringLogic", "SnsSpringFestivalPostRedDot: " + iB, null);
        boolean z16 = iB == 2025;
        SnsMethodCalculate.markEndTimeMs("configEnableNowShowRedDotForTimeLinePost", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        return z16;
    }

    public final String m(Context context) {
        SnsMethodCalculate.markStartTimeMs("getActionSheetTitle", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        o.g(context, "context");
        String string = context.getString(R.string.m6r);
        o.f(string, "getString(...)");
        try {
            if (!TextUtils.isEmpty(f294505g.f397823m)) {
                lf0.g gVar = new lf0.g(f294505g.f397823m);
                String strD = k2.d();
                if (strD != null) {
                    int iHashCode = strD.hashCode();
                    if (iHashCode != 115861276) {
                        if (iHashCode != 115861428) {
                            if (iHashCode == 115861812 && strD.equals("zh_TW")) {
                                String strO = o(gVar, "zh_TW", string);
                                SnsMethodCalculate.markEndTimeMs("getActionSheetTitle", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
                                return strO;
                            }
                        } else if (strD.equals("zh_HK")) {
                            String strO2 = o(gVar, "zh_HK", string);
                            SnsMethodCalculate.markEndTimeMs("getActionSheetTitle", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
                            return strO2;
                        }
                    } else if (strD.equals("zh_CN")) {
                        String strO3 = o(gVar, "zh_CN", string);
                        SnsMethodCalculate.markEndTimeMs("getActionSheetTitle", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
                        return strO3;
                    }
                }
                String strO4 = o(gVar, "en", string);
                SnsMethodCalculate.markEndTimeMs("getActionSheetTitle", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
                return strO4;
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.SnsSpringLogic", e16, "getActionSheetTitle error:" + f294505g.f397823m, new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("getActionSheetTitle", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        return string;
    }

    public final int n() {
        SnsMethodCalculate.markStartTimeMs("getFinderLiveJumpMode", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        int i16 = 0;
        int iR = j1.u().d().r(y2.USERINFO_SNS_SPRING_2024_LINK_JUMP_INT_SYNC, 0);
        int i17 = f294505g.f397821h;
        if (iR == 1) {
            i16 = 2;
        } else if (iR == 2) {
            i16 = 3;
        } else if (iR != 3) {
            i16 = iR != 4 ? i17 : 1;
        }
        SnsMethodCalculate.markEndTimeMs("getFinderLiveJumpMode", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        return i16;
    }

    public final String o(lf0.g gVar, String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("getJsonValue", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        if (gVar.has(str)) {
            String string = gVar.getString(str);
            if (!TextUtils.isEmpty(string)) {
                o.d(string);
                SnsMethodCalculate.markEndTimeMs("getJsonValue", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
                return string;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getJsonValue", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        return str2;
    }

    public final String p(Context context) {
        SnsMethodCalculate.markStartTimeMs("getLiveLinkTitle", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        o.g(context, "context");
        String string = context.getString(R.string.m6t);
        o.f(string, "getString(...)");
        try {
            if (!TextUtils.isEmpty(f294505g.f397824n)) {
                lf0.g gVar = new lf0.g(f294505g.f397824n);
                String strD = k2.d();
                if (strD != null) {
                    int iHashCode = strD.hashCode();
                    if (iHashCode != 115861276) {
                        if (iHashCode != 115861428) {
                            if (iHashCode == 115861812 && strD.equals("zh_TW")) {
                                String strO = o(gVar, "zh_TW", string);
                                SnsMethodCalculate.markEndTimeMs("getLiveLinkTitle", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
                                return strO;
                            }
                        } else if (strD.equals("zh_HK")) {
                            String strO2 = o(gVar, "zh_HK", string);
                            SnsMethodCalculate.markEndTimeMs("getLiveLinkTitle", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
                            return strO2;
                        }
                    } else if (strD.equals("zh_CN")) {
                        String strO3 = o(gVar, "zh_CN", string);
                        SnsMethodCalculate.markEndTimeMs("getLiveLinkTitle", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
                        return strO3;
                    }
                }
                String strO4 = o(gVar, "en", string);
                SnsMethodCalculate.markEndTimeMs("getLiveLinkTitle", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
                return strO4;
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.SnsSpringLogic", e16, "getLiveLinkTitle error:" + f294505g.f397824n, new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("getLiveLinkTitle", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        return string;
    }

    public final Intent q() {
        SnsMethodCalculate.markStartTimeMs("getReportIntent", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        Intent intent = new Intent();
        lf0.g gVar = new lf0.g();
        gVar.h("is_temporary", "1");
        Bundle bundle = new Bundle();
        bundle.putString("is_temporary", "1");
        intent.putExtra("KEY_PARAMS_ENTRANCE_REPORT_INFO", bundle);
        intent.putExtra("key_chnl_extra", gVar.toString());
        SnsMethodCalculate.markEndTimeMs("getReportIntent", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        return intent;
    }

    public final boolean u() {
        SnsMethodCalculate.markStartTimeMs("hadShowSpringRedDotForTimeLinePost", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        boolean zI = f294504f.i("SnsSpring2025_ShowPostRedDot", false);
        m2.j("MicroMsg.SnsSpringLogic", "hadShowRedDotOnPost: " + zI, null);
        SnsMethodCalculate.markEndTimeMs("hadShowSpringRedDotForTimeLinePost", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        return zI;
    }

    public final boolean y(TimeLineObject timeLineObject) {
        d06 d06Var;
        SnsMethodCalculate.markStartTimeMs("isFeedSpringVisible", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        if (timeLineObject == null) {
            SnsMethodCalculate.markEndTimeMs("isFeedSpringVisible", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return false;
        }
        if (!I()) {
            SnsMethodCalculate.markEndTimeMs("isFeedSpringVisible", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return false;
        }
        SnsMethodCalculate.markStartTimeMs("isXConfigSnsSpringFeedStyleEnable", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        boolean z16 = B() && A(iw1.c0.clicfg_sns_cny_feed_style_enable);
        SnsMethodCalculate.markEndTimeMs("isXConfigSnsSpringFeedStyleEnable", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        if (!z16) {
            SnsMethodCalculate.markEndTimeMs("isFeedSpringVisible", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return false;
        }
        r50 r50Var = timeLineObject.ContentObj;
        if (r50Var == null || (d06Var = r50Var.B) == null) {
            SnsMethodCalculate.markEndTimeMs("isFeedSpringVisible", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return false;
        }
        boolean zI = i(Integer.valueOf(d06Var.f396949f));
        SnsMethodCalculate.markEndTimeMs("isFeedSpringVisible", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        return zI;
    }

    public final boolean z() {
        SnsMethodCalculate.markStartTimeMs("isMsgBlessOpen", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        int iR = j1.u().d().r(y2.USERINFO_SNS_SPRING_2024_STYLE_BLESS_INT_SYNC, -1);
        boolean z16 = false;
        if (iR == 1) {
            SnsMethodCalculate.markEndTimeMs("isMsgBlessOpen", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return false;
        }
        if (iR == 2) {
            SnsMethodCalculate.markEndTimeMs("isMsgBlessOpen", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return true;
        }
        SnsMethodCalculate.markStartTimeMs("isXConfigSnsSpringBlessEnable", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        boolean z17 = B() && A(iw1.c0.clicfg_sns_cny_bless_enable);
        SnsMethodCalculate.markEndTimeMs("isXConfigSnsSpringBlessEnable", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        if (!z17) {
            m2.e("MicroMsg.SnsSpringLogic", "x config not support", null);
            SnsMethodCalculate.markEndTimeMs("isMsgBlessOpen", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
            return false;
        }
        if (f294505g.f397822i != 1 && I()) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("isMsgBlessOpen", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        return z16;
    }
}
