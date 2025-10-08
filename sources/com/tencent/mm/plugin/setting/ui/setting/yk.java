package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class yk implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsSelectBgUI f152241d;

    public yk(SettingsSelectBgUI settingsSelectBgUI) {
        this.f152241d = settingsSelectBgUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsSelectBgUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        SettingsSelectBgUI settingsSelectBgUI = this.f152241d;
        if (i16 == 0) {
            SettingsSelectBgUI.K6(settingsSelectBgUI, -2);
            settingsSelectBgUI.f151247f.q();
            if (!settingsSelectBgUI.f151251m) {
                settingsSelectBgUI.setResult(-1);
                settingsSelectBgUI.finish();
            }
            ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsSelectBgUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        if (i16 == 1) {
            SettingsSelectBgUI.K6(settingsSelectBgUI, 0);
            settingsSelectBgUI.f151247f.q();
            if (!settingsSelectBgUI.f151251m) {
                settingsSelectBgUI.setResult(-1);
                settingsSelectBgUI.finish();
            }
            ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsSelectBgUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        if (!rg0.j1.u().l()) {
            co.a.makeText(settingsSelectBgUI, R.string.f48866iy3, 1).show();
            ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsSelectBgUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        mv0.i0 i0Var = (mv0.i0) adapterView.getItemAtPosition(i16 - 2);
        if (i0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsSelectBgUI", "onItemClick fail, info is null, position = " + i16, null);
            ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsSelectBgUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        int i17 = i0Var.f307248f;
        if (i17 == 1 || i17 == 2) {
            SettingsSelectBgUI.K6(settingsSelectBgUI, i0Var.f307243a);
            if (settingsSelectBgUI.f151251m) {
                i0Var.f307248f = 1;
                ((cx.c) ((dx.n) bv4.n0.c(dx.n.class))).getClass();
                mv0.j0 j0VarFa = mv0.r0.fa();
                j0VarFa.getClass();
                j0VarFa.e0(i0Var.f307249g);
                i0Var.f307248f = 1;
                j0VarFa.d1(i0Var);
            } else {
                settingsSelectBgUI.f151247f.q();
            }
            if (!settingsSelectBgUI.f151251m) {
                settingsSelectBgUI.setResult(-1);
                settingsSelectBgUI.finish();
            }
        } else if (i17 == 3) {
            dx.o oVar = settingsSelectBgUI.f151249h;
            if (oVar != null && ((mv0.f0) oVar).f307225f == i0Var.f307243a) {
                rg0.j1.d().d((com.tencent.mm.modelbase.n1) settingsSelectBgUI.f151249h);
                ((cx.c) ((dx.n) bv4.n0.c(dx.n.class))).getClass();
                mv0.r0.fa().S0(((mv0.f0) settingsSelectBgUI.f151249h).f307225f, 1);
                settingsSelectBgUI.L6(settingsSelectBgUI.f151250i);
            }
            int i18 = i0Var.f307243a;
            List list = settingsSelectBgUI.f151250i;
            settingsSelectBgUI.getClass();
            ArrayList arrayList2 = (ArrayList) list;
            Iterator it = arrayList2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                dx.o oVar2 = (dx.o) it.next();
                mv0.f0 f0Var = (mv0.f0) oVar2;
                if (f0Var.f307225f == i18) {
                    ((cx.c) ((dx.n) bv4.n0.c(dx.n.class))).getClass();
                    mv0.r0.fa().S0(f0Var.f307225f, 1);
                    arrayList2.remove(oVar2);
                    break;
                }
            }
            ((cx.c) ((dx.n) bv4.n0.c(dx.n.class))).getClass();
            mv0.j0 j0VarFa2 = mv0.r0.fa();
            i0Var.f307248f = 4;
            j0VarFa2.d1(i0Var);
            new xk(this, j0VarFa2, i0Var.f307243a).sendEmptyMessageDelayed(0, 1000L);
        } else if (i17 == 4) {
            ((cx.c) ((dx.n) bv4.n0.c(dx.n.class))).getClass();
            mv0.r0.fa().S0(i0Var.f307243a, 1);
        } else if (i17 == 5) {
            if (settingsSelectBgUI.f151249h == null) {
                dx.n nVar = (dx.n) bv4.n0.c(dx.n.class);
                int i19 = i0Var.f307243a;
                ((cx.c) nVar).getClass();
                settingsSelectBgUI.f151249h = new mv0.f0(i19, 1);
                rg0.j1.d().g((com.tencent.mm.modelbase.n1) settingsSelectBgUI.f151249h);
            } else {
                List list2 = settingsSelectBgUI.f151250i;
                dx.n nVar2 = (dx.n) bv4.n0.c(dx.n.class);
                int i26 = i0Var.f307243a;
                ((cx.c) nVar2).getClass();
                ((ArrayList) list2).add(new mv0.f0(i26, 1));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsSelectBgUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
