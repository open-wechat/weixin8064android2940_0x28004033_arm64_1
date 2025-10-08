package com.tencent.mm.plugin.account.bind.ui;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.autogen.events.BindQQEvent;
import com.tencent.mm.autogen.events.UpdateLocalVerifySwitchEvent;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.h9;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.mm.ui.ic;
import com.tencent.mm.ui.widget.dialog.g0;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import dl.wz;
import nt0.w1;
import nz0.i;
import nz0.k;
import qo4.q1;
import qz0.g5;
import qz0.j5;
import qz0.k5;
import r53.i3;
import rg0.j1;
import rj.v;
import rt.a0;
import tw4.e1;
import ur.d;
import vr.v1;
import yz0.e;

/* loaded from: classes7.dex */
public class StartUnbindQQ extends MMWizardActivity implements u0 {

    /* renamed from: m */
    public static final /* synthetic */ int f68860m = 0;

    /* renamed from: f */
    public View f68861f;

    /* renamed from: g */
    public g0 f68862g;

    /* renamed from: h */
    public r3 f68863h;

    /* renamed from: i */
    public String f68864i = null;

    public final boolean Q6() {
        new BindQQEvent().e();
        String str = "" + new v(x8.j1((Integer) j1.u().d().l(9, null), 0)) + "@qqim";
        ((h9) ((u1) ((i3) j1.s(i3.class))).Na()).e(str);
        ((u1) ((i3) j1.s(i3.class))).fa().k(str);
        ((w) ((a0) n0.c(a0.class))).getClass();
        b1.ma().t0(str);
        String str2 = w1.s() + "@qqim";
        ((w) ((a0) n0.c(a0.class))).getClass();
        b1.ma().t0(str2);
        ((w) ((a0) n0.c(a0.class))).getClass();
        b1.da().m(str, false);
        ((w) ((a0) n0.c(a0.class))).getClass();
        b1.da().m(str, true);
        ((w) ((a0) n0.c(a0.class))).getClass();
        b1.da().m(str2, false);
        ((w) ((a0) n0.c(a0.class))).getClass();
        b1.da().m(str2, true);
        ((i) ((e) n0.c(e.class))).getClass();
        j1.b().c();
        if (k.da().f315540g == null) {
            k.da().f315540g = new rz0.u1(j1.u().f345459f);
        }
        rz0.u1 u1Var = k.da().f315540g;
        if (u1Var.f351027d.delete("qqgroup", null, null) > 0) {
            u1Var.doNotify();
        }
        ((f7) ((d) ((v1) n0.c(v1.class))).aa()).Ca();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cvg;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.k2f);
        this.f68861f = findViewById(R.id.mom);
        setBackBtn(new g5(this));
        this.f68861f.setOnClickListener(new j5(this));
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        j1.d().a(ITPNativePlayerMessageCallback.INFO_LONG1_DRM_FATAL_ERROR, this);
        this.f68864i = getIntent().getStringExtra("notice");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        j1.d().s(ITPNativePlayerMessageCallback.INFO_LONG1_DRM_FATAL_ERROR, this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        initView();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        n1Var.getType();
        if (n1Var.getType() == 253) {
            r3 r3Var = this.f68863h;
            if (r3Var != null) {
                r3Var.dismiss();
                this.f68863h = null;
            }
            if (i16 == 0 && i17 == 0) {
                int iJ1 = x8.j1((Integer) j1.u().d().l(9, null), 0);
                if (iJ1 != 0) {
                    ((h9) ((u1) ((i3) j1.s(i3.class))).Na()).e(new v(iJ1) + "@qqim");
                }
                Object objL = j1.u().d().l(102407, null);
                if (objL != null && ((String) objL).length() > 0) {
                    j1.u().d().w(102407, null);
                }
                try {
                    Q6();
                } catch (Exception e16) {
                    m2.n("MicroMsg.StartUnbindQQ", e16, "", new Object[0]);
                    m2.n("MicroMsg.StartUnbindQQ", e16, "", new Object[0]);
                }
                j1.u().d().w(9, 0);
                UpdateLocalVerifySwitchEvent updateLocalVerifySwitchEvent = new UpdateLocalVerifySwitchEvent();
                wz wzVar = updateLocalVerifySwitchEvent.f52259g;
                wzVar.f214512a = false;
                wzVar.f214513b = true;
                updateLocalVerifySwitchEvent.e();
                if (x8.K0(this.f68864i)) {
                    N6(1);
                } else {
                    e1.x(this, this.f68864i, "", getString(R.string.vj), new k5(this));
                }
            }
            q1 q1VarAa = ((d) ((v1) n0.c(v1.class))).aa();
            AppCompatActivity context = getContext();
            ((f7) q1VarAa).getClass();
            ic.a(context, i16, i17, str, 4);
        }
    }
}
