package com.tencent.mm.plugin.finder.convert;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedLiveFeedExposeEvent;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.view.FinderBaseMediaBanner;
import com.tencent.mm.plugin.finder.view.FinderFeedLiveNoticeView;
import com.tencent.mm.plugin.finder.view.FinderFeedLiveRecommendView;
import com.tencent.mm.plugin.finder.view.FinderLiveBubbleLayoutCompatSlideEnter;
import com.tencent.mm.plugin.finder.view.FinderLiveRoomBanner;
import com.tencent.mm.plugin.finder.view.FinderMediaLayout;
import com.tencent.mm.plugin.finder.view.SimpleTouchableLayout;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderHomeUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.MaxHeightWxRecyclerView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import wq4.a04;
import wq4.al2;
import wq4.bj1;
import wq4.hj0;
import wq4.ix3;
import wq4.ji1;
import wq4.jp1;
import wq4.le2;
import wq4.mx3;
import wq4.q04;
import wq4.qw1;
import wq4.rw1;
import wq4.se2;
import wq4.y61;
import wq4.zc2;
import wq4.zd2;
import wq4.zg0;

/* loaded from: classes2.dex */
public class xe extends od {

    /* renamed from: x0 */
    public static String f99248x0 = "1";
    public final xm2.j7 T;
    public final int U;
    public final String V;
    public kotlinx.coroutines.q2 W;
    public long X;
    public final FinderFeedFullLiveConvert$liveFeedExposeListener$1 Y;
    public final FinderFeedFullLiveConvert$liveFeedStateChangeListener$1 Z;

    /* renamed from: p0 */
    public volatile boolean f99249p0;

