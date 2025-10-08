package o62;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextPaint;
import android.view.View;
import android.widget.TextView;
import bv4.n0;
import c75.s0;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.xb;
import com.tencent.mm.plugin.finder.live.view.LiveNeat7extView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.MMPAGView;
import dz0.pa;
import i62.l0;
import i62.m0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import md2.j4;
import md2.k4;
import nt0.w1;
import oh5.f0;
import qb2.fd;
import qb2.id;
import qb2.nc;
import tw4.u7;
import ud2.c1;
import wq4.al2;
import wq4.kg1;
import wq4.xa1;
import wq4.yb1;
import zd2.b2;

/* loaded from: classes3.dex */
public final class u {

    /* renamed from: a */
    public static final u f316865a = new u();

    /* renamed from: b */
    public static final oh5.g f316866b = oh5.h.a(k.f316835d);

    /* renamed from: c */
    public static final oh5.g f316867c = oh5.h.a(t.f316864d);

    /* renamed from: d */
    public static final oh5.g f316868d = oh5.h.a(j.f316834d);

    /* renamed from: e */
    public static final oh5.g f316869e = oh5.h.a(s.f316863d);

    /* renamed from: f */
    public static final oh5.g f316870f;

    /* renamed from: g */
    public static final int f316871g;

    /* renamed from: h */
    public static final oh5.g f316872h;

    /* renamed from: i */
    public static final oh5.g f316873i;

    static {
        oh5.g gVarA = oh5.h.a(h.f316832d);
        f316870f = gVarA;
        f316871g = ((Number) ((oh5.n) gVarA).getValue()).intValue();
        f316872h = oh5.h.a(f.f316830d);
        f316873i = oh5.h.a(i.f316833d);
    }

    public static final boolean a(u uVar, Context context, yd2.c cVar) {
        uVar.getClass();
        return (kotlin.jvm.internal.o.b(cVar.c(), w1.s()) || kotlin.jvm.internal.o.b(cVar.c(), np2.c.e(context)) || kotlin.jvm.internal.o.b(cVar.c(), w1.l())) ? false : true;
    }

    public final void b(Context context, tb2.e buContext, yd2.c msg) throws Resources.NotFoundException {
        xd2.q qVar;
        xd2.q qVar2;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(msg, "msg");
        al2 al2Var = new al2();
        nc ncVar = nc.f334681a;
        xd2.n nVar = nc.D;
        al2Var.set(7, Integer.valueOf((nVar == null || (qVar2 = nVar.f422707c) == null) ? 0 : qVar2.f422755k));
        xd2.n nVar2 = nc.D;
        al2Var.set(5, Integer.valueOf((nVar2 == null || (qVar = nVar2.f422707c) == null) ? 0 : qVar.f422755k));
        l0 l0Var = m0.f267338w;
        long jE = msg.e();
        String strA = msg.a();
        kg1 kg1Var = new kg1();
        int i16 = xb5.v.f422314a;
        kg1Var.set(0, 1);
        kg1Var.set(1, strA);
        xa1 xa1Var = new xa1();
        xa1Var.set(3, Long.valueOf(jE));
        xa1Var.set(1, 20008);
        yb1 yb1Var = new yb1();
        yb1Var.set(0, kg1Var);
        xa1Var.set(4, com.tencent.mm.protobuf.g.b(yb1Var.toByteArray()));
        xa1Var.set(2, j4.f304079a.m());
        new m0(xa1Var, buContext, al2Var, null).j();
        String string = context.getResources().getString(R.string.daj);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        u7.f(context, string, l.f316836a);
    }

    public final String c(String usernameTag, String content) {
        kotlin.jvm.internal.o.g(usernameTag, "usernameTag");
        kotlin.jvm.internal.o.g(content, "content");
        String str = " " + usernameTag + content;
        kotlin.jvm.internal.o.f(str, "toString(...)");
        return str;
    }

