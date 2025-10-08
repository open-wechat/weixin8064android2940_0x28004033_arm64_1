package ja2;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.b8;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import qb2.h4;
import wq4.fv1;
import wq4.o76;
import zd2.d4;
import zd2.p2;
import zd2.v0;
import zd2.x0;

/* loaded from: classes3.dex */
public final class m0 extends o {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(View root, ia2.e server) {
        super(root, server);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(server, "server");
    }

    @Override // ja2.n0
    public void a(boolean z16) {
        View view = this.f278889i;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleCustomBarWidget", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleCustomBarWidget", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        e4 e4Var = this.f278906z;
        e4Var.d();
        e4Var.c(1000L, 1000L);
        xi0.l lVar = xi0.m.f423963a;
        h4 h4Var = ((d4) ((b8) this.f278882b).a().a(d4.class)).Y;
        this.f278898r.setText(lVar.b(h4Var != null ? h4Var.f334436c : 0, ":"));
        h(false);
        i();
        View view2 = this.f278900t;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleCustomBarWidget", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleCustomBarWidget", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f278899s;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleCustomBarWidget", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleCustomBarWidget", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (z16) {
            View view4 = this.f278895o;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleCustomBarWidget", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleCustomBarWidget", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view5 = this.f278895o;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleCustomBarWidget", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleCustomBarWidget", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        v();
        if (z16) {
            View view6 = this.f278895o;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(4);
            Collections.reverse(arrayList6);
            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorTeamBattleBarWidget", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorTeamBattleBarWidget", "battleStart", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f278897q.setVisibility(0);
        setVisible(0);
    }

    @Override // ja2.n0
    public void b(int i16, boolean z16) {
        this.f278897q.setVisibility(8);
        t();
        View view = this.f278899s;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorTeamBattleBarWidget", "onBattleFinishPublicityCountDown", "(IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorTeamBattleBarWidget", "onBattleFinishPublicityCountDown", "(IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f278900t;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorTeamBattleBarWidget", "onBattleFinishPublicityCountDown", "(IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorTeamBattleBarWidget", "onBattleFinishPublicityCountDown", "(IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = this.f278898r;
        textView.setVisibility(0);
        View view3 = this.f278881a;
        if (i16 < 10) {
            textView.setText(view3.getContext().getResources().getString(R.string.lzu) + " 0" + i16);
        } else {
            textView.setText(view3.getContext().getResources().getString(R.string.lzu) + ' ' + i16);
        }
        if (z16) {
            u();
        }
    }

    @Override // ja2.o, ja2.n0
    public void d(boolean z16) {
        StringBuilder sb6 = new StringBuilder("battleEnd curBattle:");
        ia2.e eVar = this.f278882b;
        sb6.append(((d4) ((b8) eVar).a().a(d4.class)).Y);
        m2.j(this.f278883c, sb6.toString(), null);
        this.f278898r.setText(xi0.m.f423963a.b(0, ":"));
        this.f278906z.d();
        if (((d4) ((b8) eVar).a().a(d4.class)).Y != null) {
            i();
        }
    }

    @Override // ja2.o, ja2.n0
    public void e() {
        super.e();
        ah0.v.V(new l0(this));
    }

    @Override // ja2.o
    public void i() {
        super.i();
        setVisible(0);
        b8 b8Var = (b8) this.f278882b;
        h4 h4Var = ((d4) b8Var.a().a(d4.class)).Y;
        if (h4Var != null && h4Var.h()) {
            View view = this.f278889i;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorTeamBattleBarWidget", "showPkBarGroup", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorTeamBattleBarWidget", "showPkBarGroup", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            t();
        }
        aj0.c cVar = b8Var.f111318a.f111539b;
        aj0.b bVar = aj0.b.H3;
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_BATTLE_BAT_IS_SHOW", this.f278889i.getVisibility() == 0);
        cVar.statusChange(bVar, bundle);
    }

    @Override // ja2.o
    public Long l() {
        LinkedList list;
        o76 o76Var;
        LinkedList list2;
        h4 h4Var = ((d4) ((b8) this.f278882b).a().a(d4.class)).Y;
        Object obj = null;
        if (h4Var == null) {
            return null;
        }
        boolean z16 = true;
        fv1 fv1Var = (fv1) ph5.n0.Y(h4Var.f334443j, 1);
        long j16 = 0;
        if (!h4Var.g()) {
            int integer = (fv1Var == null || (list = fv1Var.getList(0)) == null || (o76Var = (o76) ph5.n0.Y(list, 0)) == null) ? 1 : o76Var.getInteger(2);
            if (integer != 4 && integer != 5 && integer != 8 && integer != 9) {
                z16 = false;
            }
            if (z16) {
                if (fv1Var != null) {
                    return Long.valueOf(fv1Var.getLong(3));
                }
                return 0L;
            }
            fv1 fv1Var2 = (fv1) ph5.n0.Y(h4Var.f334443j, 0);
            if (fv1Var2 != null) {
                return Long.valueOf(fv1Var2.getLong(3));
            }
            return 0L;
        }
        if (fv1Var != null && (list2 = fv1Var.getList(0)) != null) {
            synchronized (list2) {
                Iterator it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (kotlin.jvm.internal.o.b(((o76) next).getString(0), ((v0) ((b8) this.f278882b).a().a(v0.class)).f444185n)) {
                        obj = next;
                        break;
                    }
                }
            }
            obj = (o76) obj;
        }
        if (obj != null) {
            fv1 fv1Var3 = (fv1) ph5.n0.Y(h4Var.f334443j, 0);
            if (fv1Var3 != null) {
                j16 = fv1Var3.getLong(3);
            }
        } else if (fv1Var != null) {
            j16 = fv1Var.getLong(3);
        }
        return Long.valueOf(j16);
    }

    @Override // ja2.o
    public Long m() {
        LinkedList list;
        o76 o76Var;
        LinkedList list2;
        h4 h4Var = ((d4) ((b8) this.f278882b).a().a(d4.class)).Y;
        Object obj = null;
        if (h4Var == null) {
            return null;
        }
        fv1 fv1Var = (fv1) ph5.n0.Y(h4Var.f334443j, 0);
        long j16 = 0;
        if (!h4Var.g()) {
            if (((p2) ((b8) this.f278882b).a().a(p2.class)).Q3((fv1Var == null || (list = fv1Var.getList(0)) == null || (o76Var = (o76) ph5.n0.Y(list, 0)) == null) ? 1 : o76Var.getInteger(2))) {
                if (fv1Var != null) {
                    return Long.valueOf(fv1Var.getLong(3));
                }
                return 0L;
            }
            fv1 fv1Var2 = (fv1) ph5.n0.Y(h4Var.f334443j, 1);
            if (fv1Var2 != null) {
                return Long.valueOf(fv1Var2.getLong(3));
            }
            return 0L;
        }
        if (fv1Var != null && (list2 = fv1Var.getList(0)) != null) {
            synchronized (list2) {
                Iterator it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (kotlin.jvm.internal.o.b(((o76) next).getString(0), ((v0) ((b8) this.f278882b).a().a(v0.class)).f444185n)) {
                        obj = next;
                        break;
                    }
                }
            }
            obj = (o76) obj;
        }
        if (obj == null) {
            fv1 fv1Var3 = (fv1) ph5.n0.Y(h4Var.f334443j, 1);
            if (fv1Var3 != null) {
                j16 = fv1Var3.getLong(3);
            }
        } else if (fv1Var != null) {
            j16 = fv1Var.getLong(3);
        }
        return Long.valueOf(j16);
    }

    @Override // ja2.o
    public String n() {
        return "FinderLiveVisitorTeamBattleBarWidget";
    }

    @Override // ja2.o
    public boolean o() {
        ia2.e eVar = this.f278882b;
        h4 h4Var = ((d4) ((b8) eVar).a().a(d4.class)).Y;
        if (!(h4Var != null && h4Var.f334438e == 2)) {
            h4 h4Var2 = ((d4) ((b8) eVar).a().a(d4.class)).Y;
            if (!(h4Var2 != null && h4Var2.f334438e == 8)) {
                return true;
            }
        }
        return false;
    }

    @Override // ja2.o, ja2.n0
    public void reset() {
        super.reset();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void t() {
        /*
            r19 = this;
            r0 = r19
            ia2.e r1 = r0.f278882b
            r2 = r1
            com.tencent.mm.plugin.finder.live.widget.b8 r2 = (com.tencent.mm.plugin.finder.live.widget.b8) r2
            tb2.e r2 = r2.a()
            java.lang.Class<zd2.x0> r3 = zd2.x0.class
            androidx.lifecycle.c1 r2 = r2.a(r3)
            zd2.x0 r2 = (zd2.x0) r2
            boolean r2 = r2.S3()
            r3 = 0
            if (r2 != 0) goto L7e
            com.tencent.mm.plugin.finder.live.widget.b8 r1 = (com.tencent.mm.plugin.finder.live.widget.b8) r1
            tb2.e r1 = r1.a()
            java.lang.Class<zd2.d4> r2 = zd2.d4.class
            androidx.lifecycle.c1 r1 = r1.a(r2)
            zd2.d4 r1 = (zd2.d4) r1
            qb2.h4 r1 = r1.Y
            if (r1 == 0) goto L34
            boolean r1 = r1.g()
            r2 = 1
            if (r1 != r2) goto L34
            goto L35
        L34:
            r2 = r3
        L35:
            if (r2 == 0) goto L38
            goto L7e
        L38:
            android.view.View r1 = r0.f278889i
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.ThreadLocal r4 = je0.c.f279565a
            r4 = 4
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r2.add(r4)
            java.util.Collections.reverse(r2)
            java.lang.Object[] r5 = r2.toArray()
            java.lang.String r6 = "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorTeamBattleBarWidget"
            java.lang.String r7 = "onBattleBarGroupInvisible"
            java.lang.String r8 = "()V"
            java.lang.String r9 = "android/view/View_EXEC_"
            java.lang.String r10 = "setVisibility"
            java.lang.String r11 = "(I)V"
            r4 = r1
            ie0.a.d(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r2 = r2.get(r3)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r1.setVisibility(r2)
            java.lang.String r5 = "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorTeamBattleBarWidget"
            java.lang.String r6 = "onBattleBarGroupInvisible"
            java.lang.String r7 = "()V"
            java.lang.String r8 = "android/view/View_EXEC_"
            java.lang.String r9 = "setVisibility"
            java.lang.String r10 = "(I)V"
            r4 = r1
            ie0.a.f(r4, r5, r6, r7, r8, r9, r10)
            goto Lc4
        L7e:
            android.view.View r1 = r0.f278889i
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.ThreadLocal r4 = je0.c.f279565a
            r4 = 8
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r2.add(r4)
            java.util.Collections.reverse(r2)
            java.lang.Object[] r12 = r2.toArray()
            java.lang.String r13 = "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorTeamBattleBarWidget"
            java.lang.String r14 = "onBattleBarGroupInvisible"
            java.lang.String r15 = "()V"
            java.lang.String r16 = "android/view/View_EXEC_"
            java.lang.String r17 = "setVisibility"
            java.lang.String r18 = "(I)V"
            r11 = r1
            ie0.a.d(r11, r12, r13, r14, r15, r16, r17, r18)
            java.lang.Object r2 = r2.get(r3)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r1.setVisibility(r2)
            java.lang.String r12 = "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorTeamBattleBarWidget"
            java.lang.String r13 = "onBattleBarGroupInvisible"
            java.lang.String r14 = "()V"
            java.lang.String r15 = "android/view/View_EXEC_"
            java.lang.String r16 = "setVisibility"
            java.lang.String r17 = "(I)V"
            r11 = r1
            ie0.a.f(r11, r12, r13, r14, r15, r16, r17)
        Lc4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ja2.m0.t():void");
    }

    public final void u() {
        this.f278906z.d();
        View view = this.f278899s;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorTeamBattleBarWidget", "showInOnCreateMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorTeamBattleBarWidget", "showInOnCreateMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f278900t;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorTeamBattleBarWidget", "showInOnCreateMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorTeamBattleBarWidget", "showInOnCreateMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f278895o;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorTeamBattleBarWidget", "showInOnCreateMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorTeamBattleBarWidget", "showInOnCreateMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        i();
        this.f278897q.setVisibility(8);
        t();
        this.f278898r.setText("PK" + this.f278881a.getContext().getResources().getString(R.string.lzt));
        setVisible(0);
        v();
    }

    public final void v() {
        boolean zS3 = ((x0) ((b8) this.f278882b).a().a(x0.class)).S3();
        View view = this.f278895o;
        if (zS3) {
            view.setBackgroundResource(R.drawable.crz);
        } else {
            view.setBackgroundResource(R.drawable.cik);
        }
    }
}
