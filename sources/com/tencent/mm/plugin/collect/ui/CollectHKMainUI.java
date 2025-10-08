package com.tencent.mm.plugin.collect.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.wallet_core.model.c2;
import ep1.t1;
import hp1.k0;
import hp1.l0;
import hp1.m0;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import nt0.w1;
import rg0.j1;

/* loaded from: classes10.dex */
public class CollectHKMainUI extends CollectMainUI {

    /* renamed from: b2, reason: collision with root package name */
    public boolean f90967b2 = false;

    @Override // com.tencent.mm.plugin.collect.ui.CollectMainUI, com.tencent.mm.wallet_core.ui.WalletPreferenceUI
    public boolean N6(int i16, int i17, String str, n1 n1Var) {
        if (n1Var instanceof t1) {
            t1 t1Var = (t1) n1Var;
            if (i16 != 0 || i17 != 0) {
                m2.e("MicroMsg.CollectHKMainUI", "net error: %s", n1Var);
            } else if (t1Var.f222843f == 0) {
                this.M = t1Var.f222845h;
                this.N = t1Var.f222856v;
                this.P = t1Var.f222853s;
                g7();
                if (x8.K0(t1Var.f222851q)) {
                    this.f90998y1.setVisibility(8);
                } else {
                    this.f90990v1.setText(t1Var.f222851q);
                    this.f90998y1.setOnClickListener(new l0(this, t1Var));
                    this.f90998y1.setVisibility(0);
                }
                if (x8.K0(t1Var.f222854t)) {
                    this.I.setVisibility(8);
                } else {
                    this.f90969J.setText(t1Var.f222854t);
                    this.f90969J.setOnClickListener(new m0(this, t1Var));
                    this.I.setVisibility(0);
                }
                return true;
            }
            if (!this.f90967b2) {
                return true;
            }
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.collect.ui.CollectMainUI
    public void S6() {
        j1.i();
        this.M = (String) j1.u().d().m(y2.USERINFO_WALLET_HK_PAY_URL_STRING, "");
        t1 t1Var = new t1(0, w1.n());
        if (!x8.K0(this.M)) {
            M6().d(t1Var, false);
            return;
        }
        m2.j("MicroMsg.CollectHKMainUI", "force load payurl", null);
        this.f90967b2 = true;
        M6().d(t1Var, true);
    }

    @Override // com.tencent.mm.plugin.collect.ui.CollectMainUI
    public String W6() {
        if (x8.K0(this.P)) {
            this.P = c2.b();
        }
        return this.P;
    }

    @Override // com.tencent.mm.plugin.collect.ui.CollectMainUI
    public String a7() {
        return this.N;
    }

    @Override // com.tencent.mm.plugin.collect.ui.CollectMainUI
    public void b7() {
        ImageView imageView = (ImageView) this.B.findViewById(R.id.f40460c42);
        ImageView imageView2 = (ImageView) this.B.findViewById(R.id.c3t);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        layoutParams.topMargin = 0;
        layoutParams.bottomMargin = 0;
        layoutParams.addRule(13);
        imageView2.setLayoutParams(layoutParams);
        if (k2.d().equals("zh_HK")) {
            imageView.setImageResource(R.raw.collect_top_logo_hk_traditional);
            imageView2.setImageResource(R.raw.collect_bottom_logo_hk_traditional);
        } else {
            imageView.setImageResource(R.raw.collect_top_logo_hk);
            imageView2.setImageResource(R.raw.collect_bottom_logo_hk);
        }
    }

    @Override // com.tencent.mm.plugin.collect.ui.CollectMainUI
    public void f7() {
        super.f7();
        if (this.W) {
            View viewFindViewById = findViewById(R.id.c3d);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/collect/ui/CollectHKMainUI", "refreshQRCodeArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(viewFindViewById, "com/tencent/mm/plugin/collect/ui/CollectHKMainUI", "refreshQRCodeArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewFindViewById2 = findViewById(R.id.c3d);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/collect/ui/CollectHKMainUI", "refreshQRCodeArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(viewFindViewById2, "com/tencent/mm/plugin/collect/ui/CollectHKMainUI", "refreshQRCodeArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.collect.ui.CollectMainUI, com.tencent.mm.wallet_core.ui.WalletPreferenceUI, com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f90998y1.setVisibility(8);
        View viewFindViewById = findViewById(R.id.c3d);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/collect/ui/CollectHKMainUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(viewFindViewById, "com/tencent/mm/plugin/collect/ui/CollectHKMainUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = findViewById(R.id.c4j);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/collect/ui/CollectHKMainUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(viewFindViewById2, "com/tencent/mm/plugin/collect/ui/CollectHKMainUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        M6().c(1335);
        addIconOptionMenu(0, R.drawable.chy, new k0(this));
        k7();
    }

    @Override // com.tencent.mm.plugin.collect.ui.CollectMainUI, com.tencent.mm.wallet_core.ui.WalletPreferenceUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        M6().i(1335);
    }
}
