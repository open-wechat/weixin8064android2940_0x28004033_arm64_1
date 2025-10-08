package wd2;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.view.q7;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import dz0.pa;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;
import p62.o8;
import pp2.k9;
import pp2.qa;
import qb2.nc;
import tw4.u7;
import wq4.av0;
import wq4.cw1;
import wq4.gu2;
import wq4.hl4;
import wq4.oa;
import wq4.rv1;
import wq4.s62;
import wq4.sy3;
import wq4.zz1;
import y62.ta;

/* loaded from: classes.dex */
public final class x3 extends UIComponent implements com.tencent.mm.modelbase.u0 {
    public final oh5.g A;
    public FinderContact A1;
    public final oh5.g B;
    public gu2 B1;
    public final oh5.g C;
    public boolean C1;
    public final oh5.g D;
    public boolean D1;
    public final oh5.g E;
    public boolean E1;
    public final oh5.g F;
    public boolean F1;
    public final oh5.g G;
    public final oh5.g G1;
    public final oh5.g H;
    public final oh5.g H1;
    public final oh5.g I;
    public int I1;

    /* renamed from: J */
    public final oh5.g f391141J;
    public int J1;
    public final oh5.g K;
    public final int K1;
    public final oh5.g L;
    public final int L1;
    public final oh5.g M;
    public com.tencent.mm.ui.tools.z3 M1;
    public final oh5.g N;
    public int N1;
    public final float O1;
    public final oh5.g P;
    public final float P1;
    public final oh5.g Q;
    public final float Q1;
    public final oh5.g R;
    public final float R1;
    public final oh5.g S;
    public final float S1;
    public final oh5.g T;
    public final int T1;
    public final oh5.g U;
    public final int U1;
    public final oh5.g V;
    public int V1;
    public final oh5.g W;
    public boolean W1;
    public final oh5.g X;
    public final oh5.g X1;
    public final oh5.g Y;
    public final oh5.g Y1;
    public final oh5.g Z;
    public boolean Z1;

    /* renamed from: a2 */
    public String f391142a2;

    /* renamed from: b2 */
    public String f391143b2;

    /* renamed from: c2 */
    public final oh5.g f391144c2;

    /* renamed from: d */
    public final String f391145d;

    /* renamed from: d2 */
    public final oh5.g f391146d2;

    /* renamed from: e */
    public final boolean f391147e;

    /* renamed from: e2 */
    public final oh5.g f391148e2;

    /* renamed from: f */
    public final oh5.g f391149f;

    /* renamed from: f2 */
    public final oh5.g f391150f2;

    /* renamed from: g */
    public final oh5.g f391151g;

    /* renamed from: g2 */
    public final oh5.g f391152g2;

    /* renamed from: h */
    public final oh5.g f391153h;

    /* renamed from: h2 */
    public final oh5.g f391154h2;

    /* renamed from: i */
    public final oh5.g f391155i;

    /* renamed from: i2 */
    public final oh5.g f391156i2;

    /* renamed from: j2 */
    public boolean f391157j2;

    /* renamed from: l1 */
    public final oh5.g f391158l1;

    /* renamed from: m */
    public final oh5.g f391159m;

    /* renamed from: n */
    public final oh5.g f391160n;

    /* renamed from: o */
    public final oh5.g f391161o;

    /* renamed from: p */
    public final oh5.g f391162p;

    /* renamed from: p0 */
    public final oh5.g f391163p0;

    /* renamed from: p1 */
    public final oh5.g f391164p1;

    /* renamed from: q */
    public final oh5.g f391165q;

    /* renamed from: q1 */
    public hl4 f391166q1;

    /* renamed from: r */
    public final oh5.g f391167r;

    /* renamed from: r1 */
    public final oh5.g f391168r1;

    /* renamed from: s */
    public final oh5.g f391169s;

    /* renamed from: s1 */
    public final oh5.g f391170s1;

    /* renamed from: t */
    public final oh5.g f391171t;

    /* renamed from: t1 */
    public final oh5.g f391172t1;

    /* renamed from: u */
    public final oh5.g f391173u;

    /* renamed from: u1 */
    public int f391174u1;

    /* renamed from: v */
    public final oh5.g f391175v;

    /* renamed from: v1 */
    public s62 f391176v1;

    /* renamed from: w */
    public final oh5.g f391177w;

    /* renamed from: w1 */
    public r f391178w1;

    /* renamed from: x */
    public final oh5.g f391179x;

    /* renamed from: x0 */
    public final oh5.g f391180x0;

    /* renamed from: x1 */
    public final String f391181x1;

    /* renamed from: y */
    public final oh5.g f391182y;

    /* renamed from: y0 */
    public final oh5.g f391183y0;

    /* renamed from: y1 */
    public com.tencent.mm.ui.widget.dialog.r3 f391184y1;

    /* renamed from: z */
    public final oh5.g f391185z;

