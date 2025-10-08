package u32;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.n6;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.view.FinderCollapsibleTextView;
import com.tencent.mm.plugin.finder.view.FinderEmojiView;
import com.tencent.mm.plugin.finder.view.FinderInterceptFrameLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.RingProgressView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import oe2.p3;
import oe2.r4;
import oe2.z3;
import pp2.f5;
import r53.i3;
import t42.j7;
import wq4.al2;
import wq4.c30;
import wq4.e30;
import wq4.f30;
import wq4.z20;

/* loaded from: classes2.dex */
public final class w2 extends k0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(CommentDrawerContract.NPresenter presenter, long j16) {
        super(presenter, j16);
        kotlin.jvm.internal.o.g(presenter, "presenter");
    }

    public static final void A(w2 w2Var, c75.s0 s0Var, long j16, long j17, e30 e30Var, ViewGroup viewGroup, View view, View view2, View view3, boolean z16) {
        w2Var.getClass();
        ah0.v.V(new m1(z16, viewGroup, view2, view3, view, w2Var, s0Var, j16, j17, e30Var));
    }

    public final void B(View view, float f16, float f17) {
        view.clearAnimation();
        view.setTranslationX(f17);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert", "animateViewMove", "(Landroid/view/View;FF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert", "animateViewMove", "(Landroid/view/View;FF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.animate().translationX(0.0f).alpha(1.0f).setDuration(300L).setListener(new k1(view)).start();
    }

    public final void C(c75.s0 s0Var, sf2.y0 y0Var) {
        CommentDrawerContract.NPresenter nPresenter = this.f369371e;
        boolean zJ = nPresenter.j();
        boolean zQ = nPresenter.q();
        View viewN = s0Var.n(R.id.tew);
        WeImageView weImageView = (WeImageView) s0Var.n(R.id.f43060tu0);
        if (!zJ || !y0Var.f355659d.h1()) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert", "setStar", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;ZZLcom/tencent/mm/plugin/finder/model/FinderFeedComment;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert", "setStar", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;ZZLcom/tencent/mm/plugin/finder/model/FinderFeedComment;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else if (zQ) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert", "setStar", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;ZZLcom/tencent/mm/plugin/finder/model/FinderFeedComment;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert", "setStar", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;ZZLcom/tencent/mm/plugin/finder/model/FinderFeedComment;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if ((y0Var.f355659d.D0().getExtFlag() & 2) != 0) {
                kotlin.jvm.internal.o.d(weImageView);
                K(true, weImageView);
            } else {
                kotlin.jvm.internal.o.d(weImageView);
                K(false, weImageView);
            }
        } else {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewN, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert", "setStar", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;ZZLcom/tencent/mm/plugin/finder/model/FinderFeedComment;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert", "setStar", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;ZZLcom/tencent/mm/plugin/finder/model/FinderFeedComment;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        s0Var.n(R.id.tew).setOnClickListener(new o1(y0Var, this, s0Var));
    }

    public final void D(View view, String str, sf2.y0 y0Var, boolean z16) {
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert", "initTipsLayout", "(Landroid/view/View;Ljava/lang/String;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert", "initTipsLayout", "(Landroid/view/View;Ljava/lang/String;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((TextView) view.findViewById(R.id.mvi)).setText(str);
        View viewFindViewById = view.findViewById(R.id.mvf);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert", "initTipsLayout", "(Landroid/view/View;Ljava/lang/String;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert", "initTipsLayout", "(Landroid/view/View;Ljava/lang/String;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = view.findViewById(R.id.mvh);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert", "initTipsLayout", "(Landroid/view/View;Ljava/lang/String;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert", "initTipsLayout", "(Landroid/view/View;Ljava/lang/String;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setOnClickListener(new p1(viewFindViewById, viewFindViewById2, this, y0Var, z16));
    }

    public final void E(c75.s0 s0Var, long j16, long j17, e30 e30Var, boolean z16) {
        ImageView imageView;
        int i16;
        String string;
        ViewGroup viewGroup = (ViewGroup) s0Var.n(R.id.smu);
        View viewN = s0Var.n(R.id.t_7);
        View viewN2 = s0Var.n(R.id.t9u);
        View viewN3 = s0Var.n(R.id.t9v);
        ImageView imageView2 = (ImageView) s0Var.n(R.id.c7_);
        if (z16) {
            viewGroup.setVisibility(0);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            imageView = imageView2;
            i16 = 0;
            ie0.a.d(viewN2, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert", "loadCommentImage", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;JJLcom/tencent/mm/protocal/protobuf/CommentImageInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert", "loadCommentImage", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;JJLcom/tencent/mm/protocal/protobuf/CommentImageInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert", "loadCommentImage", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;JJLcom/tencent/mm/protocal/protobuf/CommentImageInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert", "loadCommentImage", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;JJLcom/tencent/mm/protocal/protobuf/CommentImageInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewN, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert", "loadCommentImage", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;JJLcom/tencent/mm/protocal/protobuf/CommentImageInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert", "loadCommentImage", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;JJLcom/tencent/mm/protocal/protobuf/CommentImageInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            imageView = imageView2;
            i16 = 0;
        }
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        kotlin.jvm.internal.g0 g0Var = new kotlin.jvm.internal.g0();
        g0Var.f292780d = 1L;
        String string2 = e30Var.getString(7);
        if (((string2 == null || string2.length() == 0) ? 1 : i16) != 0) {
            h0Var.f292782d = e30Var.getString(i16);
            string = e30Var.getString(1);
            g0Var.f292780d = 0L;
        } else {
            h0Var.f292782d = e30Var.getString(7);
            string = e30Var.getString(8);
        }
        String str = string;
        if (((Boolean) a20.f118939a.B().p()).booleanValue()) {
            h0Var.f292782d = "failedTest:" + ((String) h0Var.f292782d);
        }
        StringBuilder sb6 = new StringBuilder("loadCommentImage ");
        sb6.append((String) h0Var.f292782d);
        sb6.append(str == null ? "" : str);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentConvert", sb6.toString(), null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        oe2.m1 m1Var = new oe2.m1((ij0.e) ((oh5.n) ((p3) ((r4) d05.u.f207372a.e(f5.class).c(r4.class))).H).getValue());
        ((f5) bv4.n0.c(f5.class)).getClass();
        StringBuilder sb7 = new StringBuilder();
        sb7.append((String) h0Var.f292782d);
        sb7.append(str != null ? str : "");
        gj0.c cVarA = m1Var.a(new z3(sb7.toString(), f40.f119622f));
        q1 q1Var = new q1(this, s0Var, j16, j17, e30Var, viewGroup, viewN, viewN2, viewN3);
        cVarA.getClass();
        cVarA.f247285d = q1Var;
        cVarA.f247291j = new r1(this, s0Var, j16, j17, e30Var, viewGroup, viewN, viewN2, viewN3, jCurrentTimeMillis, h0Var, str, g0Var);
        cVarA.f247290i = new s1(this, s0Var, j16, j17, e30Var, viewGroup, viewN, viewN2, viewN3);
        kotlin.jvm.internal.o.d(imageView);
        cVarA.b(imageView, z16);
    }

    public final void F(c75.s0 s0Var, sf2.y0 y0Var, CommentDrawerContract.NPresenter nPresenter) {
        String md52;
        ViewGroup viewGroup = (ViewGroup) s0Var.n(R.id.smp);
        FinderEmojiView finderEmojiView = (FinderEmojiView) s0Var.n(R.id.smm);
        if (y0Var.f355659d.F0() != 1 || y0Var.f355670r == null) {
            finderEmojiView.setOnClickListener(null);
            finderEmojiView.setOnLongClickListener(null);
            viewGroup.setVisibility(8);
            finderEmojiView.setEmojiInfo(null);
            finderEmojiView.setStatusListener(null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("setCommentEmoji ");
        IEmojiInfo iEmojiInfo = y0Var.f355670r;
        sb6.append(iEmojiInfo != null ? iEmojiInfo.getMd5() : null);
        sb6.append(' ');
        sb6.append(finderEmojiView);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentConvert", sb6.toString(), null);
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(finderEmojiView, "comment_big_sticker");
        boolean z16 = false;
        aVar.xd(finderEmojiView, 40, 1, false);
        oh5.l[] lVarArr = new oh5.l[6];
        lVarArr[0] = new oh5.l("feed_id", ah0.v.t(y0Var.f355659d.field_feedId));
        lVarArr[1] = new oh5.l("comment_id", ah0.v.t(y0Var.f355659d.y0()));
        IEmojiInfo iEmojiInfo2 = y0Var.f355670r;
        lVarArr[2] = new oh5.l("pid", iEmojiInfo2 != null ? iEmojiInfo2.getGroupId() : null);
        IEmojiInfo iEmojiInfo3 = y0Var.f355670r;
        lVarArr[3] = new oh5.l("emoticon_activityid", iEmojiInfo3 != null ? iEmojiInfo3.Q() : null);
        IEmojiInfo iEmojiInfo4 = y0Var.f355670r;
        lVarArr[4] = new oh5.l("emoticon_designerid", iEmojiInfo4 != null ? iEmojiInfo4.j1() : null);
        IEmojiInfo iEmojiInfo5 = y0Var.f355670r;
        lVarArr[5] = new oh5.l("emoticon_md5", iEmojiInfo5 != null ? iEmojiInfo5.getMd5() : null);
        aVar.Xd(finderEmojiView, ph5.c1.j(lVarArr));
        viewGroup.setVisibility(0);
        if (((Boolean) a20.f118939a.B().p()).booleanValue()) {
            IEmojiInfo iEmojiInfo6 = y0Var.f355670r;
            if (iEmojiInfo6 != null && (md52 = iEmojiInfo6.getMd5()) != null && !wk5.i0.w(md52, "failedTest", false)) {
                z16 = true;
            }
            if (z16) {
                n6 n6Var = (n6) bv4.n0.c(n6.class);
                StringBuilder sb7 = new StringBuilder("failedTest:");
                IEmojiInfo iEmojiInfo7 = y0Var.f355670r;
                sb7.append(iEmojiInfo7 != null ? iEmojiInfo7.getMd5() : null);
                y0Var.f355670r = ((com.tencent.mm.feature.emoji.l2) n6Var).fa(sb7.toString(), null);
            }
        }
        IEmojiInfo emojiInfo = finderEmojiView.getEmojiInfo();
        String md53 = emojiInfo != null ? emojiInfo.getMd5() : null;
        IEmojiInfo iEmojiInfo8 = y0Var.f355670r;
        if (!kotlin.jvm.internal.o.b(md53, iEmojiInfo8 != null ? iEmojiInfo8.getMd5() : null) || (finderEmojiView.getStatusListener() == null && finderEmojiView.getStatus() != 1)) {
            finderEmojiView.setEmojiInfo(y0Var.f355670r);
            finderEmojiView.requestLayout();
        }
        ViewGroup viewGroup2 = (ViewGroup) s0Var.n(R.id.smq);
        View viewN = s0Var.n(R.id.ddp);
        View viewN2 = s0Var.n(R.id.stb);
        View viewN3 = s0Var.n(R.id.stc);
        finderEmojiView.setDownloadListener(new e2(y0Var));
        finderEmojiView.setStatusListener(new f2(y0Var, viewGroup2, viewN, viewN2, viewN3));
        if (((Boolean) ((o32.g) ((oh5.n) a20.f119324za).getValue()).p()).booleanValue()) {
            finderEmojiView.setOnClickListener(new g2(y0Var, finderEmojiView, s0Var));
        }
        finderEmojiView.setOnLongClickListener(new k2(y0Var, finderEmojiView, s0Var, nPresenter));
    }

    public final void G(c75.s0 s0Var, sf2.y0 y0Var, Object obj, CommentDrawerContract.NPresenter nPresenter) throws Resources.NotFoundException {
        e30 e30Var;
        LinkedList list;
        ViewGroup viewGroup = (ViewGroup) s0Var.n(R.id.smt);
        if (viewGroup == null) {
            return;
        }
        ImageView imageView = (ImageView) s0Var.n(R.id.c7_);
        z20 z20VarE0 = y0Var.f355659d.E0();
        e30 e30Var2 = (z20VarE0 == null || (list = z20VarE0.getList(1)) == null) ? null : (e30) ph5.n0.X(list);
        if (y0Var.f355659d.r1() || y0Var.f355659d.F0() != 2 || e30Var2 == null) {
            viewGroup.setOnClickListener(null);
            viewGroup.setVisibility(8);
            return;
        }
        viewGroup.setVisibility(0);
        viewGroup.setAlpha(1.0f);
        Context context = s0Var.f20431e;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.f36480c0);
        int iMin = Math.min(e30Var2.getInteger(2), e30Var2.getInteger(3));
        float fMax = iMin == 0 ? 1.0f : Math.max(e30Var2.getInteger(2), e30Var2.getInteger(3)) / iMin;
        if (fMax > 1.3333334f) {
            fMax = 1.3333334f;
        }
        if (e30Var2.getInteger(3) > e30Var2.getInteger(2)) {
            viewGroup.getLayoutParams().width = dimensionPixelSize;
            viewGroup.getLayoutParams().height = (int) (dimensionPixelSize * fMax);
        } else {
            viewGroup.getLayoutParams().width = (int) (dimensionPixelSize * fMax);
            viewGroup.getLayoutParams().height = dimensionPixelSize;
        }
        LinkedList linkedListV0 = y0Var.f355659d.V0();
        String string = (linkedListV0 == null || (e30Var = (e30) ph5.n0.X(linkedListV0)) == null) ? null : e30Var.getString(0);
        if (string == null || string.length() == 0) {
            E(s0Var, y0Var.f355659d.y0(), y0Var.f355659d.field_feedId, e30Var2, !kotlin.jvm.internal.o.b(obj, 6));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentConvert", "use localImage", null);
            ((ViewGroup) s0Var.n(R.id.smu)).setVisibility(8);
            oe2.m1 m1Var = new oe2.m1((ij0.e) ((oh5.n) ((p3) ((r4) d05.u.f207372a.e(f5.class).c(r4.class))).H).getValue());
            ((f5) bv4.n0.c(f5.class)).getClass();
            gj0.c cVarD = m1Var.d(new z3(string, f40.f119622f));
            kotlin.jvm.internal.o.d(imageView);
            cVarD.b(imageView, !kotlin.jvm.internal.o.b(obj, 5));
        }
        viewGroup.setOnClickListener(new l2(nPresenter, y0Var));
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(viewGroup, "image_comment");
        aVar.xd(viewGroup, 40, 1, false);
        aVar.Xd(viewGroup, ph5.c1.k(new oh5.l("comment_scene", Integer.valueOf(nPresenter.getCommentScene())), new oh5.l("comment_id", ah0.v.t(y0Var.f355659d.y0())), new oh5.l("finder_tab_context_id", al2VarJ3.getString(2)), new oh5.l("finder_context_id", al2VarJ3.getString(1)), new oh5.l("feed_id", ah0.v.t(y0Var.f355659d.field_feedId))));
        L(s0Var, y0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H(ViewGroup viewGroup, c75.s0 s0Var, sf2.y0 y0Var, Object obj, boolean z16) throws Resources.NotFoundException {
        int i16;
        int i17;
        f30 friend_recommend_list = y0Var.f355659d.D0().getFriend_recommend_list();
        LinkedList list = friend_recommend_list != null ? friend_recommend_list.getList(0) : null;
        int i18 = 8;
        if ((list == null || list.isEmpty()) == true) {
            viewGroup.setVisibility(8);
            viewGroup.setOnClickListener(null);
            return;
        }
        TextView textView = (TextView) s0Var.n(R.id.f41553t70);
        if (textView == null) {
            return;
        }
        int visibility = viewGroup.getVisibility();
        Context context = s0Var.f20431e;
        if (visibility == 8 && kotlin.jvm.internal.o.b(obj, 3)) {
            viewGroup.clearAnimation();
            viewGroup.setAlpha(0.0f);
            viewGroup.setTranslationY(-is4.a.h(context, R.dimen.f36518cz));
            viewGroup.animate().alpha(1.0f).translationY(0.0f).setDuration(300L).setListener(new r2(viewGroup)).start();
        }
        viewGroup.setVisibility(0);
        ArrayList arrayList = new ArrayList();
        g4.w1 w1Var = new g4.w1(viewGroup);
        while (w1Var.hasNext()) {
            View view = (View) w1Var.next();
            if (view instanceof ImageView) {
                arrayList.add(view);
            }
        }
        int i19 = 0;
        int i26 = 0;
        for (Object obj2 : arrayList) {
            int i27 = i19 + 1;
            if (i19 < 0) {
                ph5.c0.p();
                throw null;
            }
            ImageView imageView = (ImageView) obj2;
            if (i19 >= list.size()) {
                ((ImageView) arrayList.get(i19)).setVisibility(i18);
            } else {
                ((ImageView) arrayList.get(i19)).setVisibility(0);
                i26++;
                String string = ((c30) list.get(i19)).getString(0);
                ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).da(imageView, string, true);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentConvert", "[setLikeAvatar] " + i19 + ", " + string, null);
            }
            i19 = i27;
            i18 = 8;
        }
        c30 c30Var = (c30) ph5.n0.i0(list);
        String string2 = c30Var != null ? c30Var.getString(0) : null;
        d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(string2, true);
        p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
        String strS0 = d3VarN.S0();
        ((o53.a) u0Var).getClass();
        String strD = nt0.x1.d(string2, strS0);
        StringBuilder sb6 = new StringBuilder();
        kotlin.jvm.internal.o.d(strD);
        sb6.append(j42.q0.e(strD, 6));
        sb6.append(' ');
        String string3 = sb6.toString();
        TextView textView2 = (TextView) s0Var.n(R.id.t6y);
        if (list.size() == 1) {
            String string4 = textView2.getResources().getString(R.string.d1r);
            kotlin.jvm.internal.o.f(string4, "getString(...)");
            Context context2 = textView2.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            textView2.setText(j42.q0.i(string4, context2, '#', R.raw.icons_outlined_like, R.color.Brand_100, (int) textView2.getTextSize(), (int) textView2.getTextSize()));
            viewGroup.setTag(R.id.svj, textView2.getContext().getString(R.string.ngu));
            i16 = i26;
        } else {
            i16 = i26;
            String strH = com.tencent.mm.plugin.finder.assist.w2.h(list.size());
            String string5 = textView2.getContext().getString(R.string.f47900f10, strH);
            kotlin.jvm.internal.o.f(string5, "getString(...)");
            Context context3 = textView2.getContext();
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            textView2.setText(j42.q0.i(string5, context3, '#', R.raw.icons_outlined_like, R.color.Brand_100, (int) textView2.getTextSize(), (int) textView2.getTextSize()));
            viewGroup.setTag(R.id.svj, textView2.getContext().getString(R.string.nrl, strH));
        }
        pg pgVarA = qg.a(a3.f181960a);
        System.nanoTime();
        boolean z17 = oj.y() || oj.Q() || oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        int i28 = pgVarA.f196354a;
        if (!z17 && i28 > (i17 = pgVarA.f196355b)) {
            i28 = i17;
        }
        int iF = i28 - (y0Var.h() == 2 ? is4.a.f(context, R.dimen.by) : is4.a.f(context, R.dimen.f36466bo));
        float fMeasureText = textView2.getPaint().measureText(textView2.getText().toString());
        float f16 = i16 * is4.a.f(context, R.dimen.f36520d1);
        float f17 = iF;
        if (textView.getPaint().measureText(string3) + fMeasureText + f16 > f17) {
            string3 = j42.q0.e(strD, 3) + ' ';
            if (textView.getPaint().measureText(string3) + fMeasureText + f16 > f17) {
                string3 = "";
            }
        }
        textView.setText(string3);
        viewGroup.setTag(R.id.svk, string3);
        viewGroup.setOnClickListener(new s2(list, s0Var));
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(viewGroup, "friend_recommend_comment");
        aVar.xd(viewGroup, 40, 1, false);
        aVar.Xd(viewGroup, ph5.c1.k(new oh5.l("comment_id", ah0.v.t(y0Var.getItemId())), new oh5.l("feed_id", ah0.v.t(this.f369372f)), new oh5.l("is_my_recommend_comment", Integer.valueOf(z16 ? 1 : 0)), new oh5.l("friend_recommend_cnt", Integer.valueOf(y0Var.f355659d.P0()))));
    }

    public final boolean I(sf2.y0 item, boolean z16, c75.s0 holder, CommentDrawerContract.NPresenter presenter, Object obj) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        jm2.g1 g1Var = jm2.m1.f281150g;
        boolean zJ = jm2.m1.f281151h.j(presenter.i0().field_id, item.f355659d);
        View viewN = holder.n(R.id.teu);
        ViewGroup viewGroup = (ViewGroup) holder.n(R.id.t6z);
        View viewN2 = holder.n(R.id.iht);
        boolean zContains = presenter.p().contains(Long.valueOf(item.getItemId()));
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        boolean zE = j42.s.e(context);
        boolean zG = sf2.g0.g(item, zContains, zJ, z16, false);
        if (!zG || zE) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert", "refreshRecommendLayout", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;ZLcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/presenter/contract/CommentDrawerContract$NPresenter;Ljava/lang/Object;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert", "refreshRecommendLayout", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;ZLcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/presenter/contract/CommentDrawerContract$NPresenter;Ljava/lang/Object;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (!zE || !zG) {
                viewGroup.setVisibility(8);
                return false;
            }
            kotlin.jvm.internal.o.d(viewGroup);
            H(viewGroup, holder, item, obj, zJ);
            return false;
        }
        if (!zContains) {
            presenter.p().add(Long.valueOf(item.getItemId()));
        }
        if (viewN.getVisibility() == 8 && kotlin.jvm.internal.o.b(obj, 2)) {
            kotlin.jvm.internal.o.d(viewN2);
            B(viewN2, 0.0f, viewN2.getWidth());
            B(viewN, 0.0f, viewN2.getWidth());
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert", "refreshRecommendLayout", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;ZLcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/presenter/contract/CommentDrawerContract$NPresenter;Ljava/lang/Object;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert", "refreshRecommendLayout", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;ZLcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/presenter/contract/CommentDrawerContract$NPresenter;Ljava/lang/Object;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        boolean zU = presenter.U();
        int color = zJ ? zU ? context.getResources().getColor(R.color.BW_90, null) : context.getResources().getColor(R.color.Red_100, null) : zU ? context.getResources().getColor(R.color.BW_90, null) : context.getResources().getColor(R.color.BW_0_Alpha_0_5, null);
        if (j42.k.g(presenter.i0().getUserName())) {
            viewN.setPadding(viewN.getPaddingLeft(), viewN.getPaddingTop(), context.getResources().getDimensionPixelOffset(R.dimen.f36462bl), viewN.getPaddingBottom());
        }
        WeImageView weImageView = (WeImageView) holder.n(R.id.f42858lo4);
        TextView textView = (TextView) holder.n(R.id.tr7);
        ViewGroup.LayoutParams layoutParams = weImageView.getLayoutParams();
        if (layoutParams != null) {
            int iH = is4.a.h(a3.f181960a, R.dimen.f36506cn);
            layoutParams.width = iH;
            layoutParams.height = iH;
        }
        weImageView.setIconColor(color);
        weImageView.setImageResource(zJ ? R.raw.icons_filled_like : R.raw.icons_outlined_like);
        textView.setTextColor(color);
        if (zJ) {
            textView.setText(R.string.ngu);
        } else {
            textView.setText(R.string.ngr);
        }
        if (zJ && kotlin.jvm.internal.o.b(obj, 3)) {
            kotlin.jvm.internal.o.d(viewN2);
            B(viewN2, 1.0f, is4.a.h(context, R.dimen.f36550dv));
        }
        viewN.setOnClickListener(new t2(presenter, item, zJ, weImageView));
        viewN.post(new u2(obj, z16, this, holder, viewN));
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(viewN, "recommend_comment_button");
        aVar.xd(viewN, 40, 1, false);
        aVar.Xd(viewN, ph5.c1.k(new oh5.l("comment_id", ah0.v.t(item.getItemId())), new oh5.l("feed_id", ah0.v.t(item.f355659d.field_feedId)), new oh5.l("is_my_like_comment", Integer.valueOf(z16 ? 1 : 0)), new oh5.l("recommend_type", Integer.valueOf(!zJ ? 1 : 0)), new oh5.l("friend_recommend_cnt", Integer.valueOf(item.f355659d.P0()))));
        kotlin.jvm.internal.o.d(viewGroup);
        H(viewGroup, holder, item, obj, zJ);
        return true;
    }

    public final void J(c75.s0 s0Var, sf2.y0 y0Var, int i16, View view, boolean z16, View view2, CharSequence charSequence) {
        CharSequence text;
        s65.a1.h(view, new v2(s0Var, y0Var, z16, i16));
        view2.setTag(R.id.e79, charSequence);
        view2.setTag(R.id.e5n, com.tencent.mm.plugin.finder.assist.w2.k(s0Var.f20431e, y0Var.f355659d.G0() * 1000));
        FinderCollapsibleTextView finderCollapsibleTextView = (FinderCollapsibleTextView) s0Var.n(R.id.c6d);
        if (finderCollapsibleTextView == null || (text = finderCollapsibleTextView.getText()) == null) {
            text = "";
        }
        view2.setTag(R.id.e5l, text);
        if (y0Var.h() == 1) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(s0Var.itemView, "finder_comment_item_view");
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            View view3 = s0Var.itemView;
            oh5.l[] lVarArr = new oh5.l[6];
            lVarArr[0] = new oh5.l("feed_id", ah0.v.t(y0Var.f355659d.field_feedId));
            lVarArr[1] = new oh5.l("comment_id", Long.valueOf(y0Var.f355659d.y0()));
            fz fzVar = jz.f126821y1;
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jz jzVarF = fzVar.f(context);
            lVarArr[2] = new oh5.l("behaviour_session_id", jzVarF != null ? jzVarF.f126833p : null);
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jz jzVarF2 = fzVar.f(context);
            lVarArr[3] = new oh5.l("finder_context_id", jzVarF2 != null ? jzVarF2.f126832o : null);
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jz jzVarF3 = fzVar.f(context);
            lVarArr[4] = new oh5.l("finder_tab_context_id", jzVarF3 != null ? jzVarF3.f126836q : null);
            lVarArr[5] = new oh5.l("finder_username", y0Var.f355659d.e1());
            ((kq1.a) vVar).Xd(view3, ph5.c1.j(lVarArr));
        }
    }

    public final void K(boolean z16, WeImageView weImageView) {
        if (z16) {
            weImageView.s(R.raw.star_filled, R.color.f36036su);
        } else {
            weImageView.s(R.raw.star_regular, R.color.adg);
        }
    }

    public final void L(c75.s0 s0Var, sf2.y0 y0Var) {
        ImageView imageView;
        RingProgressView ringProgressView = (RingProgressView) s0Var.n(R.id.smv);
        if (ringProgressView == null || (imageView = (ImageView) s0Var.n(R.id.c7_)) == null) {
            return;
        }
        if (y0Var.f355659d.field_state != 3) {
            ringProgressView.setVisibility(8);
            imageView.setForeground(null);
        } else {
            ringProgressView.setVisibility(0);
            ringProgressView.setProgress(y0Var.f355659d.f119981p1);
            imageView.setForeground(new ColorDrawable(s0Var.f20431e.getColor(R.color.BW_0_Alpha_0_5)));
        }
    }

    @Override // c75.r
    public int e() {
        return R.layout.bkr;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0955  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0abc  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0ad2  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0b73  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0c26  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0c70  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0ccc  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0d21  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0d28  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0d39  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0d98  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0dce  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0e1c  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0e69  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0e82  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0e88  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0e99  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0e9e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x060a  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r53, c75.c r54, int r55, int r56, boolean r57, java.util.List r58) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 3780
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u32.w2.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) throws Exception {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
        if (i16 == 1) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(holder.n(R.id.a_z), "finder_feed_first_comment_awesome_iv");
        } else {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(holder.n(R.id.a_z), "finder_feed_second_comment_awesome_iv");
        }
        FinderInterceptFrameLayout finderInterceptFrameLayout = (FinderInterceptFrameLayout) holder.n(R.id.rrw);
        if (finderInterceptFrameLayout != null) {
            finderInterceptFrameLayout.setInterceptListener(new b2(this));
        }
        WeImageView weImageView = (WeImageView) holder.n(R.id.f43060tu0);
        if (weImageView != null) {
            Object tag = weImageView.getTag();
            Boolean bool = Boolean.TRUE;
            if (!kotlin.jvm.internal.o.b(tag, bool)) {
                weImageView.setTag(bool);
                weImageView.post(new h12.a(weImageView));
            }
        }
        o(holder);
    }

    @Override // c75.r
    public void l(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        j7 j7Var = (j7) zVar.a((AppCompatActivity) context).a(j7.class);
        j7Var.getClass();
        j7Var.T3(holder);
        h22.g gVar = this.f369373g;
        if (gVar != null) {
            gVar.k();
        }
        this.f369373g = null;
    }
}
