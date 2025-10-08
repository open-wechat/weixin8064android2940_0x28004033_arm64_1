package ja2;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.b8;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import oe2.m1;
import oe2.p3;
import oe2.r4;
import oe2.z3;
import pp2.f5;
import qb2.h4;
import qb2.w6;
import zd2.d4;

/* loaded from: classes3.dex */
public final class k0 implements n0 {

    /* renamed from: a */
    public final View f278864a;

    /* renamed from: b */
    public final ia2.e f278865b;

    /* renamed from: c */
    public final Space f278866c;

    /* renamed from: d */
    public final String f278867d;

    /* renamed from: e */
    public final View f278868e;

    /* renamed from: f */
    public final View f278869f;

    /* renamed from: g */
    public final ImageView f278870g;

    /* renamed from: h */
    public final TextView f278871h;

    /* renamed from: i */
    public final WeImageView f278872i;

    /* renamed from: j */
    public final e4 f278873j;

    public k0(View root, ia2.e server) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(server, "server");
        this.f278864a = root;
        this.f278865b = server;
        aj0.c cVar = ((b8) server).f111318a.f111540c.f106920g;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = cVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) cVar : null;
        this.f278866c = k0Var != null ? (Space) k0Var.findViewById(R.id.qxq) : null;
        this.f278867d = "VisitorSingleBattleBarWidget_" + hashCode();
        View viewFindViewById = root.findViewById(R.id.ep2);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f278868e = viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.epf);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f278869f = viewFindViewById2;
        View viewFindViewById3 = root.findViewById(R.id.q9p);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f278870g = (ImageView) viewFindViewById3;
        View viewFindViewById4 = root.findViewById(R.id.epg);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById4;
        this.f278871h = textView;
        View viewFindViewById5 = root.findViewById(R.id.qva);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f278872i = (WeImageView) viewFindViewById5;
        this.f278873j = new e4(new i0(this), true);
        Context context = root.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        Object systemService = context.getSystemService("window");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        textView.setTextSize(1, (12.6f * displayMetrics.density) / context.getResources().getDisplayMetrics().density);
    }

    @Override // ja2.n0
    public void a(boolean z16) {
        e4 e4Var = this.f278873j;
        e4Var.d();
        e4Var.c(1000L, 1000L);
        xi0.l lVar = xi0.m.f423963a;
        h4 h4Var = ((d4) ((b8) this.f278865b).a().a(d4.class)).Y;
        this.f278871h.setText(lVar.b(h4Var != null ? h4Var.f334436c : 0, ":"));
        this.f278872i.setVisibility(0);
        h();
        if (!z16) {
            View view = this.f278869f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorSingleBattleBarWidget", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorSingleBattleBarWidget", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f278868e;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorSingleBattleBarWidget", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorSingleBattleBarWidget", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        setVisible(0);
    }

    @Override // ja2.n0
    public void b(int i16, boolean z16) {
        this.f278872i.setVisibility(8);
        View view = this.f278868e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorSingleBattleBarWidget", "onBattleFinishPublicityCountDown", "(IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorSingleBattleBarWidget", "onBattleFinishPublicityCountDown", "(IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f278869f;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorSingleBattleBarWidget", "onBattleFinishPublicityCountDown", "(IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorSingleBattleBarWidget", "onBattleFinishPublicityCountDown", "(IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f278864a;
        TextView textView = this.f278871h;
        if (i16 < 10) {
            textView.setText(view3.getContext().getResources().getString(R.string.lzu) + " 0" + i16);
        } else {
            textView.setText(view3.getContext().getResources().getString(R.string.lzu) + ' ' + i16);
        }
        if (z16) {
            i();
        }
    }

    @Override // ja2.n0
    public void c() {
        h();
        this.f278872i.setVisibility(0);
        View view = this.f278869f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorSingleBattleBarWidget", "onStartBattleAnimateEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorSingleBattleBarWidget", "onStartBattleAnimateEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f278868e;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorSingleBattleBarWidget", "onStartBattleAnimateEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorSingleBattleBarWidget", "onStartBattleAnimateEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // ja2.n0
    public void d(boolean z16) {
        StringBuilder sb6 = new StringBuilder("battleEnd curBattle:");
        ia2.e eVar = this.f278865b;
        sb6.append(((d4) ((b8) eVar).a().a(d4.class)).Y);
        m2.j(this.f278867d, sb6.toString(), null);
        this.f278871h.setText(xi0.m.f423963a.b(0, ":"));
        this.f278873j.d();
        if (((d4) ((b8) eVar).a().a(d4.class)).Y == null || z16) {
            return;
        }
        h();
    }

    @Override // ja2.n0
    public void e() {
        ah0.v.V(new j0(this));
    }

    @Override // ja2.n0
    public void f() {
        m2.j(this.f278867d, "onAnimationStart status:", null);
    }

    @Override // ja2.n0
    public View g() {
        return this.f278864a;
    }

    public final void h() {
        b8 b8Var = (b8) this.f278865b;
        h4 h4Var = ((d4) b8Var.a().a(d4.class)).Y;
        if (h4Var != null) {
            z52.h hVarE = w6.f335063a.e(h4Var.f334442i);
            int i16 = h4Var.f334441h;
            ImageView imageView = this.f278870g;
            if (i16 != 1) {
                imageView.setVisibility(8);
                return;
            }
            if (((d4) b8Var.a().a(d4.class)).f443706s.size() != 1) {
                imageView.setVisibility(8);
                return;
            }
            imageView.setVisibility(0);
            m1 m1Var = new m1((ij0.e) ((oh5.n) ((p3) ((r4) d05.u.f207372a.e(f5.class).c(r4.class))).H).getValue());
            String str = hVarE != null ? hVarE.field_thumbnailFileUrl : null;
            if (str == null) {
                str = "";
            }
            ((gj0.b) m1Var.a(new z3(str, f40.f119622f))).c(imageView);
        }
    }

    public final void i() {
        this.f278873j.d();
        View view = this.f278869f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorSingleBattleBarWidget", "onBattleCreated", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorSingleBattleBarWidget", "onBattleCreated", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f278868e;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorSingleBattleBarWidget", "onBattleCreated", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorSingleBattleBarWidget", "onBattleCreated", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f278872i.setVisibility(8);
        this.f278871h.setText("PK" + this.f278864a.getContext().getResources().getString(R.string.lzt));
        h();
        setVisible(0);
    }

    @Override // ja2.n0
    public void reset() {
        this.f278873j.d();
        View view = this.f278869f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorSingleBattleBarWidget", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorSingleBattleBarWidget", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f278868e;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorSingleBattleBarWidget", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorSingleBattleBarWidget", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f278872i.setVisibility(8);
        this.f278871h.setText("PK" + this.f278864a.getContext().getResources().getString(R.string.lzt));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x003a  */
    @Override // ja2.n0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setVisible(int r13) {
        /*
            r12 = this;
            android.view.View r0 = r12.f278864a
            android.content.Context r1 = r0.getContext()
            boolean r1 = r1 instanceof androidx.appcompat.app.AppCompatActivity
            if (r1 == 0) goto L3a
            android.content.Context r0 = r0.getContext()
            java.lang.String r1 = "getContext(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            d05.z r1 = d05.z.f207384a
            boolean r2 = r0 instanceof androidx.appcompat.app.AppCompatActivity
            if (r2 == 0) goto L2e
            androidx.appcompat.app.AppCompatActivity r0 = (androidx.appcompat.app.AppCompatActivity) r0
            d05.v r0 = r1.a(r0)
            java.lang.Class<bd2.v> r1 = bd2.v.class
            androidx.lifecycle.c1 r0 = r0.a(r1)
            bd2.v r0 = (bd2.v) r0
            boolean r0 = r0.f14521e
            if (r0 == 0) goto L3a
            r0 = 8
            goto L3b
        L2e:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            java.lang.String r0 = r0.toString()
            r13.<init>(r0)
            throw r13
        L3a:
            r0 = r13
        L3b:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "battle setVisible: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = r12.f278867d
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r3)
            android.view.View r1 = r12.f278864a
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.ThreadLocal r4 = je0.c.f279565a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.add(r0)
            java.util.Collections.reverse(r2)
            java.lang.Object[] r5 = r2.toArray()
            java.lang.String r6 = "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorSingleBattleBarWidget"
            java.lang.String r7 = "setVisible"
            java.lang.String r8 = "(I)V"
            java.lang.String r9 = "android/view/View_EXEC_"
            java.lang.String r10 = "setVisibility"
            java.lang.String r11 = "(I)V"
            r4 = r1
            ie0.a.d(r4, r5, r6, r7, r8, r9, r10, r11)
            r0 = 0
            java.lang.Object r2 = r2.get(r0)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r1.setVisibility(r2)
            java.lang.String r5 = "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorSingleBattleBarWidget"
            java.lang.String r6 = "setVisible"
            java.lang.String r7 = "(I)V"
            java.lang.String r8 = "android/view/View_EXEC_"
            java.lang.String r9 = "setVisibility"
            java.lang.String r10 = "(I)V"
            r4 = r1
            ie0.a.f(r4, r5, r6, r7, r8, r9, r10)
            android.widget.Space r1 = r12.f278866c
            if (r1 == 0) goto L9c
            android.view.ViewGroup$LayoutParams r3 = r1.getLayoutParams()
        L9c:
            if (r3 != 0) goto L9f
            goto Lab
        L9f:
            if (r13 != 0) goto La9
            android.content.Context r13 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r0 = 20
            int r0 = is4.a.b(r13, r0)
        La9:
            r3.height = r0
        Lab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ja2.k0.setVisible(int):void");
    }
}
