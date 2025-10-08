package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.w26;

/* loaded from: classes2.dex */
public final class vd extends ha0 implements pp2.g6 {

    /* renamed from: e, reason: collision with root package name */
    public final sf2.c f128099e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f128100f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f128101g;

    /* renamed from: h, reason: collision with root package name */
    public h22.g f128102h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vd(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f128099e = sf2.c.f355278g;
        this.f128100f = oh5.h.a(new qd(this));
        this.f128101g = oh5.h.a(rd.f127661d);
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public View B3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        View viewN = holder.n(R.id.fte);
        if (viewN != null) {
            return viewN;
        }
        ViewStub viewStub = (ViewStub) holder.n(R.id.ftf);
        View viewInflate = viewStub != null ? viewStub.inflate() : null;
        if (viewInflate != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedMusicFollowPatUIC", "getContentView", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewInflate.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewInflate, "com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedMusicFollowPatUIC", "getContentView", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return viewInflate;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public sf2.c C3() {
        return this.f128099e;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public void D3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        F3(holder);
        h22.g gVar = this.f128102h;
        if (gVar != null) {
            gVar.k();
        }
        this.f128102h = null;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public boolean I3(c75.s0 holder, boolean z16) {
        List list;
        boolean z17;
        kotlin.jvm.internal.o.g(holder, "holder");
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        if (((Boolean) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.f119117ld).getValue()).p()).booleanValue()) {
            return O3(holder) && B3(holder) != null;
        }
        Object obj = holder.f20435i;
        BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
        if (baseFinderFeed == null || (list = (List) ((y42.i0) ((oh5.n) this.f128101g).getValue()).G3(baseFinderFeed.getItemId()).getValue()) == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            LinkedList<w26> style = ((FinderJumpInfo) obj2).getStyle();
            kotlin.jvm.internal.o.f(style, "getStyle(...)");
            if (style.isEmpty()) {
                z17 = false;
            } else {
                for (w26 w26Var : style) {
                    kotlin.jvm.internal.o.d(w26Var);
                    if (Q3(w26Var)) {
                        z17 = true;
                        break;
                    }
                }
                z17 = false;
            }
            if (z17) {
                arrayList.add(obj2);
            }
        }
        return B3(holder) != null && (arrayList.isEmpty() ^ true) && com.tencent.mm.plugin.finder.assist.s1.f97055a.a(((FinderJumpInfo) ph5.n0.V(arrayList)).getBusiness_type(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0074 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[LOOP:0: B:12:0x0039->B:35:?, LOOP_END, SYNTHETIC] */
    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void L3(c75.s0 r7) {
        /*
            r6 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.o.g(r7, r0)
            r0 = 1
            r6.M3(r0, r7)
            r6.E3(r7)
            java.lang.Object r7 = r7.f20435i
            boolean r1 = r7 instanceof com.tencent.mm.plugin.finder.model.BaseFinderFeed
            r2 = 0
            if (r1 == 0) goto L16
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r7 = (com.tencent.mm.plugin.finder.model.BaseFinderFeed) r7
            goto L17
        L16:
            r7 = r2
        L17:
            if (r7 != 0) goto L1a
            return
        L1a:
            oh5.g r1 = r6.f128101g
            oh5.n r1 = (oh5.n) r1
            java.lang.Object r1 = r1.getValue()
            y42.i0 r1 = (y42.i0) r1
            long r3 = r7.getItemId()
            androidx.lifecycle.j0 r1 = r1.G3(r3)
            java.lang.Object r1 = r1.getValue()
            java.util.List r1 = (java.util.List) r1
            if (r1 != 0) goto L35
            return
        L35:
            java.util.Iterator r1 = r1.iterator()
        L39:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L75
            java.lang.Object r3 = r1.next()
            r4 = r3
            com.tencent.mm.protocal.protobuf.FinderJumpInfo r4 = (com.tencent.mm.protocal.protobuf.FinderJumpInfo) r4
            java.util.LinkedList r4 = r4.getStyle()
            java.lang.String r5 = "getStyle(...)"
            kotlin.jvm.internal.o.f(r4, r5)
            boolean r5 = r4.isEmpty()
            if (r5 == 0) goto L56
            goto L71
        L56:
            java.util.Iterator r4 = r4.iterator()
        L5a:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L71
            java.lang.Object r5 = r4.next()
            wq4.w26 r5 = (wq4.w26) r5
            kotlin.jvm.internal.o.d(r5)
            boolean r5 = r6.Q3(r5)
            if (r5 == 0) goto L5a
            r4 = r0
            goto L72
        L71:
            r4 = 0
        L72:
            if (r4 == 0) goto L39
            r2 = r3
        L75:
            com.tencent.mm.protocal.protobuf.FinderJumpInfo r2 = (com.tencent.mm.protocal.protobuf.FinderJumpInfo) r2
            if (r2 != 0) goto L7a
            return
        L7a:
            com.tencent.mm.plugin.finder.assist.s1 r0 = com.tencent.mm.plugin.finder.assist.s1.f97055a
            int r1 = r2.getBusiness_type()
            long r2 = r7.getItemId()
            r0.d(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.vd.L3(c75.s0):void");
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public void N3(c75.s0 holder) {
        y42.l0 l0VarP3;
        Object next;
        wq4.y20 y20Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        super.N3(holder);
        E3(holder);
        Object obj = holder.f20435i;
        BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
        if (baseFinderFeed == null || (l0VarP3 = P3(baseFinderFeed)) == null) {
            return;
        }
        FinderJumpInfo finderJumpInfo = l0VarP3.f429607a;
        LinkedList<w26> style = finderJumpInfo.getStyle();
        kotlin.jvm.internal.o.f(style, "getStyle(...)");
        Iterator<T> it = style.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            w26 w26Var = (w26) next;
            kotlin.jvm.internal.o.d(w26Var);
            if (Q3(w26Var)) {
                break;
            }
        }
        w26 w26Var2 = (w26) next;
        if (w26Var2 == null || (y20Var = (wq4.y20) w26Var2.getCustom(31)) == null) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("notify: show, biz_type=");
        sb6.append(finderJumpInfo.getBusiness_type());
        sb6.append(", wording=");
        boolean z16 = true;
        sb6.append(y20Var.getString(1));
        sb6.append(", desc=");
        sb6.append(y20Var.getString(2));
        sb6.append(", feedId=");
        sb6.append(ah0.v.t(baseFinderFeed.getItemId()));
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedMusicFollowPatUIC", sb6.toString(), null);
        View viewB3 = B3(holder);
        if (viewB3 == null) {
            return;
        }
        TextView textView = (TextView) viewB3.findViewById(R.id.k0v);
        if (textView != null) {
            textView.setText(y20Var.getString(1));
        }
        TextView textView2 = (TextView) viewB3.findViewById(R.id.jzt);
        if (textView2 != null) {
            String string = y20Var.getString(2);
            if (string != null && string.length() != 0) {
                z16 = false;
            }
            if (z16) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(y20Var.getString(2));
            }
        }
        TextView textView3 = (TextView) viewB3.findViewById(R.id.b1l);
        if (textView3 != null) {
            textView3.setText(y20Var.getString(4));
        }
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarE = p1Var.e();
        String string2 = y20Var.getString(0);
        com.tencent.mm.plugin.finder.storage.f40 f40Var = com.tencent.mm.plugin.finder.storage.f40.f119622f;
        oe2.z3 z3Var = new oe2.z3(string2, f40Var);
        oe2.o1 o1Var = oe2.o1.f319036r;
        gj0.c cVarB = dVarE.b(z3Var, p1Var.h(o1Var));
        View viewFindViewById = viewB3.findViewById(R.id.f42399jz2);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        cVarB.c((ImageView) viewFindViewById);
        gj0.c cVarB2 = p1Var.e().b(new oe2.z3(y20Var.getString(3), f40Var), p1Var.h(o1Var));
        View viewFindViewById2 = viewB3.findViewById(R.id.b0o);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        cVarB2.c((ImageView) viewFindViewById2);
    }

    public final boolean O3(c75.s0 s0Var) {
        List list;
        Object obj = s0Var.f20435i;
        BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
        if (baseFinderFeed == null || (list = (List) ((y42.i0) ((oh5.n) this.f128101g).getValue()).G3(baseFinderFeed.getItemId()).getValue()) == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            boolean z16 = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            LinkedList<w26> style = ((FinderJumpInfo) next).getStyle();
            kotlin.jvm.internal.o.f(style, "getStyle(...)");
            if (style.isEmpty()) {
                z16 = false;
            } else {
                for (w26 w26Var : style) {
                    kotlin.jvm.internal.o.d(w26Var);
                    if (Q3(w26Var)) {
                        break;
                    }
                }
                z16 = false;
            }
            if (z16) {
                arrayList.add(next);
            }
        }
        return (arrayList.isEmpty() ^ true) && com.tencent.mm.plugin.finder.assist.s1.f97055a.a(((FinderJumpInfo) ph5.n0.V(arrayList)).getBusiness_type(), null);
    }

    public final y42.l0 P3(BaseFinderFeed baseFinderFeed) {
        boolean z16;
        List list = (List) ((y42.i0) ((oh5.n) this.f128101g).getValue()).G3(baseFinderFeed.getItemId()).getValue();
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            LinkedList<w26> style = ((FinderJumpInfo) obj).getStyle();
            kotlin.jvm.internal.o.f(style, "getStyle(...)");
            if (style.isEmpty()) {
                z16 = false;
            } else {
                for (w26 w26Var : style) {
                    kotlin.jvm.internal.o.d(w26Var);
                    if (Q3(w26Var)) {
                        z16 = true;
                        break;
                    }
                }
                z16 = false;
            }
            if (z16) {
                arrayList.add(obj);
            }
        }
        FinderJumpInfo finderJumpInfo = (FinderJumpInfo) ph5.n0.X(arrayList);
        if (finderJumpInfo == null) {
            return null;
        }
        y42.l0 l0Var = new y42.l0(finderJumpInfo);
        l0Var.f429616f = baseFinderFeed;
        l0Var.f429629s = 23;
        l0Var.f429628r = 16;
        return l0Var;
    }

    public final boolean Q3(w26 w26Var) {
        if (w26Var.getInteger(2) != 23 || w26Var.getInteger(1) != 16) {
            return false;
        }
        wq4.y20 y20Var = (wq4.y20) w26Var.getCustom(31);
        if (!(y20Var != null && y20Var.getInteger(5) == 1)) {
            wq4.y20 y20Var2 = (wq4.y20) w26Var.getCustom(31);
            if (!(y20Var2 != null && y20Var2.getInteger(5) == 0)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        h22.g gVar = this.f128102h;
        if (gVar != null) {
            gVar.k();
        }
        this.f128102h = null;
    }
}
