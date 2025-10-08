package cm2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.w2;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.FinderCollapsibleTextView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.kj;
import dz0.pa;
import ia0.f1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import nt0.x1;
import qp4.m1;

/* loaded from: classes2.dex */
public final class k extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.uniComments.d f25178e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f25179f;

    /* renamed from: g, reason: collision with root package name */
    public final int f25180g;

    public k(com.tencent.mm.plugin.finder.uniComments.d presenter, boolean z16) {
        kotlin.jvm.internal.o.g(presenter, "presenter");
        this.f25178e = presenter;
        this.f25179f = z16;
        this.f25180g = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.f36534de);
    }

    @Override // c75.r
    public int e() {
        return R.layout.f43955w;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Exception {
        Integer num;
        int i18;
        List data;
        Object text;
        String strI0;
        fm2.d item = (fm2.d) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        holder.f20435i = item;
        TextView textView = (TextView) holder.n(R.id.kbf);
        Context context = holder.f20431e;
        textView.setTextColor(context.getResources().getColor(R.color.FG_1));
        textView.setOnClickListener(null);
        holder.n(R.id.a_4).setOnClickListener(null);
        holder.s(R.id.f41557gf3, 8);
        holder.s(R.id.f42694l23, 8);
        CharSequence charSequenceF = m1.f(context, item.f231773d.D0().getCreatetime() * 1000, true);
        holder.q(R.id.f40501c85, charSequenceF);
        item.f231773d.K0();
        item.f231773d.G0();
        item.f231773d.j();
        ImageView imageView = (ImageView) holder.n(R.id.a_4);
        String strK0 = item.f231773d.K0();
        imageView.setImageResource(R.drawable.bhm);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(imageView, strK0);
        imageView.setOnClickListener(new c(holder, strK0, this));
        qt1.r rVar = (qt1.r) bv4.n0.c(qt1.r.class);
        Context context2 = a3.f181960a;
        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
        textView.setText(((f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).da(textView, strK0, ((nt1.b) rVar).da(context2, x1.c(strK0)), s44.c.CONVERSATION_LIST, is4.a.h(context, R.dimen.f36708ia)));
        textView.setOnClickListener(new d(holder, strK0, this));
        View viewN = holder.n(R.id.ehq);
        if (viewN != null) {
            item.f231773d.getClass();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/uniComments/storge/TextStatusFeedComment;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/uniComments/storge/TextStatusFeedComment;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        textView.setTextColor(context.getResources().getColor(R.color.f36137vo));
        Object obj = "";
        com.tencent.mm.plugin.finder.uniComments.d dVar = this.f25178e;
        if (z16) {
            num = 8;
        } else {
            FinderCollapsibleTextView finderCollapsibleTextView = (FinderCollapsibleTextView) holder.n(R.id.f42925lz4);
            Object obj2 = holder.f20435i;
            kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.uniComments.storge.TextStatusFeedComment");
            finderCollapsibleTextView.setCollapse(((fm2.d) obj2).f231777h);
            FinderCollapsibleTextView finderCollapsibleTextView2 = (FinderCollapsibleTextView) holder.n(R.id.c6d);
            Object obj3 = holder.f20435i;
            kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.uniComments.storge.TextStatusFeedComment");
            finderCollapsibleTextView2.setCollapse(((fm2.d) obj3).f231776g);
            FinderCollapsibleTextView finderCollapsibleTextView3 = (FinderCollapsibleTextView) holder.n(R.id.c6d);
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            String strJ = item.f231773d.j();
            ((w90.e) xVar).getClass();
            finderCollapsibleTextView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strJ));
            StringBuilder sb6 = new StringBuilder("onBindViewHolder replyCommentId:");
            sb6.append(item.f231773d.D0().getReplyCommentId());
            sb6.append(", content:");
            String reply_content = item.f231773d.D0().getReply_content();
            if (reply_content == null) {
                reply_content = "";
            }
            sb6.append(reply_content);
            sb6.append(", nickname:");
            sb6.append(item.f231773d.I0());
            m2.j("MicroMsg.TextStatus.TextStatusFeedCommentConvert", sb6.toString(), null);
            FinderCollapsibleTextView finderCollapsibleTextView4 = (FinderCollapsibleTextView) holder.n(R.id.f42925lz4);
            if (item.f231773d.D0().getReplyCommentId() == 0 || !this.f25179f) {
                num = 8;
                holder.s(R.id.lz5, 8);
                finderCollapsibleTextView4.setText("");
            } else {
                holder.s(R.id.lz5, 0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (((com.tencent.mm.plugin.finder.uniComments.o0) dVar).f122553n == 2) {
                    bv4.m mVarC = bv4.n0.c(pa.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    pa paVar = (pa) mVarC;
                    String reply_username = item.f231773d.D0().getReply_username();
                    strI0 = pa.q4(paVar, reply_username == null ? "" : reply_username, item.f231773d.I0(), false, 4, null);
                } else {
                    strI0 = item.f231773d.I0();
                }
                TextPaint paint = finderCollapsibleTextView4.getContentTextView().getPaint();
                kotlin.jvm.internal.o.f(paint, "getPaint(...)");
                a20 a20Var = a20.f118939a;
                num = 8;
                String strE = j42.a1.e(paint, strI0, j42.s.a(context, a20Var.R0()), j42.s.a(context, a20Var.R0() + 1));
                ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
                spannableStringBuilder.append((CharSequence) com.tencent.mm.pluginsdk.ui.span.a0.i(context, strE));
                spannableStringBuilder.append((CharSequence) context.getString(R.string.cpa));
                x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                String reply_content2 = item.f231773d.D0().getReply_content();
                if (reply_content2 == null) {
                    reply_content2 = "";
                }
                ((w90.e) xVar2).getClass();
                spannableStringBuilder.append((CharSequence) com.tencent.mm.pluginsdk.ui.span.a0.i(context, reply_content2));
                finderCollapsibleTextView4.setText(spannableStringBuilder);
            }
        }
        if (item.f231773d.field_state == -1) {
            holder.s(R.id.c6y, 0);
            holder.s(R.id.c6z, 0);
            if (item.f231773d.field_failedFlag == 1) {
                holder.p(R.id.c6z, R.string.cpe);
                holder.n(R.id.f40483c70).setOnClickListener(null);
            } else {
                holder.p(R.id.c6z, R.string.cv8);
                holder.n(R.id.f40483c70).setOnClickListener(e.f25148d);
            }
        } else {
            holder.s(R.id.c6y, 8);
            holder.s(R.id.c6z, 8);
        }
        if ((item.f231773d.D0().getDisplayFlag() & 1) != 0) {
            holder.s(R.id.i1d, 0);
            i18 = 8;
        } else {
            i18 = 8;
            holder.s(R.id.i1d, 8);
        }
        holder.s(R.id.dz8, i18);
        m2.j("MicroMsg.TextStatus.TextStatusFeedCommentConvert", "maskView gone " + i16 + ", blink " + item.f231778i + ", hasBlink " + item.f231779m, null);
        if (item.f231778i && !item.f231779m) {
            m2.j("MicroMsg.TextStatus.TextStatusFeedCommentConvert", "begin blink animation " + i16, null);
            item.f231779m = true;
            View viewN2 = holder.n(R.id.dz8);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/uniComments/storge/TextStatusFeedComment;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/uniComments/storge/TextStatusFeedComment;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList3);
            ie0.a.d(viewN2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/uniComments/storge/TextStatusFeedComment;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewN2.setAlpha(((Float) arrayList3.get(0)).floatValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/uniComments/storge/TextStatusFeedComment;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewN2.animate().alpha(0.0f).setDuration(1000L).setListener(new f(viewN2, i16)).start();
        }
        View viewN3 = holder.n(R.id.c7p);
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        Integer num2 = num;
        arrayList4.add(num2);
        Collections.reverse(arrayList4);
        ie0.a.d(viewN3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/uniComments/storge/TextStatusFeedComment;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN3.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/uniComments/storge/TextStatusFeedComment;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewN4 = holder.n(R.id.dz_);
        int iE0 = item.f231773d.E0();
        View viewN5 = holder.n(R.id.mvg);
        String string = context.getString(R.string.jzg, w2.g(2, iE0));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        boolean zC = ((com.tencent.mm.plugin.finder.uniComments.o0) dVar).c(item, true);
        if (iE0 <= 0 || !zC) {
            if (zC) {
                boolean z17 = item.f231775f;
                if (viewN4 != null) {
                    viewN4.setBackground(z17 ? viewN4.getResources().getDrawable(R.drawable.b69) : viewN4.getResources().getDrawable(R.drawable.b6_));
                }
            } else {
                n(viewN4, item.f231775f);
            }
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(num2);
            Collections.reverse(arrayList5);
            ie0.a.d(viewN5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/uniComments/storge/TextStatusFeedComment;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewN5, "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/uniComments/storge/TextStatusFeedComment;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(viewN5, arrayList6.toArray(), "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/uniComments/storge/TextStatusFeedComment;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN5.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewN5, "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/uniComments/storge/TextStatusFeedComment;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((TextView) viewN5.findViewById(R.id.mvi)).setText(string);
            View viewFindViewById = viewN5.findViewById(R.id.mvf);
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(0);
            Collections.reverse(arrayList7);
            ie0.a.d(viewFindViewById, arrayList7.toArray(), "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/uniComments/storge/TextStatusFeedComment;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/uniComments/storge/TextStatusFeedComment;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById2 = viewN5.findViewById(R.id.mvh);
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(num2);
            Collections.reverse(arrayList8);
            ie0.a.d(viewFindViewById2, arrayList8.toArray(), "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/uniComments/storge/TextStatusFeedComment;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/uniComments/storge/TextStatusFeedComment;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN5.setOnClickListener(new g(viewFindViewById, viewFindViewById2, this, item));
            n(viewN4, item.f231775f);
        }
        textView.setContentDescription(item.f231773d.G0());
        ViewGroup viewGroup = (ViewGroup) holder.n(R.id.dz_);
        if (viewGroup != null) {
            viewGroup.setTag(R.id.e79, "");
            viewGroup.setTag(R.id.e5n, charSequenceF);
            FinderCollapsibleTextView finderCollapsibleTextView5 = (FinderCollapsibleTextView) holder.n(R.id.c6d);
            if (finderCollapsibleTextView5 != null && (text = finderCollapsibleTextView5.getText()) != null) {
                obj = text;
            }
            viewGroup.setTag(R.id.e5l, obj);
            viewGroup.setTag(R.id.e5w, Boolean.FALSE);
            viewGroup.setTag(R.id.f40975e61, 0);
        }
        View viewN6 = holder.n(R.id.dfg);
        if (dVar != null && (data = ((com.tencent.mm.plugin.finder.uniComments.o0) dVar).d(context).getData()) != null) {
            StringBuilder sb7 = new StringBuilder("onBindViewHolder: position\uff1a");
            sb7.append(i16);
            sb7.append(" size - 1:");
            sb7.append(data.size() - 1);
            sb7.append(' ');
            sb7.append(viewN6 != null ? Integer.valueOf(viewN6.getVisibility()) : null);
            sb7.append("item.showEmptyFooterView:");
            sb7.append(item.f231774e);
            sb7.append(' ');
            m2.j("MicroMsg.TextStatus.TextStatusFeedCommentConvert", sb7.toString(), null);
            if (data.size() - 1 != i16) {
                if (viewN6 != null) {
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.add(num2);
                    Collections.reverse(arrayList9);
                    ie0.a.d(viewN6, arrayList9.toArray(), "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/uniComments/storge/TextStatusFeedComment;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN6.setVisibility(((Integer) arrayList9.get(0)).intValue());
                    ie0.a.f(viewN6, "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/uniComments/storge/TextStatusFeedComment;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else if (data.size() - 1 == i16) {
                if (item.f231774e) {
                    ViewGroup.LayoutParams layoutParams = viewN6.getLayoutParams();
                    layoutParams.height = this.f25180g;
                    viewN6.setLayoutParams(layoutParams);
                    ArrayList arrayList10 = new ArrayList();
                    arrayList10.add(0);
                    Collections.reverse(arrayList10);
                    ie0.a.d(viewN6, arrayList10.toArray(), "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/uniComments/storge/TextStatusFeedComment;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN6.setVisibility(((Integer) arrayList10.get(0)).intValue());
                    ie0.a.f(viewN6, "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/uniComments/storge/TextStatusFeedComment;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                } else {
                    if (viewN6 != null && viewN6.getVisibility() == 0) {
                        kotlin.jvm.internal.o.d(viewN6);
                        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(viewN6.getHeight(), 0);
                        valueAnimatorOfInt.setDuration(150L);
                        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
                        valueAnimatorOfInt.addUpdateListener(new a(viewN6));
                        valueAnimatorOfInt.addListener(new b(viewN6));
                        valueAnimatorOfInt.start();
                    } else if (viewN6 != null) {
                        ArrayList arrayList11 = new ArrayList();
                        arrayList11.add(num2);
                        Collections.reverse(arrayList11);
                        ie0.a.d(viewN6, arrayList11.toArray(), "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/uniComments/storge/TextStatusFeedComment;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewN6.setVisibility(((Integer) arrayList11.get(0)).intValue());
                        ie0.a.f(viewN6, "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/uniComments/storge/TextStatusFeedComment;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                }
            }
        }
        if (item.f231775f) {
            ArrayList arrayList12 = new ArrayList();
            arrayList12.add(Float.valueOf(0.15f));
            Collections.reverse(arrayList12);
            ie0.a.d(viewN4, arrayList12.toArray(), "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/uniComments/storge/TextStatusFeedComment;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewN4.setAlpha(((Float) arrayList12.get(0)).floatValue());
            ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/uniComments/storge/TextStatusFeedComment;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            return;
        }
        ArrayList arrayList13 = new ArrayList();
        arrayList13.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList13);
        ie0.a.d(viewN4, arrayList13.toArray(), "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/uniComments/storge/TextStatusFeedComment;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewN4.setAlpha(((Float) arrayList13.get(0)).floatValue());
        ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/uniComments/storge/TextStatusFeedComment;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) throws Exception {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        View viewN = holder.n(R.id.nfg);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentConvert", "onCreateViewHolder", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentConvert", "onCreateViewHolder", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewN2 = holder.n(R.id.dz_);
        kj kjVar = new kj(viewN2);
        viewN2.setTouchDelegate(kjVar);
        Context context = holder.f20431e;
        int iF = is4.a.f(context, R.dimen.f36506cn);
        View viewN3 = holder.n(R.id.c7p);
        if (viewN3 != null) {
            viewN3.post(new h(viewN3, iF, kjVar));
        }
        FinderCollapsibleTextView finderCollapsibleTextView = (FinderCollapsibleTextView) holder.n(R.id.f42925lz4);
        finderCollapsibleTextView.setLimitLine(2);
        finderCollapsibleTextView.setCollapse(true);
        finderCollapsibleTextView.e(false, true);
        finderCollapsibleTextView.setOnCollapse(new i(holder));
        finderCollapsibleTextView.setTextColor(context.getResources().getColor(R.color.BW_0_Alpha_0_3));
        FinderCollapsibleTextView finderCollapsibleTextView2 = (FinderCollapsibleTextView) holder.n(R.id.c6d);
        finderCollapsibleTextView2.setLimitLine(4);
        finderCollapsibleTextView2.setCollapse(true);
        finderCollapsibleTextView2.e(false, true);
        finderCollapsibleTextView2.setOnCollapse(new j(holder));
    }

    public final void n(View view, boolean z16) {
        if (view != null) {
            view.setBackground(z16 ? view.getResources().getDrawable(R.drawable.b6a) : view.getResources().getDrawable(R.drawable.b6b));
        }
    }
}
