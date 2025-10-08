package d35;

import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.repairer.config.newlife.RepairerConfigNewLifeDebugSwitch1;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes.dex */
public final class l2 extends rb3.b {

    /* renamed from: d */
    public final oh5.g f207911d;

    /* renamed from: e */
    public final oh5.g f207912e;

    /* renamed from: f */
    public final oh5.g f207913f;

    /* renamed from: g */
    public final oh5.g f207914g;

    /* renamed from: h */
    public pb3.t0 f207915h;

    /* renamed from: i */
    public final oh5.g f207916i;

    /* renamed from: m */
    public List f207917m;

    /* renamed from: n */
    public final d75.i f207918n;

    /* renamed from: o */
    public final s1 f207919o;

    /* renamed from: p */
    public final oh5.g f207920p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f207911d = oh5.h.a(new i2(this));
        this.f207912e = oh5.h.a(new k2(activity));
        this.f207913f = oh5.h.a(new q1(this));
        this.f207914g = oh5.h.a(new z1(activity));
        this.f207916i = oh5.h.a(new h2(this, activity));
        long j16 = v55.c1.f378898a.g(new RepairerConfigNewLifeDebugSwitch1()) == 1 ? 5000L : 250L;
        d75.i iVar = new d75.i(new r1(this));
        iVar.f7810d = j16;
        iVar.f7811e = j16;
        iVar.f7809c = j16;
        iVar.f7812f = 0L;
        this.f207918n = iVar;
        this.f207919o = new s1();
        this.f207920p = oh5.h.a(new w1(this));
    }

    public static final void J3(l2 l2Var, Intent intent) {
        int intExtra = l2Var.getActivity().getIntent().getIntExtra("max_limit_num", -1);
        if (intExtra > 0) {
            intent.putExtra("max_limit_num", intExtra);
        }
        int intExtra2 = l2Var.getActivity().getIntent().getIntExtra("Select_Conv_Type", -1);
        if (intExtra2 >= 0) {
            intent.putExtra("Select_Conv_Type", intExtra2);
        }
    }

    public final void K3() {
        int iX;
        int iX2;
        View viewFindViewByPosition;
        ft4.f stateCenter;
        x25.l0 l0Var;
        pb3.t0 t0Var = this.f207915h;
        if (t0Var == null) {
            return;
        }
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if ((baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null || (l0Var = (x25.l0) stateCenter.getState()) == null) ? false : l0Var.f419612q) {
            if (this.f207918n.A != null) {
                return;
            }
            RecyclerView.LayoutManager layoutManager = N3().k().getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int iY = linearLayoutManager.y();
            int iW = linearLayoutManager.w();
            if (iY == -1 || iW == -1 || iW > iY) {
                return;
            }
            ArrayList arrayList = t0Var.H.f143239o;
            if (!arrayList.isEmpty() && arrayList.size() > (iX2 = iY - (iX = t0Var.X()))) {
                int i16 = Integer.MAX_VALUE;
                if (iW <= iY) {
                    while (true) {
                        int i17 = iW - iX;
                        if (i17 >= 0 && arrayList.size() > i17 && kotlin.jvm.internal.o.b(((s25.j) arrayList.get(i17)).f351530f, "message_fold")) {
                            i16 = iW;
                        }
                        if (iW == iY) {
                            break;
                        } else {
                            iW++;
                        }
                    }
                }
                t25.c cVar = ((s25.j) arrayList.get(iX2)).f351532h;
                kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type T of com.tencent.mm.ui.mvvm.item.SelectContactListItem.getItemExtension");
                w25.e eVar = (w25.e) cVar;
                if (i16 > iY) {
                    z = eVar.f388683g;
                } else if (i16 == iY && (viewFindViewByPosition = linearLayoutManager.findViewByPosition(i16)) != null) {
                    Rect rect = new Rect();
                    viewFindViewByPosition.getGlobalVisibleRect(rect);
                    z = !(rect.height() >= viewFindViewByPosition.getHeight());
                    rect.toString();
                    rect.height();
                    rect.width();
                    viewFindViewByPosition.getHeight();
                    viewFindViewByPosition.getWidth();
                }
                R3(z);
            }
        }
    }

    public final void L3(Intent intent, int i16) {
        String stringExtra;
        if (intent == null || (stringExtra = intent.getStringExtra("Select_Conv_User")) == null) {
            return;
        }
        List listB0 = wk5.n0.b0(stringExtra, new String[]{","}, false, 0, 6, null);
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            LinkedList linkedList = new LinkedList(listB0);
            ah0.v.c0(linkedList, o1.f207936d);
            int i17 = i16 == 2306836 ? 2 : 1;
            if (!((x25.l0) fVarD3.getState()).e()) {
                fVarD3.v(new x25.a0(linkedList, -1));
                return;
            }
            x25.k0 k0Var = new x25.k0(linkedList, -1);
            k0Var.f419602c = i17;
            fVarD3.v(k0Var);
        }
    }

    public final LinearLayout M3() {
        return (LinearLayout) ((oh5.n) this.f207913f).getValue();
    }

    public final hl.i1 N3() {
        return (hl.i1) ((oh5.n) this.f207911d).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void O3() {
        /*
            Method dump skipped, instructions count: 494
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d35.l2.O3():void");
    }

    public final boolean P3() {
        ft4.f stateCenter;
        x25.l0 l0Var;
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null || (l0Var = (x25.l0) stateCenter.getState()) == null) {
            return false;
        }
        return l0Var.f419613r;
    }

    public final void Q3(List list) {
        ft4.f stateCenter;
        if (list != null) {
            BaseMvvmActivity baseMvvmActivityC3 = C3();
            x25.l0 l0Var = (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) ? null : (x25.l0) stateCenter.getState();
            if (l0Var != null) {
                l0Var.f419614s = list.size();
            }
        }
        this.f207917m = list;
    }

    public final void R3(boolean z16) {
        int visibility = M3().getVisibility();
        M3().setVisibility(z16 ? 0 : 8);
        if (visibility != M3().getVisibility()) {
            M3().post(new j2(this));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void S3() {
        /*
            r6 = this;
            hl.i1 r0 = r6.N3()
            com.tencent.mm.view.recyclerview.WxRecyclerView r0 = r0.k()
            java.lang.String r1 = "getSelectContactRv(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            com.tencent.mm.plugin.mvvmlist.MvvmList r0 = pb3.u0.a(r0)
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L40
            java.util.ArrayList r0 = r0.f143239o
            if (r0 == 0) goto L40
            java.util.Iterator r0 = r0.iterator()
        L1d:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L38
            java.lang.Object r3 = r0.next()
            r4 = r3
            s25.j r4 = (s25.j) r4
            int r4 = r4.f351529e
            s25.h r5 = s25.j.G
            int r5 = s25.j.W
            if (r4 != r5) goto L34
            r4 = 1
            goto L35
        L34:
            r4 = r1
        L35:
            if (r4 == 0) goto L1d
            goto L39
        L38:
            r3 = r2
        L39:
            s25.j r3 = (s25.j) r3
            if (r3 == 0) goto L40
            t25.c r0 = r3.f351532h
            goto L41
        L40:
            r0 = r2
        L41:
            boolean r3 = r0 instanceof w25.c
            if (r3 == 0) goto L48
            r2 = r0
            w25.c r2 = (w25.c) r2
        L48:
            if (r2 == 0) goto L68
            boolean r0 = r6.P3()
            r2.f388674i = r0
            com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity r0 = r6.C3()
            if (r0 == 0) goto L66
            ft4.f r0 = r0.getStateCenter()
            if (r0 == 0) goto L66
            ft4.a r0 = r0.getState()
            x25.l0 r0 = (x25.l0) r0
            if (r0 == 0) goto L66
            int r1 = r0.f419614s
        L66:
            r2.f388675j = r1
        L68:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d35.l2.S3():void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 2306836 && i17 == -1 && intent != null) {
            L3(intent, 2306836);
        } else if (i16 == 2306837 && i17 == -1 && intent != null) {
            L3(intent, 2306837);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        ft4.f stateCenter2;
        x25.l0 l0Var;
        StringBuilder sb6 = new StringBuilder("onCreate() called isHasPlaceTopFoldFlowBtn:");
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        sb6.append((baseMvvmActivityC3 == null || (stateCenter2 = baseMvvmActivityC3.getStateCenter()) == null || (l0Var = (x25.l0) stateCenter2.getState()) == null) ? false : l0Var.f419612q);
        sb6.append(" isPlaceTopFoldStatus:");
        sb6.append(P3());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactMainRecycleViewUIC", sb6.toString(), null);
        BaseMvvmActivity baseMvvmActivityC32 = C3();
        if (baseMvvmActivityC32 == null || (stateCenter = baseMvvmActivityC32.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new f2(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
    }
}