    public final boolean d(String tag, tb2.e buContext, yd2.c msg) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(msg, "msg");
        boolean zA = e.f316820a.a(msg);
        if (!zA) {
            m2.e(tag, "dislike failed,msg " + msg.h() + " seq:" + msg.e() + ",canLike:" + zA, null);
            return false;
        }
        ld2.t tVar = ld2.t.f297797a;
        xa1 xa1Var = msg.f434884e;
        int i16 = msg.f434885f;
        int i17 = xb5.u.f422313a;
        xa1 xa1VarB = tVar.b(xa1Var, i16, 2);
        k4.f304092a.M2(tag, "boxCommentLikeTrack dislike msg seq:" + msg.e() + ",likeCount:" + msg.f434885f);
        if (xa1VarB != null) {
            ((zd2.e0) buContext.a(zd2.e0.class)).F3(tag, xa1VarB);
            return true;
        }
        m2.s(tag, "dislike failed, boxId is null", null);
        return false;
    }

    public final int e() {
        return ((Number) ((oh5.n) f316866b).getValue()).intValue();
    }

    public final String f(Context context, TextPaint paint, yd2.c feed) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(paint, "paint");
        kotlin.jvm.internal.o.g(feed, "feed");
        ld2.t tVar = ld2.t.f297797a;
        String strA = feed.a();
        String strC = feed.c();
        String strB = feed.b();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        String strE = tVar.e(strA, strC, strB, false);
        Resources resources = context.getResources();
        bv4.m mVarC = n0.c(pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        String string = resources.getString(R.string.gc8, pa.Ub((pa) mVarC, context, paint, strE, 0, 8, null));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    public final void g(Context context, String username) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(username, "username");
        Intent intent = new Intent();
        intent.putExtra("Contact_User", username);
        oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
    }

    public final boolean h(String tag, tb2.e buContext, yd2.c msg) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(msg, "msg");
        boolean zA = e.f316820a.a(msg);
        if (!zA) {
            m2.e(tag, "like failed,msg " + msg.h() + " seq:" + msg.e() + ",canLike:" + zA, null);
            return false;
        }
        ld2.t tVar = ld2.t.f297797a;
        xa1 xa1Var = msg.f434884e;
        int i16 = msg.f434885f;
        int i17 = xb5.u.f422313a;
        xa1 xa1VarB = tVar.b(xa1Var, i16, 1);
        k4 k4Var = k4.f304092a;
        StringBuilder sb6 = new StringBuilder("boxCommentLikeTrack like msg seq:");
        sb6.append(msg.e());
        sb6.append(",localClientMsgId:");
        String string = msg.f434884e.getString(14);
        if (string == null) {
            string = "";
        }
        sb6.append(string);
        sb6.append(",likeCount:");
        sb6.append(msg.f434885f);
        k4Var.M2(tag, sb6.toString());
        if (xa1VarB != null) {
            ((zd2.e0) buContext.a(zd2.e0.class)).F3(tag, xa1VarB);
            return true;
        }
        m2.s(tag, "like failed, boxId is null", null);
        return false;
    }

    public final void i(LiveNeat7extView contentTv, String username, int i16, int i17, int i18, com.tencent.mm.pluginsdk.ui.span.d0 userMessage) throws Exception {
        f0 f0Var;
        kotlin.jvm.internal.o.g(contentTv, "contentTv");
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(userMessage, "userMessage");
        ((com.tencent.mm.feature.avatar.w) ((rt.z) n0.c(rt.z.class))).getClass();
        com.tencent.mm.pluginsdk.ui.z zVar = new com.tencent.mm.pluginsdk.ui.z(username);
        zVar.setCallback(contentTv);
        zVar.setBounds(0, 0, i18, i18);
        int i19 = ud2.m.f372304e;
        ud2.l lVar = new ud2.l(null, 0, 0, 7, null);
        lVar.f372299a = zVar;
        lVar.f372301c = c1.f372194a.j();
        BitmapDrawable bitmapDrawable = lVar.f372299a;
        ud2.m mVar = bitmapDrawable != null ? new ud2.m(bitmapDrawable) : null;
        if (mVar != null) {
            mVar.f372305d = lVar;
        }
        if (mVar != null) {
            userMessage.b(mVar, i16, i17, 33);
            contentTv.setInvalidateVerifyTag(username);
            contentTv.b(userMessage);
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("FinderLiveGroupCommentHelper", "loadWxAvatar err create drawable fail!", null);
        }
    }

    public final boolean j(s0 holder, yd2.c item, int i16, int i17, boolean z16, List list) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        boolean z17 = false;
        if (!(list == null || list.isEmpty())) {
            for (Object obj : list) {
                if (obj instanceof Integer) {
                    if (kotlin.jvm.internal.o.b(obj, 101)) {
                        f316865a.r(holder, item, (Integer) obj);
                    } else if (kotlin.jvm.internal.o.b(obj, 102)) {
                    }
                    z17 = true;
                }
            }
        }
        return z17;
    }

    public final void k(x0 x0Var, fd msg, View view, tb2.e buContext, Context context) {
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(context, "context");
        b2 b2Var = (b2) buContext.a(b2.class);
        String strE = msg.e();
        if (strE == null) {
            strE = "";
        }
        b2Var.T3(new oh5.l(strE, 1));
        l(x0Var, msg, view, buContext, context, true);
    }

    public final void l(x0 x0Var, fd msg, View view, tb2.e buContext, Context context, boolean z16) {
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(context, "context");
        if (!(msg instanceof id)) {
            m2.j("FinderLiveGroupCommentHelper", "processCommentLikeAction seq:" + msg.l() + " localClientMsgId:" + msg.e(), null);
            return;
        }
        id idVar = (id) msg;
        boolean zN = idVar.n();
        ld2.t tVar = ld2.t.f297797a;
        if (!zN) {
            if (!z16) {
                tVar.j(msg, true, buContext, context);
                return;
            }
            View viewFindViewById = view.findViewById(R.id.c7g);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            t(x0Var, viewFindViewById, new n(msg, buContext, context));
            return;
        }
        tVar.j(msg, false, buContext, context);
        boolean zN2 = idVar.n();
        int iQ = idVar.q();
        k4.f304092a.M2("FinderLiveGroupCommentHelper", "live CommentLikeTrack: setLike isLike:" + zN2 + ",likeCnt:" + iQ);
        View viewFindViewById2 = view.findViewById(R.id.c7g);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        m(viewFindViewById2, zN2, iQ, null);
    }

    public final void m(View likeRoot, boolean z16, int i16, Integer num) {
        kotlin.jvm.internal.o.g(likeRoot, "likeRoot");
        View viewFindViewById = likeRoot.findViewById(R.id.c7d);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        WeImageView weImageView = (WeImageView) viewFindViewById;
        View viewFindViewById2 = likeRoot.findViewById(R.id.c7f);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        MMPAGView mMPAGView = (MMPAGView) viewFindViewById2;
        View viewFindViewById3 = likeRoot.findViewById(R.id.c7e);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById3;
        textView.setText(i16 <= 0 ? "" : String.valueOf(i16));
        int i17 = zd2.e0.f443729v;
        int i18 = 4;
        if (i16 <= i17) {
            if (i17 > 1) {
                k4 k4Var = k4.f304092a;
                Context context = likeRoot.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                k4Var.e3(context, "(DEBUG)\u8d5e\u6570\u8fbe\u5230" + zd2.e0.f443729v + "\u4e2a\u624d\u5c55\u793a");
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(likeRoot, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/comment/BoxCommentHelper", "processLikeInternal", "(Landroid/view/View;ZILjava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            likeRoot.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(likeRoot, "com/tencent/mm/plugin/finder/live/comment/BoxCommentHelper", "processLikeInternal", "(Landroid/view/View;ZILjava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (i16 > 0) {
            if (z16) {
                textView.setTextColor(likeRoot.getContext().getResources().getColor(R.color.oc));
                weImageView.setIconColor(likeRoot.getContext().getResources().getColor(R.color.oc));
            } else {
                textView.setTextColor(likeRoot.getContext().getResources().getColor(R.color.BW_100_Alpha_0_5));
                weImageView.setIconColor(likeRoot.getContext().getResources().getColor(R.color.BW_100_Alpha_0_5));
            }
            if (!mMPAGView.f()) {
                weImageView.setVisibility(0);
                mMPAGView.setVisibility(8);
            } else if (num == null) {
                mMPAGView.n();
            }
            i18 = 0;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i18));
        Collections.reverse(arrayList2);
        ie0.a.d(likeRoot, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/comment/BoxCommentHelper", "processLikeInternal", "(Landroid/view/View;ZILjava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        likeRoot.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(likeRoot, "com/tencent/mm/plugin/finder/live/comment/BoxCommentHelper", "processLikeInternal", "(Landroid/view/View;ZILjava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final boolean n(od2.b2 holder, fd msg, List list) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(msg, "msg");
        boolean z16 = false;
        if (!(list == null || list.isEmpty())) {
            for (Object obj : list) {
                if ((obj instanceof Integer) && kotlin.jvm.internal.o.b(obj, 1)) {
                    id idVar = msg instanceof id ? (id) msg : null;
                    if (idVar != null) {
                        f316865a.s(holder, idVar, (Integer) obj);
                    }
                    z16 = true;
                }
            }
        }
        return z16;
    }

    public final void o(String tag, s0 holder, boolean z16, yd2.c msg, View view) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(view, "view");
        if (holder.l().getTag() instanceof xb) {
            view.setOnClickListener(new o(tag, msg, holder, z16));
        }
    }

    public final void p(String tag, s0 holder, yd2.c msg) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(msg, "msg");
        View viewN = holder.n(R.id.c7g);
        kotlin.jvm.internal.o.f(viewN, "getView(...)");
        if (holder.l().getTag() instanceof xb) {
            viewN.setOnClickListener(new q(holder, msg, tag, viewN));
        }
    }

    public final void q(MMNeat7extView contentTv) {
        kotlin.jvm.internal.o.g(contentTv, "contentTv");
        contentTv.setMaxWidth(contentTv.getContext().getResources().getConfiguration().orientation == 2 ? ((Number) ((oh5.n) f316872h).getValue()).intValue() : ((Number) ((oh5.n) f316873i).getValue()).intValue());
    }

    public final void r(s0 holder, yd2.c item, Integer num) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        boolean z16 = item.f434886g;
        int i16 = item.f434885f;
        k4.f304092a.M2("FinderLiveGroupCommentHelper", "boxCommentLikeTrack content:" + item.j() + " seq:" + item.e() + " setBoxLike isLike:" + z16 + ",likeCnt:" + i16 + ",textHeight:0");
        View viewN = holder.n(R.id.c7g);
        kotlin.jvm.internal.o.f(viewN, "getView(...)");
        m(viewN, z16, i16, num);
    }

    public final void s(od2.b2 holder, id msg, Integer num) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(msg, "msg");
        boolean zN = msg.n();
        int iQ = msg.q();
        k4.f304092a.M2("FinderLiveGroupCommentHelper", "live CommentLikeTrack: setLike isLike:" + zN + ",likeCnt:" + iQ);
        m(holder.f318005h, zN, iQ, num);
    }

    public final void t(x0 x0Var, View likeRoot, di5.a postLikeCallback) {
        kotlin.jvm.internal.o.g(likeRoot, "likeRoot");
        kotlin.jvm.internal.o.g(postLikeCallback, "postLikeCallback");
        View viewFindViewById = likeRoot.findViewById(R.id.c7d);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        WeImageView weImageView = (WeImageView) viewFindViewById;
        View viewFindViewById2 = likeRoot.findViewById(R.id.c7f);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        MMPAGView mMPAGView = (MMPAGView) viewFindViewById2;
        View viewFindViewById3 = likeRoot.findViewById(R.id.c7e);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById3;
        if (x0Var == null) {
            m2.j("FinderLiveGroupCommentHelper", "showLikeAnimAndPostLike scope is null", null);
        }
        if (x0Var != null) {
            o0 o0Var = p1.f293214a;
            kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.internal.b0.f293133a, null, new r(likeRoot, weImageView, mMPAGView, textView, postLikeCallback, null), 2, null);
        }
    }
}
