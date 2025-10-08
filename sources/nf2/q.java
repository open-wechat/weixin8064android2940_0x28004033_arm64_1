package nf2;

import ah0.v;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import b32.s1;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.view.RingProgressView;
import j42.s;
import java.util.ArrayList;
import java.util.Collections;
import nt0.w1;
import oe2.o1;
import oe2.p1;
import oe2.w;
import x90.x;

/* loaded from: classes2.dex */
public abstract class q extends c75.r implements lf2.f, com.tencent.mm.plugin.finder.member.convert.d {

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.member.question.c f310876e;

    /* renamed from: f, reason: collision with root package name */
    public final AppCompatActivity f310877f;

    /* renamed from: g, reason: collision with root package name */
    public final String f310878g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f310879h;

    /* renamed from: i, reason: collision with root package name */
    public final int f310880i;

    /* renamed from: m, reason: collision with root package name */
    public final int f310881m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f310882n;

    /* renamed from: o, reason: collision with root package name */
    public final int f310883o;

    /* renamed from: p, reason: collision with root package name */
    public final int f310884p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f310885q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f310886r;

    /* renamed from: s, reason: collision with root package name */
    public ValueAnimator f310887s;

    /* renamed from: t, reason: collision with root package name */
    public final ViewOutlineProvider f310888t;

    public q(com.tencent.mm.plugin.finder.member.question.c cVar, AppCompatActivity appCompatActivity, String authorFinderUsername, boolean z16, int i16) {
        kotlin.jvm.internal.o.g(authorFinderUsername, "authorFinderUsername");
        this.f310876e = cVar;
        this.f310877f = appCompatActivity;
        this.f310878g = authorFinderUsername;
        this.f310879h = z16;
        this.f310880i = i16;
        this.f310881m = a3.a(R.color.Link_100);
        this.f310882n = oh5.h.a(m.f310870d);
        this.f310883o = a3.f181964e.getDimensionPixelSize(R.dimen.f36550dv);
        this.f310884p = a3.f181964e.getDimensionPixelSize(R.dimen.f36462bl);
        this.f310885q = oh5.h.a(new a(this));
        this.f310886r = oh5.h.a(new o(this));
        oh5.h.a(new p(this));
        this.f310888t = new c();
    }

    public static final void n(q qVar, BaseFinderFeed baseFinderFeed, s0 s0Var, long j16) {
        boolean z16;
        qVar.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        if (z16) {
            return;
        }
        b bVar = new b(baseFinderFeed, s0Var, qVar);
        com.tencent.mm.plugin.finder.member.question.c cVar = qVar.f310876e;
        if (cVar != null) {
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            cVar.e(context, cVar.c2(), baseFinderFeed, qVar.f310878g, 0L, bVar, 11);
        }
    }