    public /* synthetic */ xe(xm2.j7 j7Var, com.tencent.mm.plugin.finder.feed.j8 j8Var, boolean z16, int i16, int i17, int i18, kotlin.jvm.internal.i iVar) {
        this(j7Var, j8Var, (i18 & 4) != 0 ? false : z16, (i18 & 8) != 0 ? 0 : i16, (i18 & 16) != 0 ? 0 : i17);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object G1(com.tencent.mm.plugin.finder.convert.xe r10, long r11, kotlin.coroutines.Continuation r13) {
        /*
            r10.getClass()
            boolean r0 = r13 instanceof com.tencent.mm.plugin.finder.convert.je
            if (r0 == 0) goto L16
            r0 = r13
            com.tencent.mm.plugin.finder.convert.je r0 = (com.tencent.mm.plugin.finder.convert.je) r0
            int r1 = r0.f98091f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f98091f = r1
            goto L1b
        L16:
            com.tencent.mm.plugin.finder.convert.je r0 = new com.tencent.mm.plugin.finder.convert.je
            r0.<init>(r10, r13)
        L1b:
            java.lang.Object r13 = r0.f98089d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f98091f
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 != r4) goto L2d
            kotlin.ResultKt.throwOnFailure(r13)
            goto Ld1
        L2d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L35:
            kotlin.ResultKt.throwOnFailure(r13)
            r5 = 0
            int r13 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r13 == 0) goto Ld6
            c75.s0 r13 = r10.K1(r11)
            if (r13 == 0) goto Ld6
            android.view.View r2 = r13.itemView
            boolean r2 = r2.isShown()
            java.lang.String r5 = r10.V
            r6 = 0
            if (r2 != 0) goto L6b
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "deleteLiveFeed not same pos: "
            r10.<init>(r11)
            int r11 = r13.getAdapterPosition()
            r10.append(r11)
            java.lang.String r11 = " isShown = false"
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r5, r10, r6)
            goto Ld6
        L6b:
            int r2 = r13.getAdapterPosition()
            androidx.recyclerview.widget.RecyclerView r7 = r10.C
            if (r7 == 0) goto L7e
            androidx.recyclerview.widget.c2 r7 = r7.getAdapter()
            if (r7 == 0) goto L7e
            int r7 = r7.getItemCount()
            goto L7f
        L7e:
            r7 = 0
        L7f:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "deleteLiveFeed itemCount: "
            r8.<init>(r9)
            r8.append(r7)
            java.lang.String r9 = " adapterPosition: "
            r8.append(r9)
            r8.append(r2)
            java.lang.String r8 = r8.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r5, r8, r6)
            int r5 = r2 + 1
            if (r5 >= r7) goto Ld6
            if (r2 < 0) goto Ld6
            java.lang.Object r13 = r13.f20435i
            boolean r2 = r13 instanceof sf2.f1
            if (r2 == 0) goto La7
            sf2.f1 r13 = (sf2.f1) r13
            goto La8
        La7:
            r13 = r6
        La8:
            if (r13 != 0) goto Lab
            goto Lad
        Lab:
            r13.f355339g = r4
        Lad:
            androidx.recyclerview.widget.RecyclerView r13 = r10.C
            if (r13 == 0) goto Ld6
            w32.h r2 = new w32.h
            r2.<init>(r13)
            r13.setItemAnimator(r2)
            com.tencent.mm.plugin.finder.convert.ke r2 = new com.tencent.mm.plugin.finder.convert.ke
            r2.<init>(r10, r11)
            r13.post(r2)
            kotlinx.coroutines.o0 r13 = kotlinx.coroutines.p1.f293216c
            com.tencent.mm.plugin.finder.convert.le r2 = new com.tencent.mm.plugin.finder.convert.le
            r2.<init>(r10, r11, r6)
            r0.f98091f = r4
            java.lang.Object r13 = kotlinx.coroutines.l.g(r13, r2, r0)
            if (r13 != r1) goto Ld1
            goto Ld7
        Ld1:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            r13.booleanValue()
        Ld6:
            r1 = r3
        Ld7:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.xe.G1(com.tencent.mm.plugin.finder.convert.xe, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ void I1(xe xeVar, long j16, boolean z16, Integer num, String str, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkDeleteLiveFeed");
        }
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        boolean z17 = z16;
        if ((i16 & 8) != 0) {
            str = null;
        }
        xeVar.H1(j16, z17, num, str);
    }

    public final void H1(long j16, boolean z16, Integer num, String str) {
        oh5.f0 f0Var;
        String str2 = this.V;
        com.tencent.mm.sdk.platformtools.m2.j(str2, "checkDeleteLiveFeed feedId: " + j16 + " isNeedCheck: " + z16, null);
        c75.s0 s0VarK1 = K1(j16);
        if (s0VarK1 != null) {
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) s0VarK1.f20435i;
            if ((baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L) != j16) {
                StringBuilder sb6 = new StringBuilder("checkDeleteLiveFeed isShown = false, feedId: ");
                sb6.append(j16);
                sb6.append(" deleteJob: ");
                kotlinx.coroutines.q2 q2Var = this.W;
                sb6.append(q2Var != null ? Boolean.valueOf(q2Var.a()) : null);
                com.tencent.mm.sdk.platformtools.m2.e(str2, sb6.toString(), null);
                return;
            }
            if (!z16 || (num != null && num.intValue() == 2)) {
                kotlinx.coroutines.q2 q2Var2 = this.W;
                if (q2Var2 != null) {
                    kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
                }
                this.W = kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, null, null, new ge(baseFinderFeed, this, j16, s0VarK1, num, str, null), 3, null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j(str2, "checkDeleteLiveFeed status not end, feedId: " + j16, null);
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "checkDeleteLiveFeed cur holder = null feedId, " + j16, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void I(c75.s0 holder, BaseFinderFeed baseFinderFeed, int i16, int i17) {
        sf2.f1 item = (sf2.f1) baseFinderFeed;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        if (R1()) {
            return;
        }
        View viewN = holder.n(R.id.iar);
        if (M1(item)) {
            if (viewN != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullLiveConvert", "convertMedia", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedLive;II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullLiveConvert", "convertMedia", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedLive;II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else if (viewN != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullLiveConvert", "convertMedia", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedLive;II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullLiveConvert", "convertMedia", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedLive;II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        FinderMediaLayout finderMediaLayout = (FinderMediaLayout) holder.n(R.id.fs6);
        com.tencent.mm.plugin.finder.view.t tVar = new com.tencent.mm.plugin.finder.view.t();
        tVar.f125036d = (FinderFullSeekBarLayout) holder.n(R.id.ghd);
        tVar.f125034b = true;
        tVar.f125037e = this.T;
        tVar.f125035c = this.f98486h;
        tVar.f125039g = new ie(viewN, holder, item, this);
        finderMediaLayout.a(item, tVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [com.tencent.mm.protobuf.e, java.lang.Object, wq4.qw1] */
    /* JADX WARN: Type inference failed for: r14v10, types: [sf2.f1] */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14, types: [u42.h] */
    /* JADX WARN: Type inference failed for: r14v34 */
    /* JADX WARN: Type inference failed for: r14v35 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r9v9, types: [com.tencent.mm.protobuf.e, com.tencent.mm.protobuf.f, wq4.rw1] */
    public final void J1(sf2.j5 feed, c75.s0 holder, boolean z16, Intent intent) {
        String nickName;
        com.tencent.mm.protobuf.g gVar;
        HashSet hashSet;
        zd2 object_extend;
        le2 le2Var;
        Intent intent2;
        zd2 object_extend2;
        zc2 zc2Var;
        String string;
        FinderItem feedObject;
        FinderItem feedObject2;
        FinderItem feedObject3;
        String string2;
        FinderItem feedObject4;
        FinderItem feedObject5;
        FinderObject finderObject;
        FinderObjectDesc objectDesc;
        ji1 liveDesc;
        FinderItem feedObject6;
        FinderItem feedObject7;
        Intent intent3;
        String stringExtra;
        Intent intent4;
        FinderItem feedObject8;
        FinderObject feedObject9;
        FinderItem feedObject10;
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(intent, "intent");
        boolean z17 = feed instanceof BaseFinderFeed;
        BaseFinderFeed baseFinderFeed = z17 ? (BaseFinderFeed) feed : null;
        intent.putExtra("CURRENT_FEED_ID", (baseFinderFeed == null || (feedObject10 = baseFinderFeed.getFeedObject()) == null) ? 0L : feedObject10.getId());
        BaseFinderFeed baseFinderFeed2 = z17 ? (BaseFinderFeed) feed : null;
        intent.putExtra("key_ad_flag", (baseFinderFeed2 == null || (feedObject8 = baseFinderFeed2.getFeedObject()) == null || (feedObject9 = feedObject8.getFeedObject()) == null) ? 0 : feedObject9.getAdFlag());
        intent.putExtra("LAUNCH_WITH_ANIM", z16);
        intent.putExtra("KEY_PARAMS_NOT_KEEP_CUR_LIVE", true);
        intent.putExtra("KEY_ENTER_LIVE_BACK_NEED_MINI_WINDOW", false);
        Context context = holder.f20431e;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        String stringExtra2 = (activity == null || (intent4 = activity.getIntent()) == null) ? null : intent4.getStringExtra("key_jsapi_bypass");
        if (!(stringExtra2 == null || stringExtra2.length() == 0)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullLiveConvert", "enterLive, byPass:" + stringExtra2, null);
            try {
                JSONObject jSONObject = new JSONObject(stringExtra2);
                intent.putExtra("key_enter_live_param_by_pass_type", jSONObject.optInt("by_pass_type"));
                intent.putExtra("key_enter_live_param_by_pass_info", jSONObject.optString("by_pass_info"));
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("Finder.FeedFullLiveConvert", th6, "byPassJson error", new Object[0]);
            }
        }
        Activity activity2 = context instanceof Activity ? (Activity) context : null;
        String str = "";
        if (activity2 != null && (intent3 = activity2.getIntent()) != null && (stringExtra = intent3.getStringExtra("key_extra_info")) != null) {
            try {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullLiveConvert", "enterLiveVisitorUI origin chnl_extra:".concat(stringExtra), null);
                JSONObject jSONObject2 = new JSONObject(wk5.i0.r(stringExtra, ";", ",", false));
                String stringExtra3 = intent.getStringExtra("key_chnl_extra");
                JSONObject jSONObjectPut = stringExtra3 != null ? new JSONObject(wk5.i0.r(stringExtra3, ";", ",", false)).put("s1s", jSONObject2.optJSONObject("s1s")) : null;
                if (jSONObjectPut != null) {
                    jSONObject2 = jSONObjectPut;
                }
                intent.putExtra("key_chnl_extra", jSONObject2.toString());
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullLiveConvert", "enterLiveVisitorUI final chnl_extra:".concat(stringExtra), null);
            } catch (Throwable th7) {
                com.tencent.mm.sdk.platformtools.m2.n("Finder.FeedFullLiveConvert", th7, "", new Object[0]);
            }
        }
        MMActivity f115726d = this.f98484f.getF115726d();
        if (f115726d != null) {
            BaseFinderFeed baseFinderFeed3 = z17 ? (BaseFinderFeed) feed : null;
            long id6 = (baseFinderFeed3 == null || (feedObject7 = baseFinderFeed3.getFeedObject()) == null) ? 0L : feedObject7.getId();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullLiveConvert", "[enterLiveVisitorUI] objectId = ".concat(ah0.v.t(id6)), null);
            ?? rw1Var = new rw1();
            ?? qw1Var = new qw1();
            y61 y61Var = new y61();
            y61 y61VarC3 = ((com.tencent.mm.plugin.finder.feed.bg) ((pp2.c7) d05.z.f207384a.a(f115726d).c(pp2.c7.class))).C3(id6);
            y61Var.set(0, y61VarC3 != null ? y61VarC3.getString(0) : null);
            qw1Var.set(0, y61Var);
            rw1Var.set(0, qw1Var);
            BaseFinderFeed baseFinderFeed4 = z17 ? (BaseFinderFeed) feed : null;
            rw1Var.set(1, (baseFinderFeed4 == null || (feedObject6 = baseFinderFeed4.getFeedObject()) == null) ? null : feedObject6.getDescription());
            BaseFinderFeed baseFinderFeed5 = z17 ? (BaseFinderFeed) feed : null;
            if (baseFinderFeed5 == null || (feedObject5 = baseFinderFeed5.getFeedObject()) == null || (finderObject = feedObject5.getFinderObject()) == null || (objectDesc = finderObject.getObjectDesc()) == null || (liveDesc = objectDesc.getLiveDesc()) == null || (string2 = liveDesc.getString(1)) == null) {
                string2 = "";
            }
            rw1Var.set(3, string2);
            BaseFinderFeed baseFinderFeed6 = z17 ? (BaseFinderFeed) feed : null;
            rw1Var.set(2, (baseFinderFeed6 == null || (feedObject4 = baseFinderFeed6.getFeedObject()) == null) ? null : feedObject4.getLocation());
            intent.putExtra("PRE_JOIN_LIVE_INFO", rw1Var.toByteArray());
        }
        BaseFinderFeed baseFinderFeed7 = z17 ? (BaseFinderFeed) feed : null;
        FinderObject feedObject11 = (baseFinderFeed7 == null || (feedObject3 = baseFinderFeed7.getFeedObject()) == null) ? null : feedObject3.getFeedObject();
        int i16 = this.U;
        if (i16 != 0 && feedObject11 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullLiveConvert", "enterLiveVisitorUI rewrite commentScene:" + i16 + " sessionBuffer:" + feedObject11.getSessionBuffer(), null);
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            ((fk2.f3) mVarC).se(feedObject11, i16, null);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(feed);
        oh5.l lVarDa = ((v52.f1) ((zb5.e0) bv4.n0.c(zb5.e0.class))).da(arrayList, feed);
        List list = (List) lVarDa.f319907d;
        int iIntValue = ((Number) lVarDa.f319908e).intValue();
        zg0 zg0Var = new zg0();
        zg0Var.set(0, "");
        zg0Var.set(1, "");
        zg0Var.set(2, Boolean.FALSE);
        zg0Var.set(3, -1);
        zg0Var.set(4, -1);
        zg0Var.set(5, 1);
        mx3 mx3Var = new mx3();
        mx3Var.set(1, Integer.valueOf(i16));
        BaseFinderFeed baseFinderFeed8 = z17 ? (BaseFinderFeed) feed : null;
        if (baseFinderFeed8 == null || (feedObject2 = baseFinderFeed8.getFeedObject()) == null || (nickName = feedObject2.getNickName()) == null) {
            nickName = "";
        }
        mx3Var.set(2, nickName);
        BaseFinderFeed baseFinderFeed9 = z17 ? (BaseFinderFeed) feed : null;
        mx3Var.set(5, (baseFinderFeed9 == null || (feedObject = baseFinderFeed9.getFeedObject()) == null) ? null : feedObject.getFeedObject());
        zg0Var.set(6, mx3Var);
        a04 a04Var = new a04();
        a04Var.set(10, Integer.valueOf(holder.getAdapterPosition() + 1));
        if (feedObject11 != null && (object_extend2 = feedObject11.getObject_extend()) != null && (zc2Var = (zc2) object_extend2.getCustom(4)) != null && (string = zc2Var.getString(2)) != null) {
            str = string;
        }
        byte[] bytes = str.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        a04Var.set(1, new com.tencent.mm.protobuf.g(bytes, 0, bytes.length));
        Activity activity3 = context instanceof Activity ? (Activity) context : null;
        boolean booleanExtra = (activity3 == null || (intent2 = activity3.getIntent()) == null) ? true : intent2.getBooleanExtra("key_jsapi_enable_history", true);
        if (booleanExtra) {
            gVar = null;
        } else {
            a04Var.set(25, Boolean.TRUE);
            gVar = null;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullLiveConvert", "enableHistory:" + booleanExtra, null);
        }
        if (feedObject11 != null && (object_extend = feedObject11.getObject_extend()) != null && (le2Var = (le2) object_extend.getCustom(12)) != null && ((se2) le2Var.getCustom(10)) != null) {
            se2 se2Var = new se2();
            jm2.g1 g1Var = jm2.m1.f281150g;
            jm2.m1 m1Var = jm2.m1.f281151h;
            se2Var.set(0, Integer.valueOf(((Boolean) m1Var.k(feedObject11).f319907d).booleanValue() ? 1 : 0));
            se2Var.set(1, Integer.valueOf(m1Var.l(feedObject11)));
            se2Var.set(3, m1Var.h(feedObject11));
            a04Var.set(30, new com.tencent.mm.protobuf.g(se2Var.toByteArray()));
        }
        zg0Var.set(7, a04Var);
        ix3 ix3Var = new ix3();
        a04 a04Var2 = (a04) zg0Var.getCustom(7);
        ix3Var.set(0, a04Var2 != null ? a04Var2.getByteString(1) : gVar);
        ?? r142 = feed instanceof sf2.f1 ? (sf2.f1) feed : gVar;
        ix3Var.set(1, r142 != 0 ? r142.f355338f : gVar);
        zg0Var.set(8, ix3Var);
        u42.b bVar = this.f97427e;
        bVar.getClass();
        u42.g gVarC = bVar.c(holder);
        if (gVarC != null && (hashSet = gVarC.f369885d) != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                Object obj = (u42.c) it.next();
                ?? r143 = obj instanceof u42.h ? (u42.h) obj : gVar;
                if (r143 != 0) {
                    r143.e2(intent, zg0Var);
                }
            }
        }
        zb5.e0 e0Var = (zb5.e0) bv4.n0.c(zb5.e0.class);
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((v52.f1) e0Var).ma(context, intent, list, iIntValue, zg0Var, null);
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void K0(c75.s0 holder, BaseFinderFeed baseFinderFeed, Boolean bool) {
        sf2.f1 item = (sf2.f1) baseFinderFeed;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        FinderFeedLiveNoticeView finderFeedLiveNoticeView = (FinderFeedLiveNoticeView) holder.n(R.id.efq);
        if (finderFeedLiveNoticeView == null) {
            return;
        }
        finderFeedLiveNoticeView.setVisibility(8);
    }

    public final c75.s0 K1(long j16) {
        RecyclerView recyclerView = this.C;
        androidx.recyclerview.widget.c2 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
        if (wxRecyclerAdapter != null) {
            return (c75.s0) c75.n0.V(wxRecyclerAdapter, j16, false, 2, null);
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void L0(c75.s0 holder, BaseFinderFeed baseFinderFeed) {
        sf2.f1 item = (sf2.f1) baseFinderFeed;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
    }

    public final Map L1(jp1 jp1Var) {
        long j16;
        oh5.l[] lVarArr = new oh5.l[3];
        boolean z16 = false;
        lVarArr[0] = new oh5.l("live_id", jp1Var != null ? ah0.v.t(jp1Var.getLong(0)) : 0);
        if (jp1Var != null && jp1Var.getInteger(2) == 1) {
            z16 = true;
        }
        if (z16) {
            yc2.s1 s1Var = yc2.s1.f434493e;
            j16 = 1;
        } else {
            yc2.s1 s1Var2 = yc2.s1.f434493e;
            j16 = 2;
        }
        lVarArr[1] = new oh5.l("live_enter_status", Long.valueOf(j16));
        lVarArr[2] = new oh5.l("share_username", "");
        return ph5.c1.j(lVarArr);
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void M0(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    public final boolean M1(sf2.f1 f1Var) {
        bj1 bj1Var;
        jp1 liveInfo = f1Var.getFeedObject().getLiveInfo();
        if ((liveInfo == null || (bj1Var = (bj1) liveInfo.getCustom(45)) == null || bj1Var.getInteger(0) != 1 || bj1Var.getInteger(3) == 1) ? false : true) {
            return true;
        }
        jp1 liveInfo2 = f1Var.getFeedObject().getLiveInfo();
        String string = liveInfo2 != null ? liveInfo2.getString(3) : null;
        if (string == null || string.length() == 0) {
            return true;
        }
        jp1 liveInfo3 = f1Var.getFeedObject().getLiveInfo();
        if ((liveInfo3 == null || qd2.a.f335566a.u(liveInfo3, "", liveInfo3.getLong(0))) ? false : true) {
            return true;
        }
        jp1 liveInfo4 = f1Var.getFeedObject().getLiveInfo();
        return liveInfo4 != null && liveInfo4.getInteger(42) == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x00b3  */
    @Override // com.tencent.mm.plugin.finder.convert.od
    /* renamed from: N1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n0(c75.s0 r23, android.view.View r24, sf2.f1 r25, android.view.MotionEvent r26) {
        /*
            Method dump skipped, instructions count: 519
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.xe.n0(c75.s0, android.view.View, sf2.f1, android.view.MotionEvent):void");
    }

    public final void O1(c75.s0 s0Var) {
        if (R1()) {
            View view = s0Var.itemView;
            kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.view.ViewGroup");
            int childCount = ((ViewGroup) view).getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                View view2 = s0Var.itemView;
                kotlin.jvm.internal.o.e(view2, "null cannot be cast to non-null type android.view.ViewGroup");
                View childAt = ((ViewGroup) view2).getChildAt(i16);
                if (!kotlin.jvm.internal.o.b(childAt, (ViewGroup) s0Var.n(R.id.jdk))) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(4);
                    Collections.reverse(arrayList);
                    ie0.a.d(childAt, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullLiveConvert", "refreshContainerForEnterLiveRoom", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    childAt.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(childAt, "com/tencent/mm/plugin/finder/convert/FinderFeedFullLiveConvert", "refreshContainerForEnterLiveRoom", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void P0(c75.s0 holder) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(holder, "holder");
        if (R1()) {
            return;
        }
        super.P0(holder);
        Object obj = holder.f20435i;
        sf2.f1 f1Var = obj instanceof sf2.f1 ? (sf2.f1) obj : null;
        if (f1Var != null) {
            P1(holder, f1Var, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void P1(c75.s0 r24, sf2.f1 r25, boolean r26) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 560
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.xe.P1(c75.s0, sf2.f1, boolean):void");
    }

    public final void Q1(FinderItem feedObject, int i16, Context context) {
        kotlin.jvm.internal.o.g(feedObject, "feedObject");
        kotlin.jvm.internal.o.g(context, "context");
        hj0 hj0Var = new hj0();
        hj0Var.set(0, Long.valueOf(feedObject.getFeedObject().getId()));
        hj0Var.set(1, feedObject.getFeedObject().getUsername());
        hj0Var.set(2, feedObject.getFeedObject().getSessionBuffer());
        hj0Var.set(5, Integer.valueOf(feedObject.getMediaType()));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullLiveConvert", "live expose adFlag : " + feedObject.getFeedObject().getAdFlag() + " actionType: " + i16, null);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("feedActionType", i16);
        jSONObject.put("value", System.currentTimeMillis() / ((long) 1000));
        hj0Var.set(3, jSONObject.toString());
        pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
        pp2.k9 k9VarWc = ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).Wc(context);
        ((dz0.w6) f5Var).sg(k9VarWc != null ? ((jz) k9VarWc).J3() : null, 18054, hj0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean R1() {
        /*
            r6 = this;
            java.lang.Class<pp2.f5> r0 = pp2.f5.class
            bv4.m r0 = bv4.n0.c(r0)
            pp2.f5 r0 = (pp2.f5) r0
            dz0.w6 r0 = (dz0.w6) r0
            boolean r0 = r0.Oe()
            r1 = 0
            if (r0 == 0) goto L12
            return r1
        L12:
            x52.nl r0 = x52.nl.f420402a
            o32.g r0 = r0.c()
            java.lang.Object r0 = r0.p()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r2 = 1
            if (r0 != r2) goto L27
            r0 = r2
            goto L28
        L27:
            r0 = r1
        L28:
            oh5.g r3 = x52.nl.f420533q2
            oh5.n r3 = (oh5.n) r3
            java.lang.Object r3 = r3.getValue()
            o32.g r3 = (o32.g) r3
            java.lang.Object r3 = r3.p()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            if (r3 != r2) goto L40
            r3 = r2
            goto L41
        L40:
            r3 = r1
        L41:
            java.lang.String r4 = "key_enable_mixed_timeline_with_liveroom"
            com.tencent.mm.plugin.finder.feed.j8 r5 = r6.f98484f
            if (r3 == 0) goto L5d
            com.tencent.mm.ui.MMActivity r3 = r5.getF115726d()
            if (r3 == 0) goto L58
            android.content.Intent r3 = r3.getIntent()
            if (r3 == 0) goto L58
            boolean r3 = r3.getBooleanExtra(r4, r1)
            goto L59
        L58:
            r3 = r1
        L59:
            if (r3 == 0) goto L5d
            r3 = r2
            goto L5e
        L5d:
            r3 = r1
        L5e:
            if (r0 == 0) goto L76
            com.tencent.mm.ui.MMActivity r5 = r5.getF115726d()
            if (r5 == 0) goto L71
            android.content.Intent r5 = r5.getIntent()
            if (r5 == 0) goto L71
            boolean r4 = r5.getBooleanExtra(r4, r1)
            goto L72
        L71:
            r4 = r1
        L72:
            if (r4 == 0) goto L76
            r4 = r2
            goto L77
        L76:
            r4 = r1
        L77:
            if (r0 == 0) goto L83
            int r0 = r6.U
            if (r0 == r2) goto L81
            r5 = 120(0x78, float:1.68E-43)
            if (r0 != r5) goto L83
        L81:
            r0 = r2
            goto L84
        L83:
            r0 = r1
        L84:
            if (r3 != 0) goto L8a
            if (r4 != 0) goto L8a
            if (r0 == 0) goto L8b
        L8a:
            r1 = r2
        L8b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.xe.R1():boolean");
    }

    public final void S1(Window window) {
        if (this.f99249p0 && window != null) {
            window.clearFlags(8192);
        }
        StringBuilder sb6 = new StringBuilder("unlock screen record:");
        sb6.append(this.f99249p0);
        sb6.append(",window:");
        sb6.append(window != null ? window.hashCode() : 0);
        sb6.append('!');
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullLiveConvert", sb6.toString(), null);
        this.f99249p0 = false;
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public boolean b0() {
        c75.s0 s0Var = this.f98501z;
        if (s0Var != null) {
            v42.e eVar = (v42.e) this.f97427e.a(s0Var, v42.e.class);
            Integer numValueOf = null;
            if (eVar != null) {
                c75.s0 s0Var2 = ((v32.l) eVar).f369882d.f369890i;
                ViewGroup viewGroup = s0Var2 != null ? (ViewGroup) s0Var2.n(R.id.ltb) : null;
                if (viewGroup != null) {
                    numValueOf = Integer.valueOf(viewGroup.getChildCount());
                }
            }
            if (numValueOf != null && numValueOf.intValue() == 0) {
                return true;
            }
        }
        return false;
    }

    @Override // c75.r
    public int e() {
        x52.nl nlVar = x52.nl.f420402a;
        boolean z16 = ((Number) ((o32.g) ((oh5.n) x52.nl.J6).getValue()).p()).intValue() == 1;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullLiveConvert", "getLayoutId slideModeEnable=" + z16, null);
        return z16 ? R.layout.bku : R.layout.p;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Exception {
        int iHashCode;
        sf2.f1 item = (sf2.f1) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        o(holder, item, i16, i17, z16, list);
        boolean zR1 = R1();
        u42.b bVar = this.f97427e;
        if (zR1) {
            v42.c cVar2 = (v42.c) bVar.a(holder, v42.c.class);
            FinderLiveRoomBanner finderLiveRoomBanner = (FinderLiveRoomBanner) holder.n(R.id.fs3);
            if (finderLiveRoomBanner != null) {
                finderLiveRoomBanner.setLiveRoomController(cVar2);
            }
            View viewN = holder.n(R.id.iar);
            if (viewN != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullLiveConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedLive;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullLiveConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedLive;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewN2 = holder.n(R.id.eqi);
            if (viewN2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullLiveConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedLive;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedFullLiveConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedLive;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            O1(holder);
            return;
        }
        if (z16) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("onBindViewHolder liveFeedStateChangeListener:");
        FinderFeedFullLiveConvert$liveFeedStateChangeListener$1 finderFeedFullLiveConvert$liveFeedStateChangeListener$1 = this.Z;
        sb6.append(finderFeedFullLiveConvert$liveFeedStateChangeListener$1);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullLiveConvert", sb6.toString(), null);
        finderFeedFullLiveConvert$liveFeedStateChangeListener$1.alive();
        com.tencent.mm.sdk.platformtools.m2.e(this.V, "onBindViewHolder getItemId: " + item.getItemId(), null);
        jp1 liveInfo = item.getFeedObject().getLiveInfo();
        int integer = liveInfo != null ? liveInfo.getInteger(2) : 2;
        if (!R1()) {
            ImageView imageView = (ImageView) holder.n(R.id.o77);
            ImageView imageView2 = (ImageView) holder.n(R.id.eqi);
            if (imageView2 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.FeedFullLiveConvert", "[refreshMask] holder=" + holder.getItemViewType() + " position=" + holder.getAdapterPosition() + " data=" + holder.f20435i + " holder=" + holder + ' ' + holder.itemView, null);
            }
            View viewN3 = holder.n(R.id.iar);
            q04 q04Var = (q04) ph5.n0.X(item.getFeedObject().getLiveMediaList());
            if (q04Var == null) {
                StringBuilder sb7 = new StringBuilder();
                jp1 liveInfo2 = item.getFeedObject().getLiveInfo();
                sb7.append(liveInfo2 != null ? Long.valueOf(liveInfo2.getLong(0)) : null);
                sb7.append(" firstMedia is empty");
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullLiveConvert", sb7.toString(), null);
            }
            String string = q04Var != null ? q04Var.getString(16) : null;
            if (string == null) {
                string = "";
            }
            String string2 = q04Var != null ? q04Var.getString(20) : null;
            if (string2 == null) {
                string2 = "";
            }
            String strConcat = string.concat(string2);
            if (com.tencent.mm.sdk.platformtools.x8.K0(strConcat)) {
                String string3 = q04Var != null ? q04Var.getString(1) : null;
                if (string3 == null) {
                    string3 = "";
                }
                String string4 = q04Var != null ? q04Var.getString(19) : null;
                strConcat = string3.concat(string4 != null ? string4 : "");
            }
            StringBuilder sb8 = new StringBuilder("refreshMask item=");
            b32.s1 contact = item.getContact();
            sb8.append(contact != null ? contact.G0() : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullLiveConvert", sb8.toString(), null);
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            if (integer == 1) {
                holder.itemView.post(new te(holder, item, integer, this));
                View viewN4 = holder.n(R.id.f98);
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewN4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullLiveConvert", "refreshMask", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedLive;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN4.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/convert/FinderFeedFullLiveConvert", "refreshMask", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedLive;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View viewN5 = holder.n(R.id.iar);
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(viewN5, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullLiveConvert", "refreshMask", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedLive;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN5.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewN5, "com/tencent/mm/plugin/finder/convert/FinderFeedFullLiveConvert", "refreshMask", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedLive;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View viewN6 = holder.n(R.id.f98);
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                ie0.a.d(viewN6, arrayList5.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullLiveConvert", "refreshMask", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedLive;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN6.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(viewN6, "com/tencent/mm/plugin/finder/convert/FinderFeedFullLiveConvert", "refreshMask", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedLive;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (M1(item)) {
                oe2.p1 p1Var = oe2.p1.f319052a;
                fj0.d dVarE = p1Var.e();
                oe2.s0 s0Var = new oe2.s0(strConcat);
                kotlin.jvm.internal.o.d(imageView2);
                dVarE.c(s0Var, imageView2, p1Var.h(oe2.o1.f319025d));
                if (viewN3 != null) {
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(8);
                    Collections.reverse(arrayList6);
                    ie0.a.d(viewN3, arrayList6.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullLiveConvert", "refreshMask", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedLive;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN3.setVisibility(((Integer) arrayList6.get(0)).intValue());
                    ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/convert/FinderFeedFullLiveConvert", "refreshMask", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedLive;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else {
                bv4.m mVarC = bv4.n0.c(dz0.qa.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                kotlin.jvm.internal.o.d(imageView2);
                dz0.qa.ye((dz0.qa) mVarC, imageView2, strConcat, 0, 4, null);
            }
        }
        Context context = holder.itemView.getContext();
        MMFinderUI mMFinderUI = context instanceof MMFinderUI ? (MMFinderUI) context : null;
        if (mMFinderUI != null) {
            if ((item.getFeedObject().getFeedObject().getBlock_cgi_flag() & 1) == 0) {
                pp2.c7 c7Var = (pp2.c7) d05.z.f207384a.a(mMFinderUI).c(pp2.c7.class);
                long id6 = item.getFeedObject().getId();
                String objectNonceId = item.getFeedObject().getObjectNonceId();
                jp1 liveInfo3 = item.getFeedObject().getLiveInfo();
                iHashCode = 0;
                ((com.tencent.mm.plugin.finder.feed.bg) c7Var).E3(id6, objectNonceId, liveInfo3 != null ? liveInfo3.getLong(0) : 0L, mMFinderUI);
            } else {
                iHashCode = 0;
            }
            pe peVar = new pe(this, item);
            View viewN7 = holder.n(R.id.fs3);
            if (viewN7 != null) {
                kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
                aVar.pe(viewN7, "live_room_card");
                ((kq1.a) aVar.ae(viewN7, 32, 26236)).da(viewN7, peVar);
                FinderItem feedObject = item.getFeedObject();
                Context context2 = viewN7.getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                s65.a1.h(viewN7, new ne(feedObject, this, context2));
            }
        } else {
            iHashCode = 0;
        }
        FinderLiveBubbleLayoutCompatSlideEnter finderLiveBubbleLayoutCompatSlideEnter = (FinderLiveBubbleLayoutCompatSlideEnter) holder.n(R.id.szd);
        if (finderLiveBubbleLayoutCompatSlideEnter != null) {
            bVar.getClass();
            u42.g gVarC = bVar.c(holder);
            v42.g gVar = (v42.g) (gVarC != null ? gVarC.a(v32.o.class) : null);
            com.tencent.mm.plugin.finder.feed.j8 contract = this.f98484f;
            kotlin.jvm.internal.o.g(contract, "contract");
            StringBuilder sb9 = new StringBuilder("onBind tabType=");
            int i18 = this.f98486h;
            sb9.append(i18);
            sb9.append(" mediaClickController=");
            if (gVar != null) {
                iHashCode = gVar.hashCode();
            }
            sb9.append(iHashCode);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveBubbleLayoutCompatSlideEnter", sb9.toString(), null);
            finderLiveBubbleLayoutCompatSlideEnter.A = gVar;
            finderLiveBubbleLayoutCompatSlideEnter.N = i18;
            finderLiveBubbleLayoutCompatSlideEnter.K = contract;
        }
    }

    @Override // com.tencent.mm.plugin.finder.convert.od, c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
        if (!R1()) {
            FinderMediaLayout finderMediaLayout = (FinderMediaLayout) holder.n(R.id.fs6);
            com.tencent.mm.plugin.finder.view.fq fqVar = com.tencent.mm.plugin.finder.view.fq.f124217f;
            com.tencent.mm.plugin.finder.view.k0 k0Var = new com.tencent.mm.plugin.finder.view.k0();
            k0Var.f124463a = recyclerView;
            finderMediaLayout.b(fqVar, k0Var);
            holder.s(R.id.a_x, 8);
            holder.s(R.id.c79, 8);
            holder.s(R.id.msw, 8);
            holder.s(R.id.ng5, 8);
            View viewN = holder.n(R.id.aur);
            if (viewN != null) {
                viewN.getLayoutParams().height = (int) (((Number) ((oh5.n) this.f98495t).getValue()).intValue() * 0.38d);
                return;
            }
            return;
        }
        FinderMediaLayout finderMediaLayout2 = (FinderMediaLayout) holder.n(R.id.fs6);
        com.tencent.mm.plugin.finder.view.fq fqVar2 = com.tencent.mm.plugin.finder.view.fq.f124219h;
        com.tencent.mm.plugin.finder.view.k0 k0Var2 = new com.tencent.mm.plugin.finder.view.k0();
        k0Var2.f124463a = recyclerView;
        finderMediaLayout2.b(fqVar2, k0Var2);
        O1(holder);
        s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
        vb5.r rVar = l52.p1.L.a().K;
        ((com.tencent.mm.feature.finder.live.v4) x0Var).getClass();
        if (rVar != null) {
            qb2.nc.f334699k = rVar;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        FinderLinearLayoutManager finderLinearLayoutManager = layoutManager instanceof FinderLinearLayoutManager ? (FinderLinearLayoutManager) layoutManager : null;
        if (finderLinearLayoutManager == null) {
            return;
        }
        finderLinearLayoutManager.f124613w = true;
    }

    @Override // com.tencent.mm.plugin.finder.convert.od, com.tencent.mm.plugin.finder.convert.b7, c75.r
    public void j(RecyclerView recyclerView) {
        c75.s0 s0Var;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (R1() && (s0Var = this.f98501z) != null) {
            View view = s0Var.itemView;
            SimpleTouchableLayout simpleTouchableLayout = view instanceof SimpleTouchableLayout ? (SimpleTouchableLayout) view : null;
            if (simpleTouchableLayout != null) {
                simpleTouchableLayout.a(false, "Finder.FeedFullLiveConvert");
            }
            v42.c cVar = (v42.c) this.f97427e.a(s0Var, v42.c.class);
            if (cVar != null) {
                ((s72.j1) cVar).N3(s0Var, false);
            }
        }
        super.j(recyclerView);
        StringBuilder sb6 = new StringBuilder("onDetachedFromRecyclerView liveFeedStateChangeListener:");
        FinderFeedFullLiveConvert$liveFeedStateChangeListener$1 finderFeedFullLiveConvert$liveFeedStateChangeListener$1 = this.Z;
        sb6.append(finderFeedFullLiveConvert$liveFeedStateChangeListener$1);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullLiveConvert", sb6.toString(), null);
        Context context = recyclerView.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        S1(activity != null ? activity.getWindow() : null);
        finderFeedFullLiveConvert$liveFeedStateChangeListener$1.dead();
        this.Y.dead();
        kotlinx.coroutines.q2 q2Var = this.W;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        StringBuilder sb7 = new StringBuilder("onDetachedFromRecyclerView deleteJob: ");
        kotlinx.coroutines.q2 q2Var2 = this.W;
        sb7.append(q2Var2 != null ? Boolean.valueOf(q2Var2.a()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(this.V, sb7.toString(), null);
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void j0(c75.s0 holder) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(holder, "holder");
        super.j0(holder);
        Object obj = holder.f20435i;
        sf2.f1 f1Var = obj instanceof sf2.f1 ? (sf2.f1) obj : null;
        if (f1Var != null) {
            jp1 liveInfo = f1Var.getFeedObject().getLiveInfo();
            if (liveInfo != null && liveInfo.getInteger(2) == 2) {
                C(holder, f1Var);
            }
            if (((Number) x52.nl.f420462h3.p()).intValue() > 0) {
                P1(holder, f1Var, true);
            }
            if (R1()) {
                FinderLiveRoomBanner finderLiveRoomBanner = (FinderLiveRoomBanner) holder.n(R.id.fs3);
                v42.c cVar = (v42.c) this.f97427e.a(holder, v42.c.class);
                if (cVar != null) {
                    ((s72.j1) cVar).M3(holder, finderLiveRoomBanner != null ? finderLiveRoomBanner.getMediaView() : null, f1Var);
                }
                O1(holder);
                View view = holder.itemView;
                SimpleTouchableLayout simpleTouchableLayout = view instanceof SimpleTouchableLayout ? (SimpleTouchableLayout) view : null;
                if (simpleTouchableLayout != null) {
                    simpleTouchableLayout.a(true, "Finder.FeedFullLiveConvert");
                }
                Context context = holder.l().getContext();
                Activity activity = context instanceof Activity ? (Activity) context : null;
                View viewFindViewById = activity != null ? activity.findViewById(R.id.ggn) : null;
                if (viewFindViewById == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(4);
                Collections.reverse(arrayList);
                View view2 = viewFindViewById;
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullLiveConvert", "onFocusFeedCenter", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/convert/FinderFeedFullLiveConvert", "onFocusFeedCenter", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void k0(androidx.lifecycle.y owner) {
        RecyclerView recyclerViewL;
        kotlin.jvm.internal.o.g(owner, "owner");
        if (R1()) {
            c75.s0 s0Var = this.f98501z;
            if (s0Var != null) {
                View view = s0Var.itemView;
                SimpleTouchableLayout simpleTouchableLayout = view instanceof SimpleTouchableLayout ? (SimpleTouchableLayout) view : null;
                if (simpleTouchableLayout != null) {
                    simpleTouchableLayout.a(false, "Finder.FeedFullLiveConvert");
                }
                v42.c cVar = (v42.c) this.f97427e.a(s0Var, v42.c.class);
                if (cVar != null) {
                    ((s72.j1) cVar).N3(s0Var, true);
                }
            }
            c75.s0 s0Var2 = this.f98501z;
            Context context = (s0Var2 == null || (recyclerViewL = s0Var2.l()) == null) ? null : recyclerViewL.getContext();
            Activity activity = context instanceof Activity ? (Activity) context : null;
            View viewFindViewById = activity != null ? activity.findViewById(R.id.ggn) : null;
            if (viewFindViewById == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullLiveConvert", "onLifecycleStop", "(Landroidx/lifecycle/LifecycleOwner;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/convert/FinderFeedFullLiveConvert", "onLifecycleStop", "(Landroidx/lifecycle/LifecycleOwner;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // com.tencent.mm.plugin.finder.convert.od, c75.r
    public void l(c75.s0 holder) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(holder, "holder");
        super.l(holder);
        StringBuilder sb6 = new StringBuilder("onViewRecycled liveFeedStateChangeListener:");
        FinderFeedFullLiveConvert$liveFeedStateChangeListener$1 finderFeedFullLiveConvert$liveFeedStateChangeListener$1 = this.Z;
        sb6.append(finderFeedFullLiveConvert$liveFeedStateChangeListener$1);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullLiveConvert", sb6.toString(), null);
        RecyclerView recyclerViewL = holder.l();
        Context context = recyclerViewL != null ? recyclerViewL.getContext() : null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        S1(activity != null ? activity.getWindow() : null);
        finderFeedFullLiveConvert$liveFeedStateChangeListener$1.dead();
        this.Y.dead();
        FinderFeedLiveRecommendView finderFeedLiveRecommendView = (FinderFeedLiveRecommendView) holder.n(R.id.efr);
        finderFeedLiveRecommendView.getClass();
        finderFeedLiveRecommendView.f123313i.clear();
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedLiveRecommendView", "[clearAll]", null);
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public boolean l0(c75.s0 holder, View view, FinderObject finderObj, MotionEvent motionEvent, Intent intent) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(finderObj, "finderObj");
        if (R1()) {
            return true;
        }
        this.f97427e.e(holder, view, intent);
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void m0(c75.s0 holder, View view, MotionEvent e16, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(e16, "e");
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void m1(BaseFinderFeed baseFinderFeed, c75.s0 holder, boolean z16, int i16) throws Resources.NotFoundException {
        sf2.f1 item = (sf2.f1) baseFinderFeed;
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.m1(item, holder, z16, i16);
        ViewGroup viewGroup = (ViewGroup) holder.n(R.id.lkg);
        if (viewGroup != null) {
            viewGroup.setOnClickListener(new ue(holder, item, this));
        }
        v42.a aVar = (v42.a) this.f97427e.a(holder, v42.a.class);
        if (aVar != null) {
            boolean zIsEmpty = jm2.m1.f281151h.h(item.getFeedObject().getFeedObject()).isEmpty();
            s72.d0 d0Var = (s72.d0) aVar;
            c75.s0 s0Var = d0Var.f369882d.f369890i;
            Context context = s0Var != null ? s0Var.f20431e : null;
            if (context == null) {
                return;
            }
            if (!kotlin.jvm.internal.o.b(d0Var.f352879q, Boolean.valueOf(zIsEmpty))) {
                if (zIsEmpty) {
                    MaxHeightWxRecyclerView maxHeightWxRecyclerViewN3 = d0Var.N3();
                    if (maxHeightWxRecyclerViewN3 != null) {
                        maxHeightWxRecyclerViewN3.setTranslationY(is4.a.h(context, R.dimen.dv));
                    }
                    MaxHeightWxRecyclerView maxHeightWxRecyclerViewN32 = d0Var.N3();
                    if (maxHeightWxRecyclerViewN32 != null) {
                        maxHeightWxRecyclerViewN32.setMaxHeight(is4.a.h(context, R.dimen.dr));
                    }
                } else {
                    MaxHeightWxRecyclerView maxHeightWxRecyclerViewN33 = d0Var.N3();
                    if (maxHeightWxRecyclerViewN33 != null) {
                        maxHeightWxRecyclerViewN33.setTranslationY(is4.a.h(context, R.dimen.c9));
                    }
                    MaxHeightWxRecyclerView maxHeightWxRecyclerViewN34 = d0Var.N3();
                    if (maxHeightWxRecyclerViewN34 != null) {
                        maxHeightWxRecyclerViewN34.setMaxHeight(is4.a.h(context, R.dimen.df));
                    }
                }
                r72.d dVar = d0Var.f352872g;
                if (dVar != null) {
                    dVar.notifyDataSetChanged();
                }
                d0Var.f352879q = Boolean.valueOf(zIsEmpty);
            }
            MaxHeightWxRecyclerView maxHeightWxRecyclerViewN35 = d0Var.N3();
            if (maxHeightWxRecyclerViewN35 != null && maxHeightWxRecyclerViewN35.getVisibility() == 0) {
                MaxHeightWxRecyclerView maxHeightWxRecyclerViewN36 = d0Var.N3();
                if ((maxHeightWxRecyclerViewN36 != null ? maxHeightWxRecyclerViewN36.getChildCount() : 0) > 0) {
                    d0Var.O3();
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.convert.b7
    public List n() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(super.n());
        ((f12.a1) ((dz0.qa) bv4.n0.c(dz0.qa.class))).getClass();
        arrayList.addAll(ph5.c0.i(s72.b2.class, s72.e2.class, s72.l2.class, s72.u.class, s72.k0.class, s72.l.class, s72.n3.class, s72.c4.class, s72.j0.class, s72.r.class, s72.d.class, s72.c2.class, s72.k.class, s72.q4.class, s72.x4.class, s72.c.class, s72.e6.class, s72.z7.class, s72.o4.class, s72.w0.class, s72.v3.class, s72.c5.class, s72.g5.class, s72.l8.class, s72.r1.class, s72.v0.class, s72.d0.class, s72.a1.class, s72.g1.class, s72.d1.class, s72.p2.class, s72.j1.class));
        arrayList.add(v32.o.class);
        arrayList.add(v32.l.class);
        arrayList.add(v32.k.class);
        arrayList.add(v32.b.class);
        arrayList.add(v32.i.class);
        return arrayList;
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void q0(long j16, c75.s0 holder) {
        FinderItem feedObject;
        jp1 liveInfo;
        kotlin.jvm.internal.o.g(holder, "holder");
        StringBuilder sb6 = new StringBuilder("onScrollIdle focusPos: ");
        c75.s0 s0Var = this.f98501z;
        Integer numValueOf = null;
        sb6.append(s0Var != null ? Integer.valueOf(s0Var.getAdapterPosition()) : null);
        sb6.append(" feedId: ");
        sb6.append(j16);
        String string = sb6.toString();
        String str = this.V;
        com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
        c75.s0 s0VarK1 = K1(j16);
        if (s0VarK1 != null) {
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) s0VarK1.f20435i;
            if ((baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L) == j16) {
                this.X = j16;
                if (baseFinderFeed != null && (feedObject = baseFinderFeed.getFeedObject()) != null && (liveInfo = feedObject.getLiveInfo()) != null) {
                    numValueOf = Integer.valueOf(liveInfo.getInteger(2));
                }
                I1(this, j16, true, numValueOf, null, 8, null);
                return;
            }
            StringBuilder sb7 = new StringBuilder("onScrollIdle isShown = false, feedId: ");
            sb7.append(j16);
            sb7.append(" deleteJob: ");
            kotlinx.coroutines.q2 q2Var = this.W;
            sb7.append(q2Var != null ? Boolean.valueOf(q2Var.a()) : null);
            com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
            kotlinx.coroutines.q2 q2Var2 = this.W;
            if (q2Var2 != null) {
                kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void s0(c75.s0 holder, int i16, int i17, boolean z16) {
        FinderItem feedObject;
        kotlin.jvm.internal.o.g(holder, "holder");
        super.s0(holder, i16, i17, z16);
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        FinderHomeUIC finderHomeUIC = (FinderHomeUIC) zVar.a((AppCompatActivity) context).e(FinderHomeUIC.class);
        int iC3 = finderHomeUIC != null ? finderHomeUIC.C3() : 0;
        StringBuilder sb6 = new StringBuilder("onUnFocusFeedCenter isFromScroll:");
        sb6.append(z16);
        sb6.append(",newTabType:");
        sb6.append(iC3);
        sb6.append(",curTabType:");
        int i18 = this.f98486h;
        sb6.append(i18);
        sb6.append(',');
        qd2.a aVar = qd2.a.f335566a;
        Object obj = holder.f20435i;
        sf2.f1 f1Var = obj instanceof sf2.f1 ? (sf2.f1) obj : null;
        sb6.append(aVar.y((f1Var == null || (feedObject = f1Var.getFeedObject()) == null) ? null : feedObject.getLiveInfo()));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullLiveConvert", sb6.toString(), null);
        if (z16 || iC3 != i18) {
            Context context2 = holder.l().getContext();
            Activity activity = context2 instanceof Activity ? (Activity) context2 : null;
            S1(activity != null ? activity.getWindow() : null);
            if (R1()) {
                View view = holder.itemView;
                SimpleTouchableLayout simpleTouchableLayout = view instanceof SimpleTouchableLayout ? (SimpleTouchableLayout) view : null;
                if (simpleTouchableLayout != null) {
                    simpleTouchableLayout.a(false, "Finder.FeedFullLiveConvert");
                }
                v42.c cVar = (v42.c) this.f97427e.a(holder, v42.c.class);
                if (cVar != null) {
                    ((s72.j1) cVar).N3(holder, false);
                }
                Context context3 = holder.l().getContext();
                Activity activity2 = context3 instanceof Activity ? (Activity) context3 : null;
                View viewFindViewById = activity2 != null ? activity2.findViewById(R.id.ggn) : null;
                if (viewFindViewById != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    View view2 = viewFindViewById;
                    ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullLiveConvert", "onUnFocusFeedCenter", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;IIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/finder/convert/FinderFeedFullLiveConvert", "onUnFocusFeedCenter", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;IIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                RecyclerView.LayoutManager layoutManager = holder.l().getLayoutManager();
                FinderLinearLayoutManager finderLinearLayoutManager = layoutManager instanceof FinderLinearLayoutManager ? (FinderLinearLayoutManager) layoutManager : null;
                if (finderLinearLayoutManager != null) {
                    finderLinearLayoutManager.f124613w = false;
                }
            }
        }
        Object obj2 = holder.f20435i;
        sf2.f1 f1Var2 = obj2 instanceof sf2.f1 ? (sf2.f1) obj2 : null;
        if (f1Var2 == null || f1Var2.getFeedObject().isLiveFeedExptOn()) {
            return;
        }
        dz0.qa qaVar = (dz0.qa) bv4.n0.c(dz0.qa.class);
        FinderObject feedObject2 = f1Var2.getFeedObject().getFeedObject();
        pp2.k9 k9VarWc = ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).Wc(context);
        al2 al2VarJ3 = k9VarWc != null ? ((jz) k9VarWc).J3() : null;
        ((f12.a1) qaVar).getClass();
        qb2.x5.f335102a.e(context, feedObject2, al2VarJ3, true);
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void t0(g42.f ev5) {
        c75.s0 s0Var;
        kotlin.jvm.internal.o.g(ev5, "ev");
        RecyclerView recyclerView = this.C;
        androidx.recyclerview.widget.c2 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
        if (wxRecyclerAdapter == null || (s0Var = (c75.s0) c75.n0.V(wxRecyclerAdapter, ev5.f236022j, false, 2, null)) == null) {
            return;
        }
        Object obj = s0Var.f20435i;
        sf2.f1 f1Var = obj instanceof sf2.f1 ? (sf2.f1) obj : null;
        if (f1Var == null) {
            return;
        }
        this.f97427e.g(s0Var, ev5);
        if (f1Var.getFeedObject().isLiveFeedExptOn()) {
            return;
        }
        dz0.qa qaVar = (dz0.qa) bv4.n0.c(dz0.qa.class);
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        FinderObject feedObject = f1Var.getFeedObject().getFeedObject();
        pp2.k9 k9VarWc = ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).Wc(context);
        al2 al2VarJ3 = k9VarWc != null ? ((jz) k9VarWc).J3() : null;
        ((f12.a1) qaVar).getClass();
        qb2.x5.f335102a.e(context, feedObject, al2VarJ3, true);
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void u0(g42.f ev5) {
        c75.s0 s0Var;
        jp1 liveInfo;
        int i16;
        kotlin.jvm.internal.o.g(ev5, "ev");
        RecyclerView recyclerView = this.C;
        androidx.recyclerview.widget.c2 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
        if (wxRecyclerAdapter == null || (s0Var = (c75.s0) c75.n0.V(wxRecyclerAdapter, ev5.f236022j, false, 2, null)) == null) {
            return;
        }
        Object obj = s0Var.f20435i;
        sf2.f1 f1Var = obj instanceof sf2.f1 ? (sf2.f1) obj : null;
        if (f1Var == null) {
            return;
        }
        this.f97427e.h(s0Var, ev5);
        dz0.pa paVar = (dz0.pa) bv4.n0.c(dz0.pa.class);
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        pp2.k9 k9VarWc = ((dz0.d2) paVar).Wc(context);
        int i17 = k9VarWc != null ? ((jz) k9VarWc).f126830m : 0;
        if (f1Var.getFeedObject().isLiveFeedExptOn()) {
            return;
        }
        ((f12.a1) ((dz0.qa) bv4.n0.c(dz0.qa.class))).getClass();
        qb2.x5 x5Var = qb2.x5.f335102a;
        jp1 liveInfo2 = f1Var.getFeedObject().getLiveInfo();
        String string = liveInfo2 != null ? liveInfo2.getString(3) : null;
        boolean z16 = true;
        if ((string == null || string.length() == 0) || ((i16 = this.f98486h) != 1 && i16 != 3 && i16 != 4 && i16 != 35 && i17 != 1)) {
            z16 = false;
        }
        if (z16) {
            dz0.qa qaVar = (dz0.qa) bv4.n0.c(dz0.qa.class);
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            FinderObject finderObject = f1Var.getFeedObject().getFeedObject();
            dz0.pa paVar2 = (dz0.pa) bv4.n0.c(dz0.pa.class);
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            pp2.k9 k9VarWc2 = ((dz0.d2) paVar2).Wc(context);
            al2 al2VarJ3 = k9VarWc2 != null ? ((jz) k9VarWc2).J3() : null;
            ((f12.a1) qaVar).getClass();
            kotlin.jvm.internal.o.g(finderObject, "finderObject");
            long j16 = qb2.x5.f335111j;
            jp1 liveInfo3 = finderObject.getLiveInfo();
            if (j16 == (liveInfo3 != null ? liveInfo3.getLong(0) : 0L)) {
                return;
            }
            jp1 liveInfo4 = finderObject.getLiveInfo();
            qb2.x5.f335111j = liveInfo4 != null ? liveInfo4.getLong(0) : 0L;
            jp1 liveInfo5 = finderObject.getLiveInfo();
            boolean z17 = ah0.v.z(liveInfo5 != null ? liveInfo5.getLong(58) : 0L, 1L);
            int i18 = qb2.x5.f335104c;
            if (z17) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFeedFlowReporter", "[needJoinLiveOnExposure] true", null);
                if (md2.j4.f304079a.E()) {
                    tw4.u7.makeText(context, "\u5f53\u524d\u76f4\u64adfeed\u66dd\u5149\u5373\u4e0a\u62a5", 0).show();
                }
            } else {
                jp1 liveInfo6 = finderObject.getLiveInfo();
                integer = ((liveInfo6 != null ? liveInfo6.getInteger(38) : 0) <= 0 || (liveInfo = finderObject.getLiveInfo()) == null) ? i18 : liveInfo.getInteger(38);
            }
            StringBuilder sb6 = new StringBuilder("startPlayLiveOnFeedFlow: validWatchTime:");
            sb6.append(integer);
            sb6.append(", serverConfigTime:");
            jp1 liveInfo7 = finderObject.getLiveInfo();
            sb6.append(liveInfo7 != null ? Integer.valueOf(liveInfo7.getInteger(38)) : null);
            sb6.append(", clientValidWatchTime:");
            sb6.append(i18);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFeedFlowReporter", sb6.toString(), null);
            qb2.x5.f335103b = new qb2.u5(integer, context, finderObject, al2VarJ3);
            qb2.x5.f335105d.c(integer * 1000, 0L);
        }
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void w(c75.s0 holder, BaseFinderFeed baseFinderFeed, int i16) {
        sf2.f1 item = (sf2.f1) baseFinderFeed;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        FinderBaseMediaBanner finderBaseMediaBanner = (FinderBaseMediaBanner) holder.n(R.id.fs3);
        if (finderBaseMediaBanner != null) {
            Context context = finderBaseMediaBanner.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            int i17 = ((Activity) context).getBaseContext().getResources().getDisplayMetrics().widthPixels;
            Object parent = holder.l().getParent().getParent();
            kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
            int bottom = ((View) parent).getBottom();
            LinkedList<q04> mediaList = item.getFeedObject().getMediaList();
            q04 first = mediaList.getFirst();
            Iterator<T> it = mediaList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                q04 q04Var = (q04) it.next();
                q04 q04Var2 = first;
                if ((q04Var2.getFloat(5) * 1.0f) / q04Var2.getFloat(4) < (q04Var.getFloat(5) * 1.0f) / q04Var.getFloat(4)) {
                    first = q04Var;
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullLiveConvert", "calculateMediaLayoutParams res:[" + q04Var.getFloat(4) + " x " + q04Var.getFloat(5), null);
            }
            finderBaseMediaBanner.getMediaView().getLayoutParams().width = i17;
            finderBaseMediaBanner.getMediaView().getLayoutParams().height = bottom;
            ViewGroup.LayoutParams layoutParams = finderBaseMediaBanner.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = 0;
            layoutParams2.bottomMargin = 0;
            layoutParams2.gravity = 17;
            FinderVideoLayout finderVideoLayout = (FinderVideoLayout) holder.n(R.id.e_k);
            Object layoutParams3 = finderVideoLayout != null ? finderVideoLayout.getLayoutParams() : null;
            FrameLayout.LayoutParams layoutParams4 = layoutParams3 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams4 != null) {
                layoutParams4.topMargin = 0;
                layoutParams4.bottomMargin = 0;
                layoutParams4.gravity = 17;
            }
            finderBaseMediaBanner.requestLayout();
        }
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void w0(c75.s0 holder, BaseFinderFeed baseFinderFeed, boolean z16, long j16, ld0 ld0Var, int i16, int i17, boolean z17, long j17, int i18, int i19) {
        sf2.f1 item = (sf2.f1) baseFinderFeed;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.tencent.mm.plugin.finder.convert.FinderFeedFullLiveConvert$liveFeedStateChangeListener$1] */
    public xe(xm2.j7 videoCore, com.tencent.mm.plugin.finder.feed.j8 contract, boolean z16, int i16, int i17) {
        super(contract, z16, i16, false);
        kotlin.jvm.internal.o.g(videoCore, "videoCore");
        kotlin.jvm.internal.o.g(contract, "contract");
        this.T = videoCore;
        this.U = i17;
        this.V = "LiveFeedDelete_" + hashCode();
        this.Y = new IListener<FeedLiveFeedExposeEvent>(contract.getF115726d()) { // from class: com.tencent.mm.plugin.finder.convert.FinderFeedFullLiveConvert$liveFeedExposeListener$1

            /* renamed from: e */
            public final /* synthetic */ com.tencent.mm.plugin.finder.feed.j8 f97314e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public FinderFeedFullLiveConvert$liveFeedExposeListener$1(com.tencent.mm.plugin.finder.feed.j8 contract2, MMActivity mMActivity) {
                super(mMActivity);
                j8Var = contract2;
                this.__eventId = 339975038;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedLiveFeedExposeEvent event = (FeedLiveFeedExposeEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                StringBuilder sb6 = new StringBuilder("liveFeedExposeListener receive feedId: ");
                sb6.append(event.f51595g.f212790a);
                sb6.append(" focusedHolder: ");
                xe xeVar = this.f97313d;
                sb6.append(xeVar.f98501z);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullLiveConvert", sb6.toString(), null);
                com.tencent.mm.plugin.finder.feed.j8 j8Var = j8Var;
                if (!j8Var.getF115726d().isPaused()) {
                    return false;
                }
                c75.s0 s0Var = xeVar.f98501z;
                com.tencent.mm.plugin.finder.feed.model.internal.r0 r0Var = s0Var != null ? (BaseFinderFeed) s0Var.f20435i : null;
                sf2.f1 f1Var = r0Var instanceof sf2.f1 ? (sf2.f1) r0Var : null;
                if (f1Var == null) {
                    return false;
                }
                FinderItem feedObject = f1Var.getFeedObject();
                AppCompatActivity context = j8Var.getF115726d().getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                xeVar.Q1(feedObject, 68, context);
                return false;
            }
        };
        final MMActivity f115726d = contract2.getF115726d();
        this.Z = new IListener<FeedUpdateEvent>(f115726d) { // from class: com.tencent.mm.plugin.finder.convert.FinderFeedFullLiveConvert$liveFeedStateChangeListener$1
            {
                this.__eventId = 439877283;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedUpdateEvent event = (FeedUpdateEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                ah0.v.T(0L, new oe(event, this.f97315d));
                return false;
            }
        };
    }
}
