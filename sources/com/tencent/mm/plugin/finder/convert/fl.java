package com.tencent.mm.plugin.finder.convert;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FollowUserEvent;
import com.tencent.mm.plugin.finder.feed.widget.FinderLiveMentionEllipsizeTextView;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wq4.al2;

/* loaded from: classes3.dex */
public abstract class fl extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final int f97791e;

    /* renamed from: f, reason: collision with root package name */
    public final al f97792f;

    public fl(int i16, al data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f97791e = i16;
        this.f97792f = data;
    }

    public static final void n(fl flVar, View view, c75.s0 s0Var, d52.c cVar) {
        String string;
        flVar.getClass();
        b32.s1 s1VarB = b32.h.f11556a.b(cVar.q());
        if (s1VarB != null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMsgConvert", "onClickFollowBtn: " + flVar.getClass() + ", username: " + s1VarB.O0() + ", nickname: " + s1VarB.G0(), "isPrivate: " + j42.r.f(s1VarB));
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            al2 al2VarJ3 = ((jz) ((pp2.k9) zVar.a((AppCompatActivity) context).c(pp2.k9.class))).J3();
            bv4.m mVarC = bv4.n0.c(dz0.pa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            dz0.pa.O8((dz0.pa) mVarC, al2VarJ3, s1VarB.O0(), 1, 0L, false, null, null, 25, 61, null, null, 1656, null);
            Context context2 = s0Var.f20431e;
            tw4.u7.h(context2, context2.getString(R.string.nkq));
            FollowUserEvent followUserEvent = new FollowUserEvent();
            String strO0 = s1VarB.O0();
            dl.yd ydVar = followUserEvent.f51691g;
            ydVar.f214635a = strO0;
            ydVar.f214636b = 4;
            ydVar.f214637c = true;
            followUserEvent.e();
        }
        Context context3 = s0Var.f20431e;
        MMFinderUI mMFinderUI = context3 instanceof MMFinderUI ? (MMFinderUI) context3 : null;
        if (mMFinderUI == null || (string = Integer.valueOf(mMFinderUI.getA()).toString()) == null) {
            string = "";
        }
        com.tencent.mm.plugin.finder.assist.z3 z3Var = com.tencent.mm.plugin.finder.assist.z3.f97244a;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        long jL = cVar.l();
        String strQ = cVar.q();
        String str = strQ != null ? strQ : "";
        lf0.g gVar = new lf0.g();
        gVar.h("feedid", ah0.v.t(jL));
        gVar.h("finder_username", str);
        String string2 = gVar.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        z3Var.b(string, strC, "person_page_message_page_message_focus", string2);
    }

    @Override // c75.r
    public int e() {
        return this.f97791e;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        Class cls;
        int i18;
        ImageView imageView;
        oh5.f0 f0Var;
        SpannableString spannableStringU5;
        ImageView imageView2;
        d52.b item = (d52.b) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        boolean z17 = list == null || list.isEmpty();
        d52.c cVar2 = item.f208196d;
        if (!z17) {
            for (Object obj : list) {
                if (kotlin.jvm.internal.o.b(obj, 2)) {
                    if (!p(holder, item)) {
                        o(holder, cVar2, true);
                    }
                } else if (kotlin.jvm.internal.o.b(obj, 3) && !p(holder, item)) {
                    o(holder, cVar2, false);
                }
            }
            return;
        }
        boolean zT = cVar2.t();
        b32.g1 g1Var = b32.g1.f11555a;
        if (!zT && (imageView2 = (ImageView) holder.n(R.id.e_c)) != null) {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            FinderContact finderContactB = cVar2.b();
            pp2.la.a(g1Var, imageView2, finderContactB != null ? finderContactB.getAuthInfo() : null, 0, 4, null);
        }
        TextView textView = (TextView) holder.n(R.id.ag6);
        if (textView != null) {
            textView.setVisibility(item.f208197e ? 0 : 8);
        }
        Context context = holder.f20431e;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.f36535df);
        View viewN = holder.n(R.id.a_4);
        if (viewN != null) {
            viewN.getLayoutParams().width = dimensionPixelSize;
            viewN.getLayoutParams().height = dimensionPixelSize;
        }
        ImageView imageView3 = (ImageView) holder.n(R.id.f41963i22);
        if (imageView3 != null && (imageView3.getLayoutParams() instanceof LinearLayout.LayoutParams)) {
            ViewGroup.LayoutParams layoutParams = imageView3.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.setMargins(context.getResources().getDimensionPixelOffset(R.dimen.f36546dr), 0, 0, 0);
            }
        }
        TextView textView2 = (TextView) holder.n(R.id.ag6);
        if (textView2 != null) {
            textView2.setTextSize(1, 14.0f);
        }
        zk zkVar = (zk) this;
        d52.c cVar3 = ((d52.d) item).f208196d;
        oe2.w wVar = new oe2.w(cVar3.h(), null, 2, null);
        StringBuilder sb6 = new StringBuilder("FinderLiveMention username ");
        String strQ = cVar3.q();
        boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (strQ == null) {
            strQ = "";
        }
        sb6.append(strQ);
        sb6.append(", nickename ");
        String strK = cVar3.k();
        if (strK == null) {
            strK = "";
        }
        sb6.append(strK);
        sb6.append(", url ");
        String strH = cVar3.h();
        if (strH == null) {
            strH = "";
        }
        sb6.append(strH);
        String string = sb6.toString();
        String str = zkVar.f99405g;
        com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
        com.tencent.mm.sdk.platformtools.m2.j(str, "FinderLiveMention flag " + cVar3.f() + " content " + com.tencent.mm.sdk.platformtools.x8.G1(cVar3.c()) + " id " + cVar3.i() + " time " + cVar3.d(), null);
        ImageView imageView4 = (ImageView) holder.n(R.id.a_4);
        oe2.p1 p1Var = oe2.p1.f319052a;
        if (imageView4 != null) {
            boolean z19 = ((cVar3.f() & 2) == 0 && (cVar3.f() & 1) == 0) ? false : true;
            d05.u uVar = d05.u.f207372a;
            (z19 ? new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) uVar.e(pp2.f5.class).c(oe2.r4.class))).K).getValue()) : new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) uVar.e(pp2.f5.class).c(oe2.r4.class))).L).getValue())).c(wVar, imageView4, p1Var.h(z19 ? oe2.o1.f319029h : oe2.o1.f319033o));
        }
        FinderLiveMentionEllipsizeTextView finderLiveMentionEllipsizeTextView = (FinderLiveMentionEllipsizeTextView) holder.n(R.id.f42362jt2);
        if (finderLiveMentionEllipsizeTextView != null) {
            String strC = cVar3.c();
            if (strC != null) {
                bv4.m mVarC = bv4.n0.c(pp2.w5.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                spannableStringU5 = pp2.w5.u5((pp2.w5) mVarC, strC, (int) finderLiveMentionEllipsizeTextView.getTextSize(), false, null, 0, null, 60, null);
            } else {
                spannableStringU5 = null;
            }
            finderLiveMentionEllipsizeTextView.setText(spannableStringU5);
        }
        ImageView imageView5 = (ImageView) holder.n(R.id.o78);
        if (imageView5 != null) {
            String strR = cVar3.r();
            if (com.tencent.mm.sdk.platformtools.x8.K0(strR)) {
                strR = null;
            }
            if (strR != null) {
                imageView5.setVisibility(0);
                View viewN2 = holder.n(R.id.o48);
                kotlin.jvm.internal.o.f(viewN2, "getView(...)");
                TextView textView3 = (TextView) viewN2;
                textView3.setVisibility(8);
                String strR2 = cVar3.r();
                if (com.tencent.mm.sdk.platformtools.x8.K0(strR2)) {
                    imageView5.setVisibility(8);
                    if (cVar3.j() == 1) {
                        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                        Context context2 = textView3.getContext();
                        String strE = cVar3.e();
                        ((w90.e) xVar).getClass();
                        textView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context2, strE));
                        textView3.setVisibility(0);
                    }
                } else {
                    p1Var.e().c(new oe2.z3(strR2, f40.f119622f), imageView5, p1Var.h(oe2.o1.f319035q));
                    imageView5.setVisibility(0);
                }
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                imageView5.setVisibility(4);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderMsgConvert", "onBindViewHolder: " + getClass().getCanonicalName(), null);
        ImageView imageView6 = (ImageView) holder.n(R.id.a_4);
        if (imageView6 != null) {
            imageView6.setOnClickListener(new bl(item, imageView6));
        }
        if (!p(holder, item)) {
            TextView textView4 = (TextView) holder.n(R.id.kbq);
            if (textView4 != null) {
                com.tencent.mm.ui.sj.a(textView4);
            }
            o(holder, cVar2, false);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMsgConvert", "bind holder: " + holder.hashCode() + ", refreshTime", null);
            View viewN3 = holder.n(R.id.kbq);
            ViewParent parent = viewN3 != null ? viewN3.getParent() : null;
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            String strN = com.tencent.mm.plugin.finder.assist.w2.n(context, cVar2.d() * 1000);
            if (viewGroup == null) {
                kotlin.jvm.internal.o.d(strN);
                r(holder, item, strN);
                cls = pp2.f5.class;
                i18 = R.id.e_c;
            } else {
                kotlin.jvm.internal.o.d(strN);
                q(holder, item, strN, viewGroup);
                cls = pp2.f5.class;
                i18 = R.id.e_c;
                ((Activity) context).findViewById(android.R.id.content).getViewTreeObserver().addOnPreDrawListener(new el(holder, this, item, strN, viewGroup));
            }
            if (!cVar2.t() && (imageView = (ImageView) holder.n(i18)) != null) {
                ((pp2.f5) bv4.n0.c(cls)).getClass();
                FinderContact finderContactB2 = cVar2.b();
                pp2.la.a(g1Var, imageView, finderContactB2 != null ? finderContactB2.getAuthInfo() : null, 0, 4, null);
            }
        }
        super.h(holder, item, i16, i17, z16, list);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    public final void o(c75.s0 s0Var, d52.c cVar, boolean z16) {
        View viewN = s0Var.n(R.id.gaf);
        int i16 = this.f97792f.f97378a;
        if ((i16 != 2 && i16 != 1) || ((Number) a20.f118939a.z0().p()).intValue() == 0) {
            if (viewN == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderLiveMsgConvert", "refreshFollowBtnLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/feed/model/livemention/FinderLiveMention;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderLiveMsgConvert", "refreshFollowBtnLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/feed/model/livemention/FinderLiveMention;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (viewN == null) {
            return;
        }
        if (cVar.t() || !cVar.s()) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMsgConvert", "convert: " + getClass() + ", nickname: " + cVar.k() + ", extFlag: " + cVar.f(), null);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderLiveMsgConvert", "refreshFollowBtnLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/feed/model/livemention/FinderLiveMention;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderLiveMsgConvert", "refreshFollowBtnLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/feed/model/livemention/FinderLiveMention;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        boolean zH = b32.g.h(b32.h.f11556a, cVar.q(), null, false, false, 14, null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMsgConvert", "convert: " + getClass() + ", nickname: " + cVar.k() + ", follow: " + zH + ", force: " + z16, null);
        if (zH || z16) {
            int i17 = z16 ? 4 : 8;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(Integer.valueOf(i17));
            Collections.reverse(arrayList3);
            ie0.a.d(viewN, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderLiveMsgConvert", "refreshFollowBtnLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/feed/model/livemention/FinderLiveMention;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderLiveMsgConvert", "refreshFollowBtnLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/feed/model/livemention/FinderLiveMention;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal4 = je0.c.f279565a;
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(viewN, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderLiveMsgConvert", "refreshFollowBtnLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/feed/model/livemention/FinderLiveMention;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderLiveMsgConvert", "refreshFollowBtnLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/feed/model/livemention/FinderLiveMention;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setOnClickListener(new cl(this, viewN, s0Var, cVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean p(c75.s0 r22, d52.b r23) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.fl.p(c75.s0, d52.b):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void q(c75.s0 r8, d52.b r9, java.lang.String r10, android.view.ViewGroup r11) {
        /*
            r7 = this;
            int r0 = r11.getChildCount()
            r11.getPaddingLeft()
            r11.getPaddingRight()
            r1 = 0
        Lb:
            if (r1 >= r0) goto L8d
            android.view.View r2 = r11.getChildAt(r1)
            boolean r3 = r2 instanceof android.widget.TextView
            if (r3 == 0) goto L3d
            r4 = r2
            android.widget.TextView r4 = (android.widget.TextView) r4
            int r5 = r4.getId()
            r6 = 2131321234(0x7f096192, float:1.8261085E38)
            if (r5 != r6) goto L3d
            android.text.TextPaint r3 = r4.getPaint()
            r3.measureText(r10)
            android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
            boolean r4 = r3 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r4 == 0) goto L32
            android.view.ViewGroup$MarginLayoutParams r3 = (android.view.ViewGroup.MarginLayoutParams) r3
        L32:
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            boolean r3 = r2 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r3 == 0) goto L89
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            goto L89
        L3d:
            if (r3 == 0) goto L6c
            r3 = r2
            android.widget.TextView r3 = (android.widget.TextView) r3
            int r4 = r3.getVisibility()
            if (r4 != 0) goto L89
            android.text.TextPaint r4 = r3.getPaint()
            java.lang.CharSequence r3 = r3.getText()
            java.lang.String r3 = r3.toString()
            r4.measureText(r3)
            android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
            boolean r4 = r3 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r4 == 0) goto L61
            android.view.ViewGroup$MarginLayoutParams r3 = (android.view.ViewGroup.MarginLayoutParams) r3
        L61:
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            boolean r3 = r2 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r3 == 0) goto L89
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            goto L89
        L6c:
            int r3 = r2.getVisibility()
            if (r3 != 0) goto L89
            r2.getMeasuredWidth()
            android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
            boolean r4 = r3 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r4 == 0) goto L7f
            android.view.ViewGroup$MarginLayoutParams r3 = (android.view.ViewGroup.MarginLayoutParams) r3
        L7f:
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            boolean r3 = r2 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r3 == 0) goto L89
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
        L89:
            int r1 = r1 + 1
            goto Lb
        L8d:
            r7.r(r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.fl.q(c75.s0, d52.b, java.lang.String, android.view.ViewGroup):void");
    }

    public final void r(c75.s0 s0Var, d52.b bVar, String str) {
        TextView textView = (TextView) s0Var.n(R.id.o7z);
        if (textView != null) {
            textView.setText(str);
            textView.setVisibility(0);
        }
        TextView textView2 = (TextView) s0Var.n(R.id.f43481o80);
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        d52.d item = (d52.d) bVar;
        kotlin.jvm.internal.o.g(item, "item");
        int iA = s65.x.a(s0Var.f20431e, 12.0f);
        View viewN = s0Var.n(R.id.f42362jt2);
        if (viewN != null) {
            ViewGroup.LayoutParams layoutParams = viewN.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams == null) {
                return;
            }
            marginLayoutParams.leftMargin = iA;
        }
    }
}
