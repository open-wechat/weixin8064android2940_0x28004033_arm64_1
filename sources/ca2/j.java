package ca2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.q2;
import md2.k4;
import oe2.o1;
import oe2.p1;
import oe2.w;
import ph5.n0;
import qb2.h4;
import s72.k;
import wq4.fv1;
import wq4.o76;

/* loaded from: classes3.dex */
public final class j implements a {
    public q2 A;

    /* renamed from: a, reason: collision with root package name */
    public final View f21286a;

    /* renamed from: b, reason: collision with root package name */
    public final k f21287b;

    /* renamed from: c, reason: collision with root package name */
    public final String f21288c;

    /* renamed from: d, reason: collision with root package name */
    public final String f21289d;

    /* renamed from: e, reason: collision with root package name */
    public final int f21290e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f21291f;

    /* renamed from: g, reason: collision with root package name */
    public View f21292g;

    /* renamed from: h, reason: collision with root package name */
    public View f21293h;

    /* renamed from: i, reason: collision with root package name */
    public View f21294i;

    /* renamed from: j, reason: collision with root package name */
    public View f21295j;

    /* renamed from: k, reason: collision with root package name */
    public ImageView f21296k;

    /* renamed from: l, reason: collision with root package name */
    public TextView f21297l;

    /* renamed from: m, reason: collision with root package name */
    public View f21298m;

    /* renamed from: n, reason: collision with root package name */
    public ImageView f21299n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f21300o;

    /* renamed from: p, reason: collision with root package name */
    public MMPAGView f21301p;

    /* renamed from: q, reason: collision with root package name */
    public View f21302q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f21303r;

    /* renamed from: s, reason: collision with root package name */
    public View f21304s;

    /* renamed from: t, reason: collision with root package name */
    public View f21305t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f21306u;

    /* renamed from: v, reason: collision with root package name */
    public TextView f21307v;

    /* renamed from: w, reason: collision with root package name */
    public View f21308w;

    /* renamed from: x, reason: collision with root package name */
    public View f21309x;

    /* renamed from: y, reason: collision with root package name */
    public View f21310y;

    /* renamed from: z, reason: collision with root package name */
    public View f21311z;

