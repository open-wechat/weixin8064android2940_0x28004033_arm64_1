package com.tencent.mm.plugin.backup.roambackup.ui.pkg;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.plugin.backup.roambackup.q0;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CheckPackageContentUI;
import com.tencent.mm.plugin.backup.roambackup.x1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.n;
import ph5.g0;
import sh1.a0;
import sh1.b0;
import sh1.c0;
import sh1.m0;
import sh1.n0;
import sh1.o0;
import sh1.p0;
import sh1.t0;
import sh1.u0;
import sh1.w;
import sh1.z;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/backup/roambackup/ui/pkg/CheckPackageContentUI;", "Lcom/tencent/mm/ui/MMWizardActivity;", "<init>", "()V", "sh1/s", "sh1/w", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class CheckPackageContentUI extends MMWizardActivity {

    /* renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f87380x = 0;

    /* renamed from: h, reason: collision with root package name */
    public LinearLayout f87383h;

    /* renamed from: i, reason: collision with root package name */
    public Spinner f87384i;

    /* renamed from: m, reason: collision with root package name */
    public RecyclerView f87385m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f87386n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f87387o;

    /* renamed from: p, reason: collision with root package name */
    public Button f87388p;

    /* renamed from: q, reason: collision with root package name */
    public w f87389q;

    /* renamed from: r, reason: collision with root package name */
    public com.tencent.wechat.aff.affroam.g f87390r;

    /* renamed from: t, reason: collision with root package name */
    public r3 f87392t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f87393u;

    /* renamed from: f, reason: collision with root package name */
    public final String f87381f = "MicroMsg.CheckBaoContentUI";

    /* renamed from: g, reason: collision with root package name */
    public long f87382g = -1;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f87391s = oh5.h.a(new b0(this));

    /* renamed from: v, reason: collision with root package name */
    public final ArrayList f87394v = new ArrayList();

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f87395w = oh5.h.a(new u0(this));

    public static final void Q6(CheckPackageContentUI checkPackageContentUI, List list, int i16) {
        checkPackageContentUI.getClass();
        if (i16 != 0) {
            if (i16 != 1) {
                return;
            }
            if (list.size() > 1) {
                g0.t(list, new z());
            }
        } else if (list.size() > 1) {
            g0.t(list, new a0());
        }
        w wVar = checkPackageContentUI.f87389q;
        if (wVar != null) {
            wVar.notifyDataSetChanged();
        } else {
            o.o("conversationAdapter");
            throw null;
        }
    }

    public static final void R6(CheckPackageContentUI checkPackageContentUI, CharSequence charSequence, CharSequence charSequence2, String str, View.OnClickListener onClickListener) {
        LinearLayout linearLayout = checkPackageContentUI.f87383h;
        if (linearLayout == null) {
            o.o("mainContentLl");
            throw null;
        }
        linearLayout.setVisibility(8);
        checkPackageContentUI.T6().setVisibility(0);
        boolean z16 = true;
        checkPackageContentUI.f87393u = true;
        ((TextView) checkPackageContentUI.T6().findViewById(R.id.rgi)).setText(charSequence);
        if (charSequence2 != null && charSequence2.length() != 0) {
            z16 = false;
        }
        if (z16) {
            ((TextView) checkPackageContentUI.T6().findViewById(R.id.rgg)).setVisibility(8);
        } else {
            TextView textView = (TextView) checkPackageContentUI.T6().findViewById(R.id.rgg);
            textView.setVisibility(0);
            textView.setText(charSequence2);
        }
        Button button = (Button) checkPackageContentUI.T6().findViewById(R.id.rgf);
        if (str != null) {
            button.setText(str);
        } else {
            button.setText(R.string.m77);
        }
        if (onClickListener != null) {
            button.setOnClickListener(onClickListener);
        } else {
            button.setOnClickListener(new t0(checkPackageContentUI));
        }
    }

    public final void S6() {
        finish();
        overridePendingTransition(R.anim.f34574q, R.anim.f34702dd);
    }

    public final LinearLayout T6() {
        return (LinearLayout) ((n) this.f87391s).getValue();
    }

    public final void U6() {
        LinearLayout linearLayout = this.f87383h;
        if (linearLayout == null) {
            o.o("mainContentLl");
            throw null;
        }
        linearLayout.setVisibility(0);
        r3 r3Var = this.f87392t;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        this.f87392t = r3.g(this, getString(R.string.mwe), true, 3, new c0(this));
        ((rd5.t0) rd5.t0.f344539d).p(new sh1.g0(this));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dxe;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        S6();
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.mvn);
        setBackBtnVisible(false);
        getController().y0(getString(R.string.mvh), new Runnable() { // from class: sh1.l0
            @Override // java.lang.Runnable
            public final void run() {
                int i16 = CheckPackageContentUI.f87380x;
                this.f356297d.S6();
            }
        });
        setBounceEnabled(false);
        m2.j("MicroMsg.RoamReport28098", "start simple report for pageAction=" + x1.S, null);
        RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct = new RoamBackupRecoverReport28098Struct();
        roamBackupRecoverReport28098Struct.f57142d = 9L;
        roamBackupRecoverReport28098Struct.f57143e = 1L;
        roamBackupRecoverReport28098Struct.k();
        long longExtra = getIntent().getLongExtra("packageId", -1L);
        this.f87382g = longExtra;
        if (longExtra < 0) {
            m2.e(this.f87381f, "Invalid package id = " + this.f87382g, null);
            S6();
            return;
        }
        View viewFindViewById = findViewById(R.id.f42569rz1);
        o.f(viewFindViewById, "findViewById(...)");
        this.f87383h = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.f42571rz3);
        o.f(viewFindViewById2, "findViewById(...)");
        Spinner spinner = (Spinner) viewFindViewById2;
        this.f87384i = spinner;
        spinner.setAdapter((SpinnerAdapter) ((n) this.f87395w).getValue());
        Spinner spinner2 = this.f87384i;
        if (spinner2 == null) {
            o.o("typeSpinner");
            throw null;
        }
        spinner2.setOnItemSelectedListener(new m0(this));
        View viewFindViewById3 = findViewById(R.id.f40854rk3);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f87385m = (RecyclerView) viewFindViewById3;
        this.f87389q = new w();
        RecyclerView recyclerView = this.f87385m;
        if (recyclerView == null) {
            o.o("recyclerView");
            throw null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView2 = this.f87385m;
        if (recyclerView2 == null) {
            o.o("recyclerView");
            throw null;
        }
        w wVar = this.f87389q;
        if (wVar == null) {
            o.o("conversationAdapter");
            throw null;
        }
        recyclerView2.setAdapter(wVar);
        w wVar2 = this.f87389q;
        if (wVar2 == null) {
            o.o("conversationAdapter");
            throw null;
        }
        wVar2.f356422g = new n0(this);
        View viewFindViewById4 = findViewById(R.id.f42570rz2);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f87386n = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.f42568rz0);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f87387o = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.ryz);
        o.f(viewFindViewById6, "findViewById(...)");
        Button button = (Button) viewFindViewById6;
        this.f87388p = button;
        button.setEnabled(false);
        TextView textView = this.f87386n;
        if (textView == null) {
            o.o("selectAllTv");
            throw null;
        }
        textView.setOnClickListener(new o0(this));
        Button button2 = this.f87388p;
        if (button2 != null) {
            button2.setOnClickListener(new p0(this));
        } else {
            o.o("deleteBtn");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.wechat.aff.affroam.g gVarK = q0.f87256a.k(this.f87382g);
        if (gVarK != null) {
            this.f87390r = gVarK;
            U6();
            return;
        }
        m2.e(this.f87381f, "Fail to get package by id = " + this.f87382g, null);
        S6();
    }
}