    @Override // c75.r
    public int e() {
        return R.layout.f44905dc4;
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x05e3  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x05e8  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x05ef  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x062e  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x066a  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0762  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x07b2  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x080f  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x085a  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0925  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0960  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0967  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0984  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0987  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0998  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x099b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e8  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r41, c75.c r42, int r43, int r44, boolean r45, java.util.List r46) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2502
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nf2.q.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    public final void o(Context context, BaseFinderFeed item, int i16, int i17) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(item, "item");
        if (item.getFeedObject().isPostFailed() || !item.getFeedObject().isPostFinish()) {
            return;
        }
        if (i17 == 1) {
            Intent intent = new Intent();
            s1 contact = item.getContact();
            intent.putExtra("finder_username", contact != null ? contact.O0() : null);
            fz.e(jz.f126821y1, context, intent, item.getFeedObject().getId(), null, 0, i16, false, 0, 192, null);
            ((j0) n0.c(j0.class)).pe(context, intent);
            return;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("Avatar", item.n());
        intent2.putExtra("Nickname", item.getFeedObject().getNickName());
        intent2.putExtra("FeedId", item.getFeedObject().getId());
        intent2.putExtra("memberProviderUsername", this.f310878g);
        intent2.putExtra("showInteraction", true);
        FinderContact contact2 = item.getFeedObject().getFeedObject().getContact();
        intent2.putExtra("V5UserName", contact2 != null ? contact2.getUsername() : null);
        bv4.m mVarC = n0.c(j0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        j0.Gh((j0) mVarC, context, item.getFeedObject().getUserName(), intent2, 11, null, 16, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x025c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void p(com.tencent.mm.plugin.finder.model.BaseFinderFeed r25, c75.s0 r26) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 734
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nf2.q.p(com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.s0):void");
    }

    public final void q(BaseFinderFeed baseFinderFeed, s0 s0Var) {
        RingProgressView ringProgressView = (RingProgressView) s0Var.n(R.id.r86);
        View viewN = s0Var.n(R.id.f42271r85);
        View viewN2 = s0Var.n(R.id.f42261r81);
        TextView textView = (TextView) s0Var.n(R.id.f42695q01);
        if (baseFinderFeed.getFeedObject().isPostFailed()) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewN2, arrayList.toArray(), "com/tencent/mm/plugin/finder/member/view/MemberCommonConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/member/view/MemberCommonConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/member/view/MemberCommonConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/member/view/MemberCommonConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView.setVisibility(8);
            return;
        }
        if (baseFinderFeed.getFeedObject().isPostFinish()) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewN2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/member/view/MemberCommonConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/member/view/MemberCommonConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewN, arrayList4.toArray(), "com/tencent/mm/plugin/finder/member/view/MemberCommonConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/member/view/MemberCommonConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList5 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        ie0.a.d(viewN2, arrayList5.toArray(), "com/tencent/mm/plugin/finder/member/view/MemberCommonConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN2.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/member/view/MemberCommonConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(0);
        Collections.reverse(arrayList6);
        ie0.a.d(viewN, arrayList6.toArray(), "com/tencent/mm/plugin/finder/member/view/MemberCommonConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/member/view/MemberCommonConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        textView.setVisibility(8);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(ringProgressView.getProgress(), baseFinderFeed.getFeedObject().getPostInfo().getInteger(4));
        this.f310887s = valueAnimatorOfInt;
        kotlin.jvm.internal.o.d(valueAnimatorOfInt);
        valueAnimatorOfInt.addUpdateListener(new h(ringProgressView));
        ValueAnimator valueAnimator = this.f310887s;
        kotlin.jvm.internal.o.d(valueAnimator);
        ValueAnimator duration = valueAnimator.setDuration(400L);
        if (duration != null) {
            duration.start();
        }
    }

    public final void r(BaseFinderFeed baseFinderFeed, s0 s0Var) {
        TextView textView = (TextView) s0Var.n(R.id.f42693q00);
        ImageView imageView = (ImageView) s0Var.n(R.id.pzu);
        s1 contact = baseFinderFeed.getContact();
        int i16 = d3.L3(contact != null ? contact.O0() : null) ? 1 : 2;
        if (i16 == 1) {
            View viewN = s0Var.n(R.id.pzz);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/member/view/MemberCommonConvert", "refreshPosterContact", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/member/view/MemberCommonConvert", "refreshPosterContact", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View viewN2 = s0Var.n(R.id.pzz);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/member/view/MemberCommonConvert", "refreshPosterContact", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/member/view/MemberCommonConvert", "refreshPosterContact", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        imageView.setOnClickListener(new i(this, s0Var, baseFinderFeed, i16));
        textView.setOnClickListener(new j(this, s0Var, baseFinderFeed, i16));
        oj.o0(textView.getPaint(), 0.8f);
        s1 contact2 = baseFinderFeed.getContact();
        if (kotlin.jvm.internal.o.b(contact2 != null ? contact2.O0() : null, this.f310878g)) {
            View viewN3 = s0Var.n(R.id.pzy);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewN3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/member/view/MemberCommonConvert", "refreshPosterContact", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/member/view/MemberCommonConvert", "refreshPosterContact", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewN4 = s0Var.n(R.id.pzz);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewN4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/member/view/MemberCommonConvert", "refreshPosterContact", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/member/view/MemberCommonConvert", "refreshPosterContact", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View viewN5 = s0Var.n(R.id.pzy);
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(viewN5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/member/view/MemberCommonConvert", "refreshPosterContact", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewN5, "com/tencent/mm/plugin/finder/member/view/MemberCommonConvert", "refreshPosterContact", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        boolean zIsPostFailed = baseFinderFeed.getFeedObject().isPostFailed();
        p1 p1Var = p1.f319052a;
        if (!zIsPostFailed && baseFinderFeed.getFeedObject().isPostFinish()) {
            String strN = baseFinderFeed.n();
            if (i16 == 1) {
                p1Var.a().c(new w(strN, null, 2, null), imageView, p1Var.h(o1.f319029h));
            } else {
                p1Var.l().c(new w(strN, f40.X), imageView, p1Var.h(o1.f319033o));
            }
            textView.setText(baseFinderFeed.getFeedObject().getNickNameSpan());
            return;
        }
        Context context = s0Var.f20431e;
        if (i16 == 2) {
            x05.a.a(imageView, w1.s());
        } else {
            b32.g gVar = b32.h.f11556a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            s1 s1VarB = gVar.b(np2.c.e(context));
            p1Var.a().c(new w(s1VarB != null ? s1VarB.getAvatarUrl() : "", null, 2, null), imageView, p1Var.h(o1.f319029h));
        }
        x xVar = (x) n0.c(x.class);
        String strC = s.c(context, i16);
        ((w90.e) xVar).getClass();
        textView.setText(a0.i(context, strC));
    }

    public abstract void s(BaseFinderFeed baseFinderFeed, s0 s0Var);

    /* JADX WARN: Removed duplicated region for block: B:69:0x0292  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void t(com.tencent.mm.plugin.finder.model.BaseFinderFeed r19, c75.s0 r20) {
        /*
            Method dump skipped, instructions count: 757
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nf2.q.t(com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.s0):void");
    }

    public final void u(Context context, BaseFinderFeed feed, s0 holder) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        m2.j("MemberCommonConvert.kt", "showAction id=%s", v.t(feed.getFeedObject().getId()));
        i1 i1Var = new i1(context, 1, true);
        com.tencent.mm.plugin.finder.member.question.c cVar = this.f310876e;
        i1Var.f198461i = cVar != null ? cVar.Y(feed, i1Var) : null;
        i1Var.f198469q = cVar != null ? cVar.q0(feed, holder) : null;
        i1Var.u();
    }

    public final void v(BaseFinderFeed baseFinderFeed, s0 s0Var, TextView textView, View view, int i16) {
        int size = baseFinderFeed.getFeedObject().getFeedObject().getCommentList().size();
        int i17 = this.f310883o;
        if (i16 > size) {
            if (baseFinderFeed.getFeedObject().isQAFeed()) {
                textView.setText(s0Var.f20431e.getString(R.string.lvx, Integer.valueOf(i16)));
            } else {
                textView.setText(s0Var.f20431e.getString(R.string.m9l, Integer.valueOf(i16)));
            }
            textView.setVisibility(0);
            if (baseFinderFeed.getFeedObject().getFeedObject().getCommentList().isEmpty()) {
                textView.setPadding(textView.getPaddingLeft(), i17, textView.getPaddingRight(), textView.getPaddingBottom());
            } else {
                textView.setPadding(textView.getPaddingLeft(), 0, textView.getPaddingRight(), textView.getPaddingBottom());
            }
            view.setPadding(textView.getPaddingLeft(), textView.getPaddingLeft(), textView.getPaddingRight(), this.f310884p);
        } else {
            view.setPadding(textView.getPaddingLeft(), textView.getPaddingLeft(), textView.getPaddingRight(), i17);
            textView.setVisibility(8);
        }
        textView.setOnClickListener(new n(this, baseFinderFeed, s0Var));
    }
}
