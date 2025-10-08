package dz0;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.live.api.LiveConfig;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHalfScreenDialogFragment;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.rc;
import com.tencent.mm.ui.tc;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.a04;
import wq4.bj1;
import wq4.gu2;
import wq4.jp1;
import wq4.jx3;
import wq4.kw5;
import wq4.rv1;
import wq4.xz3;
import x52.nl;

/* loaded from: classes9.dex */
public interface na extends bv4.m {
    static /* synthetic */ void Dc(na naVar, Context context, Intent intent, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: enterFinderLiveNoticeQrCodeUI");
        }
        if ((i17 & 4) != 0) {
            i16 = 0;
        }
        ((com.tencent.mm.plugin.finder.assist.j0) naVar).Jc(context, intent, i16);
    }

    static void E2(na naVar, AppCompatActivity context, FinderItem feedObject, Bundle bundle, int i16, di5.l lVar, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: shareToConversation");
        }
        Bundle bundle2 = (i17 & 4) != 0 ? null : bundle;
        if ((i17 & 8) != 0) {
            i16 = 1;
        }
        int i18 = i16;
        di5.l lVar2 = (i17 & 16) != 0 ? null : lVar;
        ((com.tencent.mm.plugin.finder.assist.j0) naVar).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feedObject, "feedObject");
        com.tencent.mm.plugin.finder.assist.r7.f97042a.C(context, feedObject, bundle2, i18, lVar2);
    }

    static /* synthetic */ void F8(na naVar, Context context, String str, int i16, Intent intent, Integer num, Integer num2, Integer num3, Long l16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: enterChattingUIFromProfile");
        }
        ((com.tencent.mm.plugin.finder.assist.j0) naVar).Fa(context, str, i16, intent, (i17 & 16) != 0 ? null : num, (i17 & 32) != 0 ? null : num2, (i17 & 64) != 0 ? null : num3, (i17 & 128) != 0 ? null : l16);
    }

    static int Jf(na naVar, Context context, qb2.k4 config, String str, String str2, Intent intent, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: enterFinderLiveVisitorUI");
        }
        String contextId = (i16 & 4) != 0 ? "" : str;
        String clickTabContextId = (i16 & 8) != 0 ? "" : str2;
        Intent intent2 = (i16 & 16) != 0 ? null : intent;
        boolean z17 = (i16 & 32) != 0 ? false : z16;
        ((com.tencent.mm.plugin.finder.assist.j0) naVar).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(config, "config");
        kotlin.jvm.internal.o.g(contextId, "contextId");
        kotlin.jvm.internal.o.g(clickTabContextId, "clickTabContextId");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", "[enterFinderLiveVisitorUI] " + config + ",contextId:" + contextId + ",clickTabContextId:" + clickTabContextId, null);
        boolean z18 = ((Number) ((o32.g) ((oh5.n) nl.D3).getValue()).p()).intValue() == 1;
        fk2.e5 e5Var = new fk2.e5();
        e5Var.f230299a = System.currentTimeMillis();
        e5Var.f230304f = z18;
        fk2.f5.f230326b = e5Var;
        fk2.k1.f230397d = null;
        fk2.k1.f230395b = 0L;
        fk2.k1.f230396c = 0L;
        fk2.k1.f230398e = false;
        fk2.k1.f230400g = true;
        fk2.j1 j1Var = new fk2.j1();
        j1Var.f230373a = SystemClock.elapsedRealtime();
        fk2.k1.f230397d = j1Var;
        fk2.k1.f230395b = 1L;
        fk2.k1.f230396c = 1L;
        j1Var.f230374b = 0L;
        j1Var.f230375c = 0L;
        j1Var.f230376d = 0L;
        j1Var.f230377e = 0L;
        j1Var.f230378f = 0L;
        s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
        LiveConfig liveConfigD = config.d();
        ((com.tencent.mm.feature.finder.live.v4) x0Var).Te(liveConfigD != null ? liveConfigD.f64540e : 0L);
        if ((config.f334547m & 4) > 0) {
            return 0;
        }
        return ((f12.a1) ((qa) bv4.n0.c(qa.class))).Ma(context, config, contextId, clickTabContextId, intent2, z17, new com.tencent.mm.plugin.finder.assist.y(config, z18));
    }

    static void O1(na naVar, Intent intent, Context context, long j16, long j17, String anchorUserName, String nonceId, String desc, String contextId, int i16, String str, String str2, String str3, Integer num, int i17, byte[] bArr, FinderObject finderObject, boolean z16, String str4, long j18, FinderObject finderObject2, int i18, Object obj) {
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        String stringExtra4;
        LinkedList list;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: enterFinderLiveVisitorUI");
        }
        String str5 = (i18 & 512) != 0 ? null : str;
        String str6 = (i18 & 1024) != 0 ? "" : str2;
        String str7 = (i18 & 2048) != 0 ? "" : str3;
        Integer num2 = (i18 & 4096) != 0 ? 1 : num;
        int i19 = (i18 & 8192) != 0 ? 0 : i17;
        byte[] bArr2 = (i18 & 16384) != 0 ? null : bArr;
        FinderObject finderObject3 = (i18 & 32768) != 0 ? null : finderObject;
        boolean z17 = (i18 & 65536) != 0 ? false : z16;
        String str8 = (i18 & 131072) != 0 ? null : str4;
        FinderObject finderObject4 = (i18 & 524288) != 0 ? null : finderObject2;
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) naVar;
        j0Var.getClass();
        int i26 = i19;
        FinderObject finderObject5 = finderObject4;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(anchorUserName, "anchorUserName");
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(contextId, "contextId");
        ph0.g gVar = new ph0.g();
        com.tencent.mm.plugin.finder.assist.x0 x0Var = com.tencent.mm.plugin.finder.assist.x0.f97168a;
        gVar.f327125a = 1;
        gVar.f327127c = j17;
        gVar.f327140p = nonceId;
        gVar.f327133i = str7;
        gVar.f327134j = num2 != null ? num2.intValue() : 1;
        gVar.f327135k = j16;
        gVar.f327130f = anchorUserName;
        gVar.f327136l = desc;
        gVar.f327146v = str5;
        gVar.f327147w = str6;
        if (intent == null || (stringExtra = intent.getStringExtra("key_enter_live_export_id")) == null) {
            stringExtra = "";
        }
        gVar.f327149y = stringExtra;
        gVar.B = bArr2;
        gVar.f327137m = intent != null ? intent.getIntExtra("key_enter_live_param_bind_type", 0) : 0;
        if (intent == null || (stringExtra2 = intent.getStringExtra("key_enter_live_param_by_biz_username")) == null) {
            stringExtra2 = "";
        }
        gVar.f327138n = stringExtra2;
        if (intent == null || (stringExtra3 = intent.getStringExtra("key_enter_live_param_by_biz_nickname")) == null) {
            stringExtra3 = "";
        }
        gVar.f327139o = stringExtra3;
        if (intent == null || (stringExtra4 = intent.getStringExtra("key_enter_live_cover_url")) == null) {
            stringExtra4 = "";
        }
        gVar.f327129e = stringExtra4;
        gVar.D = intent != null ? intent.getIntExtra("KEY_ENTER_LIVE_PARAM_VR_LIVE_TYPE", 0) : 0;
        bj1 bj1Var = new bj1();
        byte[] byteArrayExtra = intent != null ? intent.getByteArrayExtra("KEY_ENTER_LIVE_PARAM_LIVE_EVENT_INFO") : null;
        if (byteArrayExtra == null) {
            bj1Var = null;
        } else {
            try {
                bj1Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        x0Var.a(gVar, "enterFinderLiveVisitorUI", bj1Var);
        LiveConfig liveConfigA = gVar.a();
        if (finderObject5 != null) {
            jx3 jx3Var = new jx3();
            jx3Var.set(0, finderObject5);
            liveConfigA.V = jx3Var;
        }
        qb2.k4 k4Var = new qb2.k4();
        k4Var.f334544j.add(liveConfigA);
        k4Var.f334547m = i16;
        k4Var.f334543i = i26;
        k4Var.f334550p = finderObject3;
        k4Var.c(intent);
        k4Var.b(intent);
        k4Var.a(intent, j17);
        k4Var.f334559y = j16;
        if (k4Var.f334560z == null) {
            k4Var.f334560z = new a04();
        }
        a04 a04Var = k4Var.f334560z;
        if (a04Var != null) {
            a04Var.set(15, str8);
        }
        a04 a04Var2 = k4Var.f334560z;
        if (a04Var2 != null && (list = a04Var2.getList(20)) != null) {
            xz3 xz3Var = new xz3();
            xz3Var.set(0, "UserClick");
            xz3Var.set(1, Long.valueOf(j18));
            list.add(xz3Var);
        }
        Jf(j0Var, context, k4Var, contextId, null, intent, z17, 8, null);
    }

    static /* synthetic */ void a9(na naVar, Context context, Intent intent, kw5 kw5Var, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: enterPoiFeedMapUI");
        }
        if ((i17 & 8) != 0) {
            i16 = 11;
        }
        ((com.tencent.mm.plugin.finder.assist.j0) naVar).sg(context, intent, kw5Var, i16);
    }

    static void c4(na naVar, AppCompatActivity context, BaseFinderFeed feed, Bundle bundle, int i16, int i17, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: shareToSnsTimeLine");
        }
        if ((i18 & 4) != 0) {
            bundle = null;
        }
        Bundle bundle2 = bundle;
        if ((i18 & 8) != 0) {
            i16 = 2;
        }
        int i19 = i16;
        if ((i18 & 16) != 0) {
            i17 = 0;
        }
        ((com.tencent.mm.plugin.finder.assist.j0) naVar).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        com.tencent.mm.plugin.finder.assist.r7.f97042a.F(context, feed, bundle2, i19, i17);
    }

    static void g4(na naVar, Activity activity, Intent intent, FinderContact contact, int i16, boolean z16, gu2 gu2Var, Boolean bool, rv1 rv1Var, boolean z17, rc rcVar, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: enterFinderLiveNoticeUI");
        }
        boolean z18 = (i17 & 16) != 0 ? true : z16;
        oh5.f0 f0Var = null;
        gu2 gu2Var2 = (i17 & 32) != 0 ? null : gu2Var;
        Boolean bool2 = (i17 & 64) != 0 ? Boolean.FALSE : bool;
        rv1 rv1Var2 = (i17 & 128) != 0 ? null : rv1Var;
        boolean z19 = (i17 & 256) != 0 ? false : z17;
        rc rcVar2 = (i17 & 512) != 0 ? null : rcVar;
        ((com.tencent.mm.plugin.finder.assist.j0) naVar).getClass();
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(contact, "contact");
        StringBuilder sb6 = new StringBuilder("#enterFinderLiveNoticeUI coupon.appUrl=");
        sb6.append(gu2Var2 != null ? gu2Var2.getString(1) : null);
        sb6.append(", isHalfScreen=");
        sb6.append(bool2);
        sb6.append(", requestCode=");
        sb6.append(i16);
        sb6.append(", iResult=");
        sb6.append(rcVar2);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", sb6.toString(), null);
        Intent intent2 = intent == null ? new Intent() : intent;
        intent2.putExtra("KEY_FINDER_LIVE_NOTICE_CONTACT", contact.toByteArray());
        if (gu2Var2 != null) {
            intent2.putExtra("KEY_FINDER_LIVE_COUPON", gu2Var2.toByteArray());
        }
        if (rv1Var2 != null) {
            intent2.putExtra("KEY_COME_HERE_TO_EDIT_NOTICE_OBJECT", rv1Var2.toByteArray());
        }
        intent2.putExtra("KEY_FINDER_LIVE_NOTICE_IS_CAN_CREATE", z18);
        intent2.putExtra("KEY_FINDER_LIVE_NOTICE_CREATE_ONLY_PUBLIC_MODE", z19);
        int i18 = activity.getResources().getConfiguration().orientation;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (i18 == 2) {
            zp2.v0 v0Var = zp2.v0.f446720a;
            intent2.setClass(activity, (Class) ((oh5.n) zp2.v0.G).getValue());
            MMFragmentActivity mMFragmentActivity = activity instanceof MMFragmentActivity ? (MMFragmentActivity) activity : null;
            if (rcVar2 != null && mMFragmentActivity != null) {
                ((tc) mMFragmentActivity.startActivityForResult(intent2)).f196675a = rcVar2;
                f0Var = f0Var2;
            }
            if (f0Var == null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i16));
                arrayList.add(intent2);
                Collections.reverse(arrayList);
                ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderLiveNoticeUI", "(Landroid/app/Activity;Landroid/content/Intent;Lcom/tencent/mm/protocal/protobuf/FinderContact;IZLcom/tencent/mm/protocal/protobuf/FinderWxAppInfo;Ljava/lang/Boolean;Lcom/tencent/mm/protocal/protobuf/FinderLiveNoticeInfo;ZLcom/tencent/mm/ui/MMFragmentActivity$IResult;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
            }
            activity.overridePendingTransition(R.anim.e0, R.anim.p);
            return;
        }
        if (kotlin.jvm.internal.o.b(bool2, Boolean.TRUE)) {
            j15.c cVar = new j15.c();
            cVar.f276078a.f276079a = activity;
            cVar.d(intent2);
            cVar.b(FinderHalfScreenDialogFragment.class);
            cVar.a("com.tencent.mm.plugin.finder.feed.ui.FinderLiveNoticeUI");
            if (rcVar2 != null) {
                cVar.h(rcVar2);
                return;
            } else {
                cVar.g(i16);
                return;
            }
        }
        zp2.v0 v0Var2 = zp2.v0.f446720a;
        intent2.setClass(activity, (Class) ((oh5.n) zp2.v0.G).getValue());
        MMFragmentActivity mMFragmentActivity2 = activity instanceof MMFragmentActivity ? (MMFragmentActivity) activity : null;
        if (rcVar2 != null && mMFragmentActivity2 != null) {
            ((tc) mMFragmentActivity2.startActivityForResult(intent2)).f196675a = rcVar2;
            f0Var = f0Var2;
        }
        if (f0Var == null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(i16));
            arrayList2.add(intent2);
            Collections.reverse(arrayList2);
            ie0.a.k(activity, arrayList2.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderLiveNoticeUI", "(Landroid/app/Activity;Landroid/content/Intent;Lcom/tencent/mm/protocal/protobuf/FinderContact;IZLcom/tencent/mm/protocal/protobuf/FinderWxAppInfo;Ljava/lang/Boolean;Lcom/tencent/mm/protocal/protobuf/FinderLiveNoticeInfo;ZLcom/tencent/mm/ui/MMFragmentActivity$IResult;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        }
        activity.overridePendingTransition(R.anim.e0, R.anim.p);
    }

    static void n4(na naVar, Context context, long j16, String nonceId, jp1 jp1Var, xd2.t tVar, rv1 rv1Var, String str, String str2, String str3, LinkedList linkedList, Intent intent, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: enterFinderLiveAnchorUI");
        }
        jp1 liveInfo = (i16 & 8) != 0 ? new jp1() : jp1Var;
        rv1 rv1Var2 = (i16 & 32) != 0 ? null : rv1Var;
        String str4 = (i16 & 64) != 0 ? null : str;
        String contextId = (i16 & 128) != 0 ? "" : str2;
        String str5 = (i16 & 256) != 0 ? null : str3;
        LinkedList linkedList2 = (i16 & 512) != 0 ? null : linkedList;
        Intent intent2 = (i16 & 1024) != 0 ? null : intent;
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) naVar;
        j0Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        kotlin.jvm.internal.o.g(liveInfo, "liveInfo");
        kotlin.jvm.internal.o.g(contextId, "contextId");
        ph0.g gVar = new ph0.g();
        gVar.f327125a = 0;
        gVar.f327127c = liveInfo.getLong(0);
        gVar.f327135k = j16;
        gVar.f327140p = nonceId;
        gVar.f327130f = np2.c.e(context);
        gVar.f327141q = "";
        gVar.f327144t = 0L;
        gVar.f327145u = 0L;
        gVar.f327142r = "";
        gVar.f327143s = "";
        gVar.f327136l = str4;
        gVar.f327146v = str5;
        LiveConfig liveConfigA = gVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", "enterFinderLiveAnchorUI " + liveConfigA.b(), null);
        qb2.k4 k4Var = new qb2.k4();
        k4Var.f334544j.add(liveConfigA);
        k4Var.f334535a = rv1Var2;
        k4Var.f334545k = liveInfo.getInteger(21);
        k4Var.f334537c = linkedList2;
        ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Te(liveInfo.getLong(0));
        if (intent2 == null) {
            intent2 = new Intent();
        }
        intent2.putExtra("KEY_PARAMS_SOURCE_TYPE", liveInfo.getInteger(12));
        j0Var.mc(context, k4Var, contextId, intent2);
    }

    static /* synthetic */ void s1(na naVar, Context context, Intent intent, int i16, boolean z16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: enterFinderTimelineUI");
        }
        if ((i17 & 4) != 0) {
            i16 = 2;
        }
        if ((i17 & 8) != 0) {
            z16 = true;
        }
        ((com.tencent.mm.plugin.finder.assist.j0) naVar).Qe(context, intent, i16, z16);
    }
}