    public j(View root, k controller) {
        o.g(root, "root");
        o.g(controller, "controller");
        this.f21286a = root;
        this.f21287b = controller;
        this.f21288c = "LiveFeedCommonBattleUICallback";
        this.f21289d = "finder_live_pk_fire_ball.pag";
        this.f21290e = (int) root.getContext().getResources().getDimension(R.dimen.f36532dd);
        this.f21291f = (TextView) root.findViewById(R.id.eog);
        this.f21292g = root.findViewById(R.id.ep_);
        this.f21293h = root.findViewById(R.id.epc);
        this.f21294i = root.findViewById(R.id.eoy);
        this.f21295j = root.findViewById(R.id.eow);
        this.f21296k = (ImageView) root.findViewById(R.id.eov);
        this.f21297l = (TextView) root.findViewById(R.id.eox);
        this.f21298m = root.findViewById(R.id.eos);
        this.f21299n = (ImageView) root.findViewById(R.id.eor);
        this.f21300o = (TextView) root.findViewById(R.id.eot);
        this.f21301p = (MMPAGView) root.findViewById(R.id.epb);
        this.f21302q = root.findViewById(R.id.epe);
        this.f21303r = (TextView) root.findViewById(R.id.epg);
        this.f21304s = root.findViewById(R.id.epf);
        this.f21305t = root.findViewById(R.id.f41125ep2);
        this.f21306u = (TextView) root.findViewById(R.id.ep8);
        this.f21307v = (TextView) root.findViewById(R.id.ep5);
        this.f21308w = root.findViewById(R.id.f41126ep3);
        this.f21309x = root.findViewById(R.id.ep6);
        this.f21310y = root.findViewById(R.id.epd);
        this.f21311z = root.findViewById(R.id.epc);
        int i16 = nk.b(root.getContext()).x / 2;
        View view = this.f21295j;
        ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginEnd(((i16 * 7) / 25) + i16);
        }
        View view2 = this.f21298m;
        Object layoutParams2 = view2 != null ? view2.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.setMarginStart(i16 + ((i16 * 7) / 25));
        }
        h12.f fVar = h12.f.f257991a;
        Context context = root.getContext();
        o.f(context, "getContext(...)");
        float fC = fVar.c(context, 11.0f, false);
        TextView textView = this.f21306u;
        if (textView != null) {
            textView.setTextSize(1, fC);
        }
        TextView textView2 = this.f21307v;
        if (textView2 != null) {
            textView2.setTextSize(1, fC);
        }
        Context context2 = root.getContext();
        o.f(context2, "getContext(...)");
        float fC2 = fVar.c(context2, 12.6f, false);
        TextView textView3 = this.f21303r;
        if (textView3 != null) {
            textView3.setTextSize(1, fC2);
        }
        TextView textView4 = this.f21291f;
        if (textView4 != null) {
            textView4.setTextSize(1, 28.0f);
        }
        k4.f304092a.a3(this.f21291f);
    }

    public final Long a() {
        Object next;
        h4 h4VarT3 = this.f21287b.T3();
        if (h4VarT3 == null) {
            return null;
        }
        if (h4VarT3.f334440g != 2) {
            pp2.a aVar = (pp2.a) n0.X(this.f21287b.Q3());
            xd2.k kVarC = h4VarT3.c(aVar != null ? aVar.f329397b : null);
            if (kVarC != null) {
                return Long.valueOf(h4VarT3.f334441h == 1 ? kVarC.f422679i : kVarC.f422673c);
            }
            return null;
        }
        for (fv1 fv1Var : h4VarT3.f334443j) {
            LinkedList list = fv1Var.getList(0);
            o.f(list, "getMembers(...)");
            synchronized (list) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (o.b(((o76) next).getString(0), this.f21287b.f353060s)) {
                        break;
                    }
                }
            }
            if (next == null) {
                return h4VarT3.f334441h == 1 ? Long.valueOf(fv1Var.getLong(3)) : Long.valueOf(fv1Var.getLong(1));
            }
        }
        return null;
    }

    public final Long b() {
        Object next;
        h4 h4VarT3 = this.f21287b.T3();
        if (h4VarT3 == null) {
            return null;
        }
        if (h4VarT3.f334440g != 2) {
            xd2.k kVarE = h4VarT3.e(this.f21287b.f353060s);
            if (kVarE != null) {
                return Long.valueOf(h4VarT3.f334441h == 1 ? kVarE.f422679i : kVarE.f422673c);
            }
            return null;
        }
        for (fv1 fv1Var : h4VarT3.f334443j) {
            LinkedList list = fv1Var.getList(0);
            o.f(list, "getMembers(...)");
            synchronized (list) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (o.b(((o76) next).getString(0), this.f21287b.f353060s)) {
                        break;
                    }
                }
            }
            if (next != null) {
                return h4VarT3.f334441h == 1 ? Long.valueOf(fv1Var.getLong(3)) : Long.valueOf(fv1Var.getLong(1));
            }
        }
        return null;
    }

    public final void c(String str, String str2, String str3, String str4) {
        k kVar = this.f21287b;
        kVar.f353061t = str2;
        kVar.getClass();
        ImageView imageView = this.f21299n;
        if (imageView != null) {
            p1 p1Var = p1.f319052a;
            p1Var.a().c(new w(str, null, 2, null), imageView, p1Var.h(o1.f319029h));
        }
        TextView textView = this.f21300o;
        if (textView != null) {
            textView.setText(str3);
        }
        m2.j(this.f21288c, "loadOtherUserInfo headUrl:" + str + " username:" + str2 + " nickname:" + str3 + " sdkUserId:" + str4, null);
    }

    public void d(int i16) {
        View view = this.f21286a;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/bar/LiveFeedCommonBattleUICallback", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/pk/bar/LiveFeedCommonBattleUICallback", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e() {
        /*
            r21 = this;
            r0 = r21
            s72.k r1 = r0.f21287b
            int r2 = r1.R3()
            r3 = 1
            r4 = 0
            if (r2 == r3) goto L1f
            qb2.h4 r2 = r1.T3()
            if (r2 == 0) goto L19
            int r2 = r2.f334440g
            r5 = 2
            if (r2 != r5) goto L19
            r2 = r3
            goto L1a
        L19:
            r2 = r4
        L1a:
            if (r2 == 0) goto L1d
            goto L1f
        L1d:
            r2 = r4
            goto L20
        L1f:
            r2 = r3
        L20:
            r5 = 8
            if (r2 == 0) goto L7d
            ia2.g r1 = r1.S3()
            if (r1 == 0) goto L31
            int r1 = r1.getVisibility()
            if (r1 != r5) goto L31
            goto L32
        L31:
            r3 = r4
        L32:
            if (r3 == 0) goto L7d
            android.view.View r1 = r0.f21292g
            if (r1 != 0) goto L3a
            goto Lc4
        L3a:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.ThreadLocal r3 = je0.c.f279565a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            r2.add(r3)
            java.util.Collections.reverse(r2)
            java.lang.Object[] r7 = r2.toArray()
            java.lang.String r8 = "com/tencent/mm/plugin/finder/live/mic/pk/bar/LiveFeedCommonBattleUICallback"
            java.lang.String r9 = "showPkBarGroup"
            java.lang.String r10 = "()V"
            java.lang.String r11 = "android/view/View_EXEC_"
            java.lang.String r12 = "setVisibility"
            java.lang.String r13 = "(I)V"
            r6 = r1
            ie0.a.d(r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.Object r2 = r2.get(r4)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r1.setVisibility(r2)
            java.lang.String r7 = "com/tencent/mm/plugin/finder/live/mic/pk/bar/LiveFeedCommonBattleUICallback"
            java.lang.String r8 = "showPkBarGroup"
            java.lang.String r9 = "()V"
            java.lang.String r10 = "android/view/View_EXEC_"
            java.lang.String r11 = "setVisibility"
            java.lang.String r12 = "(I)V"
            r6 = r1
            ie0.a.f(r6, r7, r8, r9, r10, r11, r12)
            goto Lc4
        L7d:
            android.view.View r1 = r0.f21292g
            if (r1 != 0) goto L82
            goto Lc4
        L82:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.ThreadLocal r3 = je0.c.f279565a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            r2.add(r3)
            java.util.Collections.reverse(r2)
            java.lang.Object[] r14 = r2.toArray()
            java.lang.String r15 = "com/tencent/mm/plugin/finder/live/mic/pk/bar/LiveFeedCommonBattleUICallback"
            java.lang.String r16 = "showPkBarGroup"
            java.lang.String r17 = "()V"
            java.lang.String r18 = "android/view/View_EXEC_"
            java.lang.String r19 = "setVisibility"
            java.lang.String r20 = "(I)V"
            r13 = r1
            ie0.a.d(r13, r14, r15, r16, r17, r18, r19, r20)
            java.lang.Object r2 = r2.get(r4)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r1.setVisibility(r2)
            java.lang.String r14 = "com/tencent/mm/plugin/finder/live/mic/pk/bar/LiveFeedCommonBattleUICallback"
            java.lang.String r15 = "showPkBarGroup"
            java.lang.String r16 = "()V"
            java.lang.String r17 = "android/view/View_EXEC_"
            java.lang.String r18 = "setVisibility"
            java.lang.String r19 = "(I)V"
            r13 = r1
            ie0.a.f(r13, r14, r15, r16, r17, r18, r19)
        Lc4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ca2.j.e():void");
    }

    public final void f(Long l16, Long l17, boolean z16) {
        m2.j(this.f21288c, "updateBattleBar: selfWecoinHot:" + l16 + " otherWecoinHot:" + l17 + " needInit:" + z16, null);
        View view = this.f21292g;
        if (view != null) {
            view.post(new i(this, l16, l17, z16));
        }
    }
}