    /* renamed from: z1 */
    public rv1 f391186z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f391145d = "FinderLiveNoticeUIC";
        this.f391147e = rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_ENABLE_DESC_EXTEND_BOOLEAN_SYNC, false);
        this.f391149f = oh5.h.a(new q1(activity));
        this.f391151g = oh5.h.a(new p1(activity));
        this.f391153h = oh5.h.a(new y1(activity));
        this.f391155i = oh5.h.a(new o1(activity));
        this.f391159m = oh5.h.a(new t1(activity));
        this.f391160n = oh5.h.a(new v1(activity));
        this.f391161o = oh5.h.a(new z1(activity));
        this.f391162p = oh5.h.a(new a2(activity));
        this.f391165q = oh5.h.a(new b2(activity));
        this.f391167r = oh5.h.a(new w1(activity));
        this.f391169s = oh5.h.a(new u1(activity));
        this.f391171t = oh5.h.a(new c2(activity));
        this.f391173u = oh5.h.a(new d2(activity));
        this.f391175v = oh5.h.a(new k2(activity));
        this.f391177w = oh5.h.a(new l2(activity));
        this.f391179x = oh5.h.a(new n2(activity));
        this.f391182y = oh5.h.a(new m2(activity));
        this.f391185z = oh5.h.a(new o2(activity));
        this.A = oh5.h.a(new q2(activity));
        this.B = oh5.h.a(new p2(activity));
        this.C = oh5.h.a(new j2(activity));
        this.D = oh5.h.a(new s1(activity));
        this.E = oh5.h.a(new x1(activity));
        this.F = oh5.h.a(new e2(activity));
        this.G = oh5.h.a(new r1(activity));
        this.H = oh5.h.a(new e3(activity));
        this.I = oh5.h.a(new b0(activity));
        this.f391141J = oh5.h.a(new a0(activity));
        this.K = oh5.h.a(new e0(activity));
        this.L = oh5.h.a(new d0(activity));
        this.M = oh5.h.a(new c0(activity));
        this.N = oh5.h.a(new a3(activity));
        this.P = oh5.h.a(new x2(activity));
        this.Q = oh5.h.a(new c3(activity));
        this.R = oh5.h.a(new b3(activity));
        this.S = oh5.h.a(new z2(activity));
        this.T = oh5.h.a(new y2(activity));
        this.U = oh5.h.a(new d3(activity));
        this.V = oh5.h.a(new h2(activity));
        this.W = oh5.h.a(new i2(activity));
        oh5.h.a(new f2(activity));
        this.X = oh5.h.a(new v(activity));
        this.Y = oh5.h.a(new w(activity));
        this.Z = oh5.h.a(new t3(activity));
        this.f391163p0 = oh5.h.a(new z(activity));
        this.f391180x0 = oh5.h.a(new g2(activity));
        this.f391183y0 = oh5.h.a(new j0(activity));
        this.f391158l1 = oh5.h.a(new h3(activity));
        this.f391164p1 = oh5.h.a(new j3(activity));
        this.f391166q1 = hl4.Auto;
        this.f391168r1 = oh5.h.a(new i3(this));
        this.f391170s1 = oh5.h.a(new n1(activity));
        this.f391172t1 = oh5.h.a(new w2(activity));
        this.f391176v1 = new s62();
        this.f391181x1 = "https://support.weixin.qq.com/cgi-bin/mmsupportacctnodeweb-bin/pages/QnFg1sAtr4PwqQ0T";
        this.F1 = true;
        this.G1 = oh5.h.a(new f0(this));
        this.H1 = oh5.h.a(new k3(this));
        this.K1 = 32;
        this.L1 = 200;
        this.O1 = activity.getResources().getDimensionPixelOffset(R.dimen.d7) / is4.a.q(activity);
        this.P1 = activity.getResources().getDimensionPixelOffset(R.dimen.cn) / is4.a.q(activity);
        this.Q1 = activity.getResources().getDimensionPixelOffset(R.dimen.cz) / is4.a.q(activity);
        this.R1 = activity.getResources().getDimensionPixelOffset(R.dimen.df) / is4.a.q(activity);
        this.S1 = activity.getResources().getDimensionPixelOffset(R.dimen.c0) / is4.a.q(activity);
        this.T1 = 1;
        this.U1 = 2;
        this.X1 = oh5.h.a(m1.f390960d);
        this.Y1 = oh5.h.a(l1.f390947d);
        this.f391142a2 = "";
        this.f391143b2 = "";
        this.f391144c2 = oh5.h.a(new g3(activity));
        this.f391146d2 = oh5.h.a(new v3(activity));
        this.f391148e2 = oh5.h.a(new g0(activity));
        this.f391150f2 = oh5.h.a(new f3(activity));
        this.f391152g2 = oh5.h.a(new u3(activity));
        this.f391154h2 = oh5.h.a(new s3(activity));
        this.f391156i2 = oh5.h.a(new w3(activity));
    }

    public static final void B3(x3 x3Var) throws Resources.NotFoundException {
        oh5.o oVar;
        com.tencent.mm.sdk.platformtools.m2.j(x3Var.f391145d, "onCreateLiveNote", null);
        kotlin.jvm.internal.g0 g0Var = new kotlin.jvm.internal.g0();
        if (x3Var.f391186z1 == null) {
            oVar = md2.k4.f304092a.N0();
        } else {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis((x3Var.f391186z1 != null ? r8.getInteger(0) : 0) * 1000);
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            long timeInMillis = calendar.getTimeInMillis();
            md2.k4 k4Var = md2.k4.f304092a;
            g0Var.f292780d = Math.max(timeInMillis, k4Var.P0());
            Date date = new Date(g0Var.f292780d);
            Calendar calendar2 = Calendar.getInstance();
            ArrayList arrayList = new ArrayList();
            calendar2.setTime(date);
            calendar2.set(5, calendar2.get(5) + 0);
            arrayList.add(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.e0g, Integer.valueOf(calendar2.get(2) + 1), Integer.valueOf(calendar2.get(5))));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                com.tencent.mm.sdk.platformtools.m2.j("getNoticePicker", (String) it.next(), null);
            }
            if (date.getHours() >= 23 && date.getMinutes() >= 55) {
                arrayList.remove(0);
            }
            oVar = new oh5.o(arrayList, md2.k4.x0(k4Var, arrayList.size(), R.string.e0q, false, date, 4, null), md2.k4.O0(k4Var, 24, null, 2, null));
        }
        AppCompatActivity activity = x3Var.getActivity();
        ArrayList arrayList2 = (ArrayList) oVar.f319915d;
        ArrayList arrayList3 = (ArrayList) oVar.f319916e;
        ArrayList arrayList4 = (ArrayList) oVar.f319917f;
        com.tencent.mm.ui.widget.picker.b0 b0Var = new com.tencent.mm.ui.widget.picker.b0(activity, arrayList2, arrayList3, arrayList4, false);
        b0Var.k(Math.min(((ArrayList) oVar.f319915d).size() - 1, 1), Math.min(arrayList3.size() - 1, 12), Math.min(arrayList4.size() - 1, 0));
        String string = x3Var.getActivity().getResources().getString(R.string.e0_);
        Button button = b0Var.f198842i;
        if (button != null) {
            button.setText(string);
        }
        b0Var.f198851u = new r2(b0Var, oVar, x3Var, g0Var);
        View viewInflate = LayoutInflater.from(x3Var.getActivity()).inflate(R.layout.awx, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        int color = x3Var.getActivity().getResources().getColor(R.color.oq);
        Button button2 = b0Var.f198843m;
        if (button2 != null) {
            button2.setTextColor(color);
        }
        b0Var.h(2);
        Button button3 = b0Var.f198842i;
        if (button3 != null) {
            button3.setBackgroundResource(R.drawable.a12);
        }
        b0Var.g(viewInflate);
        if (md2.k4.f304092a.Z1(x3Var.getActivity())) {
            View viewFindViewById = viewInflate.findViewById(R.id.qjs);
            viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), 8, viewFindViewById.getPaddingRight(), 4);
            int i16 = nk.b(x3Var.getActivity()).y;
            if (i16 != 0) {
                ViewGroup viewGroup = (ViewGroup) b0Var.f198838e.getParent();
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                layoutParams.width = i16;
                viewGroup.setLayoutParams(layoutParams);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b0Var.f198852v.getLayoutParams();
                layoutParams2.setMargins(layoutParams2.leftMargin, 0, layoutParams2.rightMargin, layoutParams2.bottomMargin);
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) b0Var.f198853w.getLayoutParams();
                layoutParams3.setMargins(layoutParams3.leftMargin, 0, layoutParams3.rightMargin, layoutParams3.bottomMargin);
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) b0Var.f198854x.getLayoutParams();
                layoutParams4.setMargins(layoutParams4.leftMargin, 0, layoutParams4.rightMargin, layoutParams4.bottomMargin);
                LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) b0Var.f198856z.getLayoutParams();
                layoutParams5.setMargins(layoutParams5.leftMargin, 10, layoutParams5.rightMargin, layoutParams5.bottomMargin);
                b0Var.f198838e.invalidate();
            }
        }
        b0Var.l();
        if (j45.t.b(x3Var.getActivity())) {
            o9.i iVar = b0Var.f198837d;
            kotlin.jvm.internal.o.f(iVar, "getDialog(...)");
            q7.a(iVar, x3Var.getContext());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void c4(wd2.x3 r11, boolean r12) {
        /*
            oh5.g r0 = r11.Q
            oh5.n r0 = (oh5.n) r0
            java.lang.Object r0 = r0.getValue()
            android.widget.RelativeLayout r0 = (android.widget.RelativeLayout) r0
            r1 = 8
            r2 = 0
            if (r12 == 0) goto L11
            r3 = r2
            goto L12
        L11:
            r3 = r1
        L12:
            r0.setVisibility(r3)
            oh5.g r0 = r11.S
            oh5.n r0 = (oh5.n) r0
            java.lang.Object r0 = r0.getValue()
            android.widget.RelativeLayout r0 = (android.widget.RelativeLayout) r0
            if (r12 == 0) goto L23
            r3 = r2
            goto L24
        L23:
            r3 = r1
        L24:
            r0.setVisibility(r3)
            md2.j4 r0 = md2.j4.f304079a
            qb2.nc r3 = qb2.nc.f334681a
            java.lang.Class<zd2.v0> r4 = zd2.v0.class
            androidx.lifecycle.c1 r3 = r3.i(r4)
            zd2.v0 r3 = (zd2.v0) r3
            if (r3 == 0) goto L3b
            boolean r3 = r3.P4
            r4 = 1
            if (r3 != r4) goto L3b
            goto L3c
        L3b:
            r4 = r2
        L3c:
            boolean r0 = r0.F(r4)
            oh5.g r11 = r11.U
            if (r0 == 0) goto L91
            oh5.n r11 = (oh5.n) r11
            java.lang.Object r11 = r11.getValue()
            android.view.View r11 = (android.view.View) r11
            if (r12 == 0) goto L4f
            r1 = r2
        L4f:
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            java.lang.ThreadLocal r0 = je0.c.f279565a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r12.add(r0)
            java.util.Collections.reverse(r12)
            java.lang.Object[] r4 = r12.toArray()
            java.lang.String r5 = "com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveNoticeUIC"
            java.lang.String r6 = "onSaleEnableChange$execute"
            java.lang.String r7 = "(Lcom/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveNoticeUIC;Z)V"
            java.lang.String r8 = "android/view/View_EXEC_"
            java.lang.String r9 = "setVisibility"
            java.lang.String r10 = "(I)V"
            r3 = r11
            ie0.a.d(r3, r4, r5, r6, r7, r8, r9, r10)
            java.lang.Object r12 = r12.get(r2)
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            r11.setVisibility(r12)
            java.lang.String r4 = "com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveNoticeUIC"
            java.lang.String r5 = "onSaleEnableChange$execute"
            java.lang.String r6 = "(Lcom/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveNoticeUIC;Z)V"
            java.lang.String r7 = "android/view/View_EXEC_"
            java.lang.String r8 = "setVisibility"
            java.lang.String r9 = "(I)V"
            ie0.a.f(r3, r4, r5, r6, r7, r8, r9)
            goto Lda
        L91:
            oh5.n r11 = (oh5.n) r11
            java.lang.Object r11 = r11.getValue()
            android.view.View r11 = (android.view.View) r11
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            java.lang.ThreadLocal r0 = je0.c.f279565a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r12.add(r0)
            java.util.Collections.reverse(r12)
            java.lang.Object[] r4 = r12.toArray()
            java.lang.String r5 = "com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveNoticeUIC"
            java.lang.String r6 = "onSaleEnableChange$execute"
            java.lang.String r7 = "(Lcom/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveNoticeUIC;Z)V"
            java.lang.String r8 = "android/view/View_EXEC_"
            java.lang.String r9 = "setVisibility"
            java.lang.String r10 = "(I)V"
            r3 = r11
            ie0.a.d(r3, r4, r5, r6, r7, r8, r9, r10)
            java.lang.Object r12 = r12.get(r2)
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            r11.setVisibility(r12)
            java.lang.String r4 = "com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveNoticeUIC"
            java.lang.String r5 = "onSaleEnableChange$execute"
            java.lang.String r6 = "(Lcom/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveNoticeUIC;Z)V"
            java.lang.String r7 = "android/view/View_EXEC_"
            java.lang.String r8 = "setVisibility"
            java.lang.String r9 = "(I)V"
            ie0.a.f(r3, r4, r5, r6, r7, r8, r9)
        Lda:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.x3.c4(wd2.x3, boolean):void");
    }

    public static /* synthetic */ void f4(x3 x3Var, int i16, int i17, int i18, oh5.o oVar, Date date, int i19, Object obj) {
        if ((i19 & 8) != 0) {
            oVar = md2.k4.f304092a.N0();
        }
        oh5.o oVar2 = oVar;
        if ((i19 & 16) != 0) {
            date = new Date(md2.k4.f304092a.P0());
        }
        x3Var.e4(i16, i17, i18, oVar2, date);
    }

    public static void j4(x3 x3Var, boolean z16, DialogInterface.OnCancelListener onCancelListener, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            onCancelListener = null;
        }
        x3Var.getClass();
        ah0.v.V(new o3(z16, x3Var, onCancelListener));
    }

    public final void C3() {
        if (this.f391186z1 == null) {
            return;
        }
        if (this.f391157j2) {
            N3().setClickable(true);
            N3().setBackgroundResource(R.drawable.a7_);
        } else {
            N3().setClickable(false);
            N3().setBackgroundResource(R.drawable.d0n);
        }
    }

    public final boolean D3() {
        q12.b bVarV2 = k12.a.v2(k12.b.f285577e, false, 1, null);
        int integer = bVarV2 != null ? bVarV2.D0().getInteger(6) : 0;
        return ah0.v.y(integer, 8) && ah0.v.y(integer, 16);
    }

    public final void E3(View view) {
        view.setClickable(false);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = viewGroup.getChildAt(i16);
                kotlin.jvm.internal.o.f(childAt, "getChildAt(...)");
                E3(childAt);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F3(int i16, String str, int i17) {
        String str2;
        if (this.I1 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f391145d, "illegel time", null);
            return;
        }
        if (this.Z1 && this.f391174u1 == 0) {
            Toast toastMakeText = u7.makeText(getContext(), getContext().getResources().getString(R.string.e1q), 0);
            toastMakeText.setGravity(17, 0, 0);
            toastMakeText.show();
            return;
        }
        j4(this, true, null, 2, null);
        rv1 rv1VarI3 = I3(i16);
        rv1VarI3.set(12, str);
        if (i17 != -1) {
            rv1VarI3.set(24, Integer.valueOf(i17));
        }
        ((qz.i) ((rz.q) bv4.n0.c(rz.q.class))).da(i16);
        LinkedList linkedList = new LinkedList();
        if (K3().f197967x && this.f391178w1 != null) {
            oa oaVar = new oa();
            oaVar.set(0, 1);
            sy3 sy3Var = new sy3();
            LinkedList list = sy3Var.getList(0);
            r rVar = this.f391178w1;
            if (rVar == null || (str2 = rVar.f391050a) == null) {
                str2 = "";
            }
            list.add(str2);
            oaVar.set(1, j42.b.a(sy3Var));
            linkedList.add(oaVar);
        }
        cw1 cw1Var = new cw1();
        cw1Var.set(0, Integer.valueOf(this.Z1 ? this.f391174u1 : 0));
        Object list2 = this.f391176v1.getList(0);
        if (list2 == null) {
            list2 = new LinkedList();
        }
        cw1Var.set(1, list2);
        LinkedList linkedList2 = new LinkedList();
        LinkedList list3 = this.f391176v1.getList(0);
        if (list3 != null) {
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n((String) it.next(), true);
                if (d3VarN != null) {
                    String strH1 = d3VarN.h1();
                    if ((strH1 == null || strH1.length() == 0) == false) {
                        p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
                        String strH12 = d3VarN.h1();
                        ((o53.a) u0Var).getClass();
                        linkedList2.add(nt0.x1.a(d3VarN, strH12));
                    }
                }
            }
        }
        cw1Var.set(3, linkedList2);
        cw1Var.set(5, Integer.valueOf(((MMSwitchBtn) ((oh5.n) this.f391172t1).getValue()).f197967x ? 1 : 0));
        Object list4 = this.f391176v1.getList(1);
        if (list4 == null) {
            list4 = new LinkedList();
        }
        cw1Var.set(2, list4);
        String strE = np2.c.e(getContext());
        k9 k9VarWc = ((dz0.d2) ((pa) bv4.n0.c(pa.class))).Wc(getActivity());
        rg0.j1.d().g(new g32.t4(strE, rv1VarI3, 0, k9VarWc != null ? ((jz) k9VarWc).J3() : null, linkedList, cw1Var, null, Integer.valueOf(this.V1), null, 0L, 832, null));
    }

    public final void G3(String str, int i16) {
        if (this.J1 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f391145d, "doCreateUnspecificNoticeCgi: illegel time, afterOneWeekTime=" + this.J1, null);
            return;
        }
        j4(this, true, null, 2, null);
        rv1 rv1VarJ3 = J3();
        rv1VarJ3.set(12, str);
        if (i16 != -1) {
            rv1VarJ3.set(24, Integer.valueOf(i16));
        }
        ((qz.i) ((rz.q) bv4.n0.c(rz.q.class))).da(this.J1);
        String strE = np2.c.e(getContext());
        k9 k9VarWc = ((dz0.d2) ((pa) bv4.n0.c(pa.class))).Wc(getActivity());
        rg0.j1.d().g(new g32.t4(strE, rv1VarJ3, 0, k9VarWc != null ? ((jz) k9VarWc).J3() : null, null, null, null, 0, null, 0L, j61.w0.CTRL_INDEX, null));
    }

    public final rv1 I3(int i16) {
        rv1 rv1Var = new rv1();
        rv1Var.set(0, Integer.valueOf(i16));
        if (this.f391147e) {
            int integer = rv1Var.getInteger(6);
            Pattern pattern = ah0.v.f3296a;
            rv1Var.set(6, Integer.valueOf(integer | 2));
            rv1Var.set(3, Q3().getEditableText().toString());
            rv1Var.set(23, P3().getEditableText().toString());
        } else {
            rv1Var.set(3, P3().getEditableText().toString());
        }
        if (this.Z1 || this.V1 == 1) {
            rv1Var.set(18, 0);
        } else {
            hl4 hl4Var = this.f391166q1;
            rv1Var.set(18, Integer.valueOf(hl4Var != null ? hl4Var.f400889d : 0));
        }
        return rv1Var;
    }

    public final rv1 J3() {
        rv1 rv1Var = new rv1();
        rv1Var.set(0, Integer.valueOf(this.J1));
        if (this.f391147e) {
            int integer = rv1Var.getInteger(6);
            Pattern pattern = ah0.v.f3296a;
            rv1Var.set(6, Integer.valueOf(integer | 2));
            rv1Var.set(3, Q3().getEditableText().toString());
            rv1Var.set(23, P3().getEditableText().toString());
        } else {
            rv1Var.set(3, P3().getEditableText().toString());
        }
        rv1Var.set(20, 1);
        rv1Var.set(18, 0);
        return rv1Var;
    }

    public final MMSwitchBtn K3() {
        return (MMSwitchBtn) ((oh5.n) this.f391141J).getValue();
    }

    public final LinearLayout L3() {
        return (LinearLayout) ((oh5.n) this.I).getValue();
    }

    public final int M3() {
        return ((Number) ((oh5.n) this.f391148e2).getValue()).intValue();
    }

    public final TextView N3() {
        return (TextView) ((oh5.n) this.D).getValue();
    }

    public final View O3() {
        return (View) ((oh5.n) this.f391169s).getValue();
    }

    public final MMEditText P3() {
        return (MMEditText) ((oh5.n) this.f391167r).getValue();
    }

    public final MMEditText Q3() {
        return (MMEditText) ((oh5.n) this.f391162p).getValue();
    }

    public final View R3() {
        return (View) ((oh5.n) this.f391171t).getValue();
    }

    public final TextView S3() {
        return (TextView) ((oh5.n) this.F).getValue();
    }

    public final TextView T3() {
        return (TextView) ((oh5.n) this.B).getValue();
    }

    public final LinearLayout U3() {
        return (LinearLayout) ((oh5.n) this.N).getValue();
    }

    public final ScrollView V3() {
        return (ScrollView) ((oh5.n) this.H).getValue();
    }

    public final int W3() {
        return ((Number) ((oh5.n) this.f391144c2).getValue()).intValue();
    }

    public final ViewGroup X3() {
        return (ViewGroup) ((oh5.n) this.f391158l1).getValue();
    }

    public final int Y3() {
        return ((Number) ((oh5.n) this.f391146d2).getValue()).intValue();
    }

    public final boolean a4() {
        return ((Boolean) ((oh5.n) this.Y1).getValue()).booleanValue();
    }

    public final boolean b4() {
        return ((Boolean) ((oh5.n) this.f391170s1).getValue()).booleanValue();
    }

    public final void d4() {
        h4(false);
        this.f391176v1 = new s62();
        this.V1 = 1;
        ((LinearLayout) ((oh5.n) this.N).getValue()).setVisibility(8);
        i4(hl4.Auto);
    }

    public final void e4(int i16, int i17, int i18, oh5.o oVar, Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(5, calendar.get(5) + i16);
        calendar.set(11, (24 - ((List) ((ArrayList) oVar.f319916e).get(i16)).size()) + i17);
        calendar.set(12, ((12 - ((List) ((ArrayList) oVar.f319917f).get(i17)).size()) + i18) * 5);
        calendar.set(13, 0);
        com.tencent.mm.sdk.platformtools.m2.j(this.f391145d, "chosen time:" + calendar.getTime() + ",timeInMills:" + calendar.getTimeInMillis(), null);
        this.I1 = (int) (calendar.getTimeInMillis() / ((long) 1000));
        String strR = md2.j4.r(md2.j4.f304079a, calendar.getTimeInMillis(), null, false, false, 10, null);
        ((TextView) ((oh5.n) this.f391173u).getValue()).setText(strR);
        ((TextView) ((oh5.n) this.f391182y).getValue()).setText(strR);
    }

    public final void g4(int i16) {
        if (i16 != 0 && !a4()) {
            AppCompatActivity activity = getActivity();
            int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(activity);
            b4Var.d(R.string.mm7);
            b4Var.c();
            return;
        }
        if (i16 != 0 && this.Z1) {
            AppCompatActivity activity2 = getActivity();
            int i18 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var2 = new com.tencent.mm.ui.widget.dialog.b4(activity2);
            b4Var2.d(R.string.mm6);
            b4Var2.c();
            return;
        }
        if (i16 != 0 && this.V1 == 1) {
            AppCompatActivity activity3 = getActivity();
            int i19 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var3 = new com.tencent.mm.ui.widget.dialog.b4(activity3);
            b4Var3.d(R.string.mm5);
            b4Var3.c();
            return;
        }
        qa qaVar = (qa) bv4.n0.c(qa.class);
        yc2.t2 t2Var = yc2.t2.f434545t;
        lf0.g gVar = new lf0.g();
        gVar.o("notice_type", i16 == 0 ? 1 : 2);
        ((yc2.h0) qaVar).mc(t2Var, gVar.toString(), "", (String) ((oh5.n) this.H1).getValue());
        oh5.g gVar2 = this.C;
        oh5.g gVar3 = this.A;
        oh5.g gVar4 = this.f391182y;
        oh5.g gVar5 = this.f391179x;
        oh5.g gVar6 = this.f391150f2;
        oh5.g gVar7 = this.f391185z;
        oh5.g gVar8 = this.f391152g2;
        oh5.g gVar9 = this.f391177w;
        oh5.g gVar10 = this.f391180x0;
        if (i16 != 0) {
            this.W1 = true;
            ((ViewGroup) ((oh5.n) gVar10).getValue()).setVisibility(8);
            L3().setVisibility(8);
            ((View) ((oh5.n) gVar9).getValue()).setBackground((Drawable) ((oh5.n) gVar8).getValue());
            ((View) ((oh5.n) gVar7).getValue()).setBackground((Drawable) ((oh5.n) gVar6).getValue());
            ((TextView) ((oh5.n) gVar5).getValue()).setTextColor(Y3());
            ((TextView) ((oh5.n) gVar4).getValue()).setTextColor(Y3());
            ((TextView) ((oh5.n) gVar3).getValue()).setTextColor(W3());
            T3().setTextColor(W3());
            ((TextView) ((oh5.n) gVar2).getValue()).setText((String) ((oh5.n) this.f391156i2).getValue());
            return;
        }
        this.W1 = false;
        ((ViewGroup) ((oh5.n) gVar10).getValue()).setVisibility(0);
        ((View) ((oh5.n) gVar9).getValue()).setBackground((Drawable) ((oh5.n) gVar6).getValue());
        ((View) ((oh5.n) gVar7).getValue()).setBackground((Drawable) ((oh5.n) gVar8).getValue());
        ((TextView) ((oh5.n) gVar5).getValue()).setTextColor(W3());
        ((TextView) ((oh5.n) gVar4).getValue()).setTextColor(W3());
        ((TextView) ((oh5.n) gVar3).getValue()).setTextColor(a4() ? Y3() : M3());
        T3().setTextColor(a4() ? Y3() : M3());
        ((TextView) ((oh5.n) gVar2).getValue()).setText((String) ((oh5.n) this.f391154h2).getValue());
        if (this.B1 != null) {
            L3().setVisibility(0);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.aw8;
    }

    public final void h4(boolean z16) {
        if (z16 && K3().f197967x) {
            h4(false);
            Toast toastMakeText = u7.makeText(getContext(), getContext().getResources().getString(R.string.e0y), 0);
            toastMakeText.setGravity(17, 0, 0);
            toastMakeText.show();
            ((TextView) ((oh5.n) this.W).getValue()).setText(getString(R.string.e0u));
            h4(false);
            this.f391176v1 = new s62();
            this.V1 = 0;
            U3().setVisibility(8);
        } else {
            Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_PRE_SALE_ANCHOR_LICENSE_BOOLEAN_SYNC, Boolean.FALSE);
            kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) objM).booleanValue();
            if (!z16 || zBooleanValue) {
                c4(this, z16);
            } else {
                h4(false);
                d05.e.launchUI$default(this, null, null, new u2(this, z16, null), 3, null);
            }
        }
        this.Z1 = z16;
    }

    public final void i4(hl4 hl4Var) {
        ((TextView) ((oh5.n) this.f391164p1).getValue()).setText(md2.k4.f304092a.i1(hl4Var));
        this.f391166q1 = hl4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0077  */
    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityResult(int r7, int r8, android.content.Intent r9) {
        /*
            r6 = this;
            super.onActivityResult(r7, r8, r9)
            r0 = 3
            if (r7 != r0) goto L9d
            if (r9 == 0) goto Ld0
            java.lang.String r7 = "KEY_PARAMS_WHITE_LIST"
            byte[] r7 = r9.getByteArrayExtra(r7)
            if (r7 == 0) goto Ld0
            wq4.s62 r8 = new wq4.s62
            r8.<init>()
            r8.parseFrom(r7)
            r6.f391176v1 = r8
            oh5.g r7 = r6.T
            oh5.n r7 = (oh5.n) r7
            java.lang.Object r7 = r7.getValue()
            android.widget.TextView r7 = (android.widget.TextView) r7
            wq4.s62 r8 = r6.f391176v1
            r9 = 2
            java.util.LinkedList r8 = r8.getList(r9)
            if (r8 != 0) goto L32
            java.util.LinkedList r8 = new java.util.LinkedList
            r8.<init>()
        L32:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.util.Iterator r0 = r8.iterator()
            r1 = 0
        L3c:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L90
            java.lang.Object r2 = r0.next()
            int r3 = r1 + 1
            if (r1 < 0) goto L8b
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Class<r53.i3> r4 = r53.i3.class
            wg0.a r4 = rg0.j1.s(r4)
            r53.i3 r4 = (r53.i3) r4
            com.tencent.mm.plugin.messenger.foundation.u1 r4 = (com.tencent.mm.plugin.messenger.foundation.u1) r4
            com.tencent.mm.storage.o3 r4 = r4.fa()
            com.tencent.mm.storage.d3 r2 = r4.q(r2)
            if (r2 == 0) goto L77
            java.lang.Class<p53.u0> r4 = p53.u0.class
            bv4.m r4 = bv4.n0.c(r4)
            p53.u0 r4 = (p53.u0) r4
            java.lang.String r5 = r2.h1()
            o53.a r4 = (o53.a) r4
            r4.getClass()
            java.lang.String r2 = nt0.x1.a(r2, r5)
            if (r2 != 0) goto L79
        L77:
            java.lang.String r2 = ""
        L79:
            r9.append(r2)
            int r2 = r8.size()
            int r2 = r2 + (-1)
            if (r1 >= r2) goto L89
            java.lang.String r1 = ","
            r9.append(r1)
        L89:
            r1 = r3
            goto L3c
        L8b:
            ph5.c0.p()
            r7 = 0
            throw r7
        L90:
            java.lang.String r8 = r9.toString()
            java.lang.String r9 = "toString(...)"
            kotlin.jvm.internal.o.f(r8, r9)
            r7.setText(r8)
            goto Ld0
        L9d:
            boolean r0 = r6.b4()
            if (r0 != 0) goto Ld0
            android.app.Activity r0 = r6.getContext()
            java.lang.String r1 = "context"
            kotlin.jvm.internal.o.g(r0, r1)
            d05.z r1 = d05.z.f207384a
            boolean r2 = r0 instanceof androidx.appcompat.app.AppCompatActivity
            if (r2 == 0) goto Lc4
            androidx.appcompat.app.AppCompatActivity r0 = (androidx.appcompat.app.AppCompatActivity) r0
            d05.v r0 = r1.a(r0)
            java.lang.Class<p62.o8> r1 = p62.o8.class
            androidx.lifecycle.c1 r0 = r0.a(r1)
            p62.o8 r0 = (p62.o8) r0
            r0.onActivityResult(r7, r8, r9)
            goto Ld0
        Lc4:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Check failed."
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        Ld0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.x3.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() throws Resources.NotFoundException {
        if (b4()) {
            return super.onBackPressed();
        }
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        View viewFindViewById = ((o8) zVar.a((AppCompatActivity) context).a(o8.class)).findViewById(R.id.tkh);
        if (!(viewFindViewById != null && viewFindViewById.isShown())) {
            return super.onBackPressed();
        }
        Activity context2 = getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        d05.z zVar2 = d05.z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((o8) zVar2.a((AppCompatActivity) context2).a(o8.class)).m4();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:356:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0872  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x091f  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x095d  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x09cb  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x09d7  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0a16  */
    @Override // com.tencent.mm.ui.component.UIComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r42) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 3605
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.x3.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        rg0.j1.d().s(6653, this);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        com.tencent.mm.ui.tools.z3 z3Var = this.M1;
        if (z3Var != null) {
            z3Var.d();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        View decorView;
        Window window = getActivity().getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.post(new t2(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5, types: [com.tencent.mm.ui.widget.dialog.g0] */
    /* JADX WARN: Type inference failed for: r12v9, types: [oh5.f0] */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        byte[] bArrD;
        String string;
        String string2;
        Object next;
        ta taVar;
        com.tencent.mm.sdk.platformtools.m2.j(this.f391145d, "errType " + i16 + ", errCode " + i17 + ", errMsg " + str, null);
        boolean z16 = false;
        j4(this, false, null, 2, null);
        boolean z17 = n1Var instanceof g32.t4;
        if (z17) {
            if (i16 != 0 || i17 != 0) {
                if (str != null) {
                    String str2 = (str.length() <= 0 ? 0 : 1) != 0 ? str : null;
                    if (str2 != null) {
                        switch (i17) {
                            case -200165:
                            case -200164:
                                bArrD = tw4.e1.D(getContext(), str2, null, getContext().getResources().getString(R.string.vi), false, new v2(this));
                                break;
                            default:
                                Toast toastMakeText = u7.makeText(getContext(), str2, 0);
                                toastMakeText.setGravity(17, 0, 0);
                                toastMakeText.show();
                                bArrD = oh5.f0.f319900a;
                                break;
                        }
                        bArr = bArrD;
                    }
                }
                if (bArr == null) {
                    u7.i(getActivity(), getActivity().getResources().getString(R.string.e0f), R.raw.icons_filled_info);
                    return;
                }
                return;
            }
            g32.t4 t4Var = (g32.t4) n1Var;
            com.tencent.mm.modelbase.o oVar = t4Var.f235727h;
            if (oVar == null) {
                kotlin.jvm.internal.o.o("rr");
                throw null;
            }
            com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderCreateLiveNoticeResponse");
            av0 av0Var = (av0) fVar;
            LiveRoomControllerStore liveRoomControllerStore = nc.F;
            if (liveRoomControllerStore != null && (taVar = (ta) liveRoomControllerStore.controller(ta.class)) != null) {
                taVar.T3(zz1.kActionType_CreateNotice);
            }
            rv1 rv1Var = (rv1) av0Var.getCustom(2);
            if (rv1Var != null) {
                ((f12.a1) ((dz0.qa) bv4.n0.c(dz0.qa.class))).getClass();
                List createNoticeList = com.tencent.mm.plugin.finder.feed.model.j1.f102219d;
                kotlin.jvm.internal.o.f(createNoticeList, "createNoticeList");
                synchronized (createNoticeList) {
                    Iterator it = createNoticeList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it.next();
                            if (x8.D0(((rv1) next).getString(4), rv1Var.getString(4))) {
                                break;
                            }
                        }
                    }
                }
                if (next == null) {
                    com.tencent.mm.plugin.finder.feed.model.j1.f102219d.add(rv1Var);
                }
            }
            if (((rv1) av0Var.getCustom(2)) != null) {
                yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
                yc2.t2 t2Var = yc2.t2.f434535g;
                String strValueOf = String.valueOf((((rv1) av0Var.getCustom(2)) != null ? r6.getInteger(0) : 0) * 1000);
                rv1 rv1Var2 = (rv1) av0Var.getCustom(2);
                if (rv1Var2 == null || (string2 = rv1Var2.getString(3)) == null) {
                    string2 = "";
                }
                h0Var.mc(t2Var, strValueOf, string2, (String) ((oh5.n) this.H1).getValue());
            }
            if (b4()) {
                Intent intent = new Intent();
                rv1 rv1Var3 = (rv1) av0Var.getCustom(2);
                intent.putExtra("KEY_FINDER_LIVE_NOTICE_INFO", rv1Var3 != null ? rv1Var3.toByteArray() : null);
                getActivity().setResult(-1, intent);
                ((View) ((oh5.n) this.f391149f).getValue()).performClick();
                return;
            }
            u7.i(getActivity(), getActivity().getResources().getString((z17 && t4Var.f235726g == 2) ? R.string.de9 : R.string.ddi), R.raw.icons_filled_done);
            boolean booleanExtra = getIntent().getBooleanExtra("KEY_FINDER_LIVE_NOTICE_CREATE_ENTER_QR_CODE_BACK_PROFILE", false);
            if (this.C1 || this.D1 || this.E1) {
                Intent intent2 = new Intent();
                intent2.putExtra("KEY_FINDER_LIVE_NOTICE_QR_CONTACT", np2.c.e(getContext()));
                rv1 rv1Var4 = (rv1) av0Var.getCustom(2);
                intent2.putExtra("KEY_FINDER_LIVE_NOTICE_QR_INFO", rv1Var4 != null ? rv1Var4.toByteArray() : null);
                intent2.putExtra("KEY_FINDER_LIVE_NOTICE_QR_IS_VISITOR", false);
                intent2.putExtra("KEY_FINDER_LIVE_NOTICE_QR_IS_VIP", this.V1 == 1);
                intent2.putExtra("KEY_FINDER_LIVE_NOTICE_QR_NEED_BACK_MEMBER", (this.V1 != 1 || this.E1 || this.D1) ? false : true);
                intent2.putExtra("KEY_FINDER_LIVE_NOTICE_QR_NEED_BACK_PROFILE", booleanExtra);
                ah0.v.T(500L, new t(av0Var, this));
            } else {
                Intent intent3 = new Intent();
                intent3.putExtra("KEY_FINDER_LIVE_NOTICE_QR_CONTACT", np2.c.e(getContext()));
                rv1 rv1Var5 = (rv1) av0Var.getCustom(2);
                intent3.putExtra("KEY_FINDER_LIVE_NOTICE_QR_INFO", rv1Var5 != null ? rv1Var5.toByteArray() : null);
                intent3.putExtra("KEY_FINDER_LIVE_NOTICE_QR_IS_VISITOR", false);
                intent3.putExtra("KEY_FINDER_LIVE_NOTICE_QR_NEED_BACK_PROFILE", booleanExtra || this.W1 || this.V1 == 0);
                intent3.putExtra("KEY_FINDER_LIVE_NOTICE_QR_NEED_BACK_MEMBER", this.V1 == 1 && !this.E1);
                intent3.putExtra("KEY_FINDER_LIVE_NOTICE_QR_IS_VIP", this.V1 == 1);
                ah0.v.T(500L, new u(this));
            }
            yc2.h0 h0Var2 = (yc2.h0) bv4.n0.c(yc2.h0.class);
            yc2.t2 t2Var2 = yc2.t2.f434536h;
            lf0.g gVar = new lf0.g();
            rv1 rv1Var6 = (rv1) av0Var.getCustom(2);
            if (rv1Var6 != null && rv1Var6.getInteger(20) == 1) {
                z16 = true;
            }
            gVar.o("notice_type", z16 ? 2 : 1);
            String string3 = gVar.toString();
            rv1 rv1Var7 = (rv1) av0Var.getCustom(2);
            if (rv1Var7 == null || (string = rv1Var7.getString(3)) == null) {
                string = "";
            }
            h0Var2.mc(t2Var2, string3, string, (String) ((oh5.n) this.H1).getValue());
        }
    }
}
