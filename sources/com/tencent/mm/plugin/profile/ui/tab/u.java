package com.tencent.mm.plugin.profile.ui.tab;

import android.content.Context;
import android.graphics.Paint;
import android.text.TextPaint;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.profile.ui.tab.view.ProfileLiveNotifyTextLayout;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.l6;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.neattextview.textview.layout.NeatLayout;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import dz0.p7;
import dz0.qa;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Map;
import pp2.za;
import v52.d5;
import wq4.al2;
import wq4.dj;
import wq4.hk;
import wq4.rv1;

/* loaded from: classes13.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final MMActivity f145344a;

    /* renamed from: b, reason: collision with root package name */
    public hk f145345b;

    /* renamed from: c, reason: collision with root package name */
    public final View f145346c;

    /* renamed from: d, reason: collision with root package name */
    public final long f145347d;

    /* renamed from: e, reason: collision with root package name */
    public final View f145348e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f145349f;

    /* renamed from: g, reason: collision with root package name */
    public final View f145350g;

    /* renamed from: h, reason: collision with root package name */
    public final ProfileLiveNotifyTextLayout f145351h;

    /* renamed from: i, reason: collision with root package name */
    public final View f145352i;

    /* renamed from: j, reason: collision with root package name */
    public final TextView f145353j;

    /* renamed from: k, reason: collision with root package name */
    public final View f145354k;

    /* renamed from: l, reason: collision with root package name */
    public final View f145355l;

    /* renamed from: m, reason: collision with root package name */
    public final Context f145356m;

    /* renamed from: n, reason: collision with root package name */
    public dj f145357n;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f145358o;

    /* renamed from: p, reason: collision with root package name */
    public za f145359p;

    public u(MMActivity activity, hk profileInfo, View rootView, long j16) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(profileInfo, "profileInfo");
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.f145344a = activity;
        this.f145345b = profileInfo;
        this.f145346c = rootView;
        this.f145347d = j16;
        View viewFindViewById = rootView.findViewById(R.id.cc8);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f145348e = viewFindViewById;
        View viewFindViewById2 = viewFindViewById.findViewById(R.id.caa);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f145349f = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewFindViewById.findViewById(R.id.ca9);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f145350g = viewFindViewById3;
        View viewFindViewById4 = viewFindViewById.findViewById(R.id.ca_);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f145351h = (ProfileLiveNotifyTextLayout) viewFindViewById4;
        View viewFindViewById5 = viewFindViewById.findViewById(R.id.caf);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f145352i = viewFindViewById5;
        View viewFindViewById6 = viewFindViewById.findViewById(R.id.cae);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f145353j = (TextView) viewFindViewById6;
        View viewFindViewById7 = viewFindViewById.findViewById(R.id.cad);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f145354k = viewFindViewById7;
        View viewFindViewById8 = viewFindViewById.findViewById(R.id.cac);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f145355l = viewFindViewById8;
        AppCompatActivity context = activity.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f145356m = context;
        if (this.f145345b.f400844u.size() > 0) {
            this.f145357n = (dj) this.f145345b.f400844u.getFirst();
            com.tencent.mm.sdk.platformtools.m2.j("ContactBizHeaderLiveNoticeLogic", "init liveNoticeInfo ok!", null);
        }
    }

    public static final void a(u uVar, boolean z16) {
        if (uVar.b()) {
            String strB = yy0.j1.b(uVar.f145345b.f400842s.f403217d);
            Context context = uVar.f145356m;
            uVar.f145358o = com.tencent.mm.ui.widget.dialog.r3.g(context, context.getString(R.string.f46576zq), true, 3, null);
            int i16 = z16 ? 1 : 2;
            com.tencent.mm.sdk.platformtools.m2.j("ContactBizHeaderLiveNoticeLogic", "try to send cgi, sendCgiType = " + i16, null);
            s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
            kotlin.jvm.internal.o.d(strB);
            dj djVar = uVar.f145357n;
            kotlin.jvm.internal.o.d(djVar);
            String notice_id = djVar.f397382g;
            kotlin.jvm.internal.o.f(notice_id, "notice_id");
            ((v4) x0Var).Ra(strB, notice_id, i16, null, 1).j().K(new n(uVar, z16, strB));
        }
    }

    public final boolean b() {
        dj djVar = this.f145357n;
        if (djVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("ContactBizHeaderLiveNoticeLogic", "liveInfo == null", null);
            return false;
        }
        kotlin.jvm.internal.o.d(djVar);
        if (!x8.K0(djVar.f397382g)) {
            dj djVar2 = this.f145357n;
            kotlin.jvm.internal.o.d(djVar2);
            if (djVar2.f397379d != 0) {
                if (this.f145345b.f400842s.f403217d.f181696a.length != 0) {
                    return true;
                }
                com.tencent.mm.sdk.platformtools.m2.j("ContactBizHeaderLiveNoticeLogic", "finder username is empty", null);
                return false;
            }
        }
        Object[] objArr = new Object[2];
        dj djVar3 = this.f145357n;
        kotlin.jvm.internal.o.d(djVar3);
        objArr[0] = Boolean.valueOf(x8.K0(djVar3.f397382g));
        dj djVar4 = this.f145357n;
        kotlin.jvm.internal.o.d(djVar4);
        objArr[1] = Boolean.valueOf(djVar4.f397379d == 0);
        com.tencent.mm.sdk.platformtools.m2.j("ContactBizHeaderLiveNoticeLogic", "notice_id is empty? %s, start_time == 0? %s", objArr);
        return false;
    }

    public final void c(boolean z16) {
        String string;
        Context context = this.f145356m;
        if (z16) {
            string = context.getResources().getString(R.string.cs7);
            kotlin.jvm.internal.o.d(string);
        } else {
            string = context.getResources().getString(R.string.cs6);
            kotlin.jvm.internal.o.d(string);
        }
        this.f145353j.setText(string);
        View view = this.f145354k;
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/tab/ContactBizHeaderLiveNoticeLogic", "refreshNoticeBtnStatue", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/profile/ui/tab/ContactBizHeaderLiveNoticeLogic", "refreshNoticeBtnStatue", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void d() throws Exception {
        if (!b()) {
            com.tencent.mm.sdk.platformtools.m2.j("ContactBizHeaderLiveNoticeLogic", "check fail!", null);
            View view = this.f145348e;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/tab/ContactBizHeaderLiveNoticeLogic", "setupLiveNotifyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/profile/ui/tab/ContactBizHeaderLiveNoticeLogic", "setupLiveNotifyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.f145348e;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/tab/ContactBizHeaderLiveNoticeLogic", "setupLiveNotifyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/profile/ui/tab/ContactBizHeaderLiveNoticeLogic", "setupLiveNotifyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f145346c;
        if (view3.getTag(R.id.f40107ak0) == null) {
            view3.setTag(R.id.f40107ak0, Boolean.TRUE);
            fg3.g.d(this.f145345b.f400830d.f400787d, 1701, this.f145347d, this.f145344a.getIntent());
        }
        dj djVar = this.f145357n;
        View view4 = this.f145352i;
        if (djVar != null) {
            String strB = yy0.j1.b(this.f145345b.f400842s.f403217d);
            kotlin.jvm.internal.o.d(strB);
            boolean z16 = this.f145354k.getVisibility() == 0;
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(view4, "live_reserve_gzh_profile");
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(view4, 8, 25653);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(view4, 32, 25652);
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            Map mapJ = ph5.c1.j(new oh5.l("finder_username", strB), new oh5.l("live_notice_id", djVar.f397382g), new oh5.l("show_type", 0));
            ((p7) ((d5) bv4.n0.c(d5.class))).getClass();
            ((kq1.a) vVar).Xd(view4, ph5.c1.l(mapJ, v52.i3.f378507a.a()));
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(view4, new t(z16));
        }
        View view5 = this.f145348e;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view5, arrayList3.toArray(), "com/tencent/mm/plugin/profile/ui/tab/ContactBizHeaderLiveNoticeLogic", "initDisplayView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/plugin/profile/ui/tab/ContactBizHeaderLiveNoticeLogic", "initDisplayView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = this.f145349f;
        TextPaint paint = textView != null ? textView.getPaint() : null;
        if (paint != null) {
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
        }
        TextPaint paint2 = textView != null ? textView.getPaint() : null;
        if (paint2 != null) {
            paint2.setStrokeWidth(0.8f);
        }
        TextView textView2 = this.f145353j;
        TextPaint paint3 = textView2 != null ? textView2.getPaint() : null;
        if (paint3 != null) {
            paint3.setStyle(Paint.Style.FILL_AND_STROKE);
        }
        TextPaint paint4 = textView2 != null ? textView2.getPaint() : null;
        if (paint4 != null) {
            paint4.setStrokeWidth(0.8f);
        }
        kotlin.jvm.internal.o.d(this.f145357n);
        long j16 = r10.f397379d * 1000;
        bv4.m mVarC = bv4.n0.c(d5.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        String strR = md2.j4.r(md2.j4.f304079a, j16, Boolean.FALSE, true, false, 8, null);
        com.tencent.mm.sdk.platformtools.m2.j("ContactBizHeaderLiveNoticeLogic", "noticeTimeStr = " + strR, null);
        textView.setText(this.f145356m.getResources().getString(R.string.csf, strR));
        dj djVar2 = this.f145357n;
        kotlin.jvm.internal.o.d(djVar2);
        boolean zK0 = x8.K0(djVar2.f397381f);
        ProfileLiveNotifyTextLayout profileLiveNotifyTextLayout = this.f145351h;
        if (zK0) {
            profileLiveNotifyTextLayout.setVisibility(8);
            androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
            View view6 = this.f145350g;
            kotlin.jvm.internal.o.e(view6, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            ConstraintLayout constraintLayout = (ConstraintLayout) view6;
            cVar.c(constraintLayout);
            cVar.d(R.id.ca_, 4, 0, 4);
            cVar.a(constraintLayout);
            constraintLayout.setConstraintSet(null);
        } else {
            dj djVar3 = this.f145357n;
            kotlin.jvm.internal.o.d(djVar3);
            String introduction = djVar3.f397381f;
            kotlin.jvm.internal.o.f(introduction, "introduction");
            profileLiveNotifyTextLayout.getClass();
            MMNeat7extView mMNeat7extView = profileLiveNotifyTextLayout.f145455f;
            mMNeat7extView.b(introduction);
            profileLiveNotifyTextLayout.f145456g.b(introduction);
            int i16 = ((NeatLayout) mMNeat7extView.i(is4.a.B(profileLiveNotifyTextLayout.getContext()) - is4.a.b(profileLiveNotifyTextLayout.getContext(), ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS), Integer.MAX_VALUE)).L;
            View view7 = profileLiveNotifyTextLayout.f145453d;
            if (i16 <= 1) {
                profileLiveNotifyTextLayout.b(view7, mMNeat7extView);
            } else {
                profileLiveNotifyTextLayout.b(view7, mMNeat7extView, profileLiveNotifyTextLayout.f145457h);
            }
        }
        l6.b(view4, 0.5f);
        String strB2 = yy0.j1.b(this.f145345b.f400842s.f403217d);
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        com.tencent.mm.plugin.finder.feed.model.j1 j1Var = com.tencent.mm.plugin.finder.feed.model.j1.f102216a;
        kotlin.jvm.internal.o.d(strB2);
        dj djVar4 = this.f145357n;
        String str = djVar4 != null ? djVar4.f397382g : null;
        if (str == null) {
            str = "";
        }
        rv1 rv1VarE = j1Var.e(strB2, str);
        c0Var.f292771d = rv1VarE != null && rv1VarE.getInteger(1) == 0;
        com.tencent.mm.sdk.platformtools.m2.j("ContactBizHeaderLiveNoticeLogic", "init btn, status = " + c0Var.f292771d, null);
        c(c0Var.f292771d);
        view4.setOnClickListener(new s(c0Var, this));
        LinkedList linkedList = this.f145345b.f400844u;
        if (linkedList == null || linkedList.size() <= 1) {
            View view8 = this.f145355l;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view8, arrayList4.toArray(), "com/tencent/mm/plugin/profile/ui/tab/ContactBizHeaderLiveNoticeLogic", "initMore", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/plugin/profile/ui/tab/ContactBizHeaderLiveNoticeLogic", "initMore", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            com.tencent.mm.sdk.platformtools.m2.j("ContactBizHeaderLiveNoticeLogic", "no more notice!", null);
            return;
        }
        View view9 = this.f145355l;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(0);
        Collections.reverse(arrayList5);
        ie0.a.d(view9, arrayList5.toArray(), "com/tencent/mm/plugin/profile/ui/tab/ContactBizHeaderLiveNoticeLogic", "initMore", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view9.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view9, "com/tencent/mm/plugin/profile/ui/tab/ContactBizHeaderLiveNoticeLogic", "initMore", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        String strB3 = yy0.j1.b(this.f145345b.f400842s.f403217d);
        d5 d5Var = (d5) bv4.n0.c(d5.class);
        MMActivity mMActivity = this.f145344a;
        al2 al2Var = new al2();
        kotlin.jvm.internal.o.d(strB3);
        this.f145359p = ((p7) d5Var).ma(strB3, mMActivity, false, al2Var, 102);
        this.f145355l.setOnClickListener(new o(this, strB3));
        za zaVar = this.f145359p;
        kotlin.jvm.internal.o.d(zaVar);
        ((com.tencent.mm.plugin.finder.profile.widget.b4) zaVar).f117651x = new p(this, strB3);
    }

    public final void e(hk hkVar) {
        if (hkVar == null) {
            this.f145357n = null;
            com.tencent.mm.sdk.platformtools.m2.j("ContactBizHeaderLiveNoticeLogic", "update: profileInfo empty!", null);
            return;
        }
        this.f145345b = hkVar;
        LinkedList<dj> LiveInfo = hkVar.f400844u;
        if (LiveInfo.size() <= 0) {
            this.f145357n = null;
            com.tencent.mm.sdk.platformtools.m2.j("ContactBizHeaderLiveNoticeLogic", "update: liveNoticeInfo empty!", null);
            return;
        }
        this.f145357n = (dj) LiveInfo.getFirst();
        String strB = yy0.j1.b(hkVar.f400842s.f403217d);
        kotlin.jvm.internal.o.f(LiveInfo, "LiveInfo");
        for (dj djVar : LiveInfo) {
            s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
            kotlin.jvm.internal.o.d(strB);
            String notice_id = djVar.f397382g;
            kotlin.jvm.internal.o.f(notice_id, "notice_id");
            ((v4) x0Var).getClass();
            rv1 rv1VarIa = ((f12.a1) ((qa) bv4.n0.c(qa.class))).Ia(strB, notice_id);
            if (rv1VarIa == null) {
                rv1VarIa = new rv1();
            }
            rv1VarIa.set(0, Integer.valueOf(djVar.f397379d));
            rv1VarIa.set(1, Integer.valueOf(djVar.f397380e));
            rv1VarIa.set(3, djVar.f397381f);
            rv1VarIa.set(4, djVar.f397382g);
            com.tencent.mm.sdk.platformtools.m2.j("ContactBizHeaderLiveNoticeLogic", "local cache status has been set " + rv1VarIa.getInteger(1) + '!', null);
            com.tencent.mm.plugin.finder.feed.model.j1 j1Var = com.tencent.mm.plugin.finder.feed.model.j1.f102216a;
            String notice_id2 = djVar.f397382g;
            kotlin.jvm.internal.o.f(notice_id2, "notice_id");
            j1Var.a(strB, notice_id2, rv1VarIa);
        }
    }
}
