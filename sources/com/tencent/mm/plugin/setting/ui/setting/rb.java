package com.tencent.mm.plugin.setting.ui.setting;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.ui.container.MMCommonActivity;
import java.util.ArrayList;
import java.util.Collections;
import wq4.yz;

/* loaded from: classes6.dex */
public final class rb extends ob3.a implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f151969d;

    /* renamed from: e, reason: collision with root package name */
    public String f151970e;

    /* renamed from: f, reason: collision with root package name */
    public String f151971f;

    /* renamed from: g, reason: collision with root package name */
    public String f151972g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f151973h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f151974i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f151974i = true;
    }

    public final void I3() {
        if (this.f151973h) {
            return;
        }
        this.f151973h = true;
        Object objL = rg0.j1.u().d().l(5, null);
        this.f151971f = objL instanceof String ? (String) objL : null;
        rg0.j1.d().a(138, this);
        rg0.j1.d().a(254, this);
        rg0.j1.d().a(256, this);
        rg0.j1.d().a(108, this);
        rg0.j1.d().a(255, this);
    }

    public final void J3() {
        rg0.j1.d().s(138, this);
        rg0.j1.d().s(254, this);
        rg0.j1.d().s(256, this);
        rg0.j1.d().s(108, this);
        rg0.j1.d().s(255, this);
    }

    public final void K3() {
        M3();
        J3();
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_SETTING_EMAIL_VERIFY_SEND_TIME_LONG, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.i1()));
        Intent intent = new Intent(getContext(), (Class<?>) MMCommonActivity.class);
        d05.j0.a(intent, cc.class);
        d05.j0.a(intent, vp3.c.class);
        intent.putExtra("verify_email_address", this.f151972g);
        j45.t.e(intent, true);
        Activity context = getContext();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(2);
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(context, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsEmailCgiUIC", "sendEmailVerifySuccess", "()V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    public final void L3(String emailAddress, boolean z16) {
        kotlin.jvm.internal.o.g(emailAddress, "emailAddress");
        I3();
        this.f151974i = z16;
        this.f151972g = emailAddress;
        if (!com.tencent.mm.sdk.platformtools.x8.Y0(emailAddress)) {
            tw4.e1.i(getContext(), R.string.f49173k64, R.string.f46545yv);
            return;
        }
        Object objL = rg0.j1.u().d().l(7, null);
        kotlin.jvm.internal.o.e(objL, "null cannot be cast to non-null type kotlin.Int");
        boolean z17 = (((Integer) objL).intValue() & 2) != 0;
        if (kotlin.jvm.internal.o.b(this.f151972g, this.f151971f) && z17) {
            return;
        }
        vz0.a0 a0Var = new vz0.a0(1, this.f151972g);
        rg0.j1.d().g(a0Var);
        this.f151969d = tw4.e1.P(getContext(), getString(R.string.f46545yv), getString(R.string.ipz), true, true, new qb(a0Var));
    }

    public final void M3() {
        if (this.f151973h) {
            J3();
            this.f151971f = null;
            this.f151973h = false;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 != 1) {
            if (i16 != 2) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.SettingsEmailCgiUIC", "REQUEST_CODE_VERIFY_EMAIL", null);
            BaseMvvmActivity baseMvvmActivityC3 = C3();
            if (baseMvvmActivityC3 != null) {
                baseMvvmActivityC3.finish();
                return;
            }
            return;
        }
        if (i17 == -1) {
            com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.SettingsEmailCgiUIC", "summerunbind REQUEST_CODE_SET_PSW ok and start NetSceneCheckUnBind again oldEmail: " + this.f151971f + " newEmail: " + this.f151972g, null);
            rg0.j1.d().g(new rz0.e1(4));
            this.f151969d = tw4.e1.P(getContext(), getString(R.string.f46545yv), getString(R.string.irw), true, true, xa.f152188d);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.SettingsEmailCgiUIC", "email cgi listener onCreate", null);
        I3();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.SettingsEmailCgiUIC", "email cgi listener onDestroy", null);
        M3();
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        StringBuilder sb6 = new StringBuilder("onSceneEnd: sceneType = ");
        kotlin.jvm.internal.o.d(n1Var);
        sb6.append(n1Var.getType());
        sb6.append(" errType = ");
        sb6.append(i16);
        sb6.append(" errCode = ");
        sb6.append(i17);
        sb6.append(" errMsg = ");
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.SettingsEmailCgiUIC", sb6.toString(), null);
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f151969d;
        if (r3Var != null) {
            r3Var.dismiss();
            this.f151969d = null;
        }
        qo4.q1 q1VarA = hp3.g.a();
        Activity context = getContext();
        ((com.tencent.mm.app.f7) q1VarA).getClass();
        if (com.tencent.mm.ui.ic.a(context, i16, i17, str, 4)) {
        }
        if (n1Var.getType() == 254) {
            if (i16 == 0 && i17 == 0) {
                rz0.e1 e1Var = (rz0.e1) n1Var;
                this.f151970e = ((yz) e1Var.f350923e.f66621b.f66604a).f415657e;
                e1Var.K();
                if (com.tencent.mm.sdk.platformtools.x8.K0(this.f151970e)) {
                    rg0.j1.d().g(new com.tencent.mm.modelsimple.w0(2));
                    return;
                } else {
                    rg0.j1.d().g(new vz0.a0(2, this.f151971f));
                    return;
                }
            }
            com.tencent.mm.ui.widget.dialog.r3 r3Var2 = this.f151969d;
            if (r3Var2 != null) {
                r3Var2.dismiss();
                this.f151969d = null;
            }
            if (i17 == -3) {
                tw4.e1.B(getContext(), getString(R.string.j0f), null, getString(R.string.j0g), getString(R.string.j0e), true, new gb(this), hb.f151634d);
                return;
            }
            switch (i17) {
                case -85:
                    tw4.e1.m(getContext(), R.string.inq, R.string.f46545yv, lb.f151776d);
                    break;
                case -84:
                    tw4.e1.m(getContext(), R.string.inv, R.string.f46545yv, kb.f151738d);
                    break;
                case -83:
                    tw4.e1.m(getContext(), R.string.inu, R.string.f46545yv, jb.f151702d);
                    break;
                case -82:
                    tw4.e1.m(getContext(), R.string.inx, R.string.f46545yv, ib.f151663d);
                    break;
            }
        }
        if (n1Var.getType() != 256) {
            if (n1Var.getType() != 138) {
                if (n1Var.getType() == 108) {
                    com.tencent.mm.ui.widget.dialog.r3 r3Var3 = this.f151969d;
                    if (r3Var3 != null) {
                        r3Var3.dismiss();
                        this.f151969d = null;
                    }
                    if (i16 == 0 && i17 == 0) {
                        K3();
                        return;
                    } else {
                        tw4.e1.s(getContext(), getContext().getString(R.string.iqb, Integer.valueOf(i16), Integer.valueOf(i17)), getString(R.string.f46545yv), db.f151486d);
                        return;
                    }
                }
                if (n1Var.getType() == 255) {
                    if (i17 == 0) {
                        rg0.j1.d().g(new vz0.a0(2, this.f151971f));
                        return;
                    }
                    com.tencent.mm.ui.widget.dialog.r3 r3Var4 = this.f151969d;
                    if (r3Var4 != null) {
                        r3Var4.dismiss();
                        this.f151969d = null;
                    }
                    tw4.e1.B(getContext(), getString(R.string.j0f), null, getString(R.string.j0g), getString(R.string.j0e), true, new eb(this), fb.f151561d);
                    return;
                }
                return;
            }
            return;
        }
        ((com.tencent.mm.app.f7) hp3.g.a()).Ca();
        com.tencent.mm.protobuf.f fVar = ((vz0.a0) n1Var).f387222e.f66620a.f66594a;
        if (((wq4.lg) fVar).f404036d != 1) {
            if (((wq4.lg) fVar).f404036d == 2) {
                com.tencent.mm.ui.widget.dialog.r3 r3Var5 = this.f151969d;
                if (r3Var5 != null) {
                    r3Var5.dismiss();
                    this.f151969d = null;
                }
                if (i16 != 0 || i17 != 0) {
                    qo4.q1 q1VarAa = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa();
                    AppCompatActivity activity = getActivity();
                    ((com.tencent.mm.app.f7) q1VarAa).getClass();
                    com.tencent.mm.ui.ic.a(activity, i16, i17, str, 4);
                    return;
                }
                Object objL = rg0.j1.u().d().l(7, null);
                kotlin.jvm.internal.o.e(objL, "null cannot be cast to non-null type kotlin.Int");
                rg0.j1.u().d().w(7, Integer.valueOf(((Integer) objL).intValue() | 2));
                if (com.tencent.mm.sdk.platformtools.x8.K0(this.f151970e)) {
                    tw4.e1.m(getContext(), R.string.inr, R.string.f46545yv, cb.f151446d);
                    return;
                } else {
                    tw4.e1.x(getContext(), this.f151970e, "", getString(R.string.f46426vj), bb.f151418d);
                    getActivity().finish();
                    return;
                }
            }
            return;
        }
        if (i16 == 0 && i17 == 0) {
            if (this.f151974i) {
                K3();
                return;
            }
            Activity context2 = getContext();
            int i18 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context2);
            b4Var.f198353c = "\u5df2\u53d1\u9001";
            b4Var.b(R.raw.check_mark_regular);
            b4Var.c();
            return;
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var6 = this.f151969d;
        if (r3Var6 != null) {
            r3Var6.dismiss();
            this.f151969d = null;
        }
        switch (i17) {
            case -86:
                tw4.e1.m(getContext(), R.string.iny, R.string.f46545yv, za.f152264d);
                break;
            case -85:
                tw4.e1.m(getContext(), R.string.inq, R.string.f46545yv, ya.f152233d);
                break;
            case -84:
                tw4.e1.m(getContext(), R.string.inv, R.string.f46545yv, ob.f151874d);
                break;
            case -83:
                tw4.e1.m(getContext(), R.string.inu, R.string.f46545yv, nb.f151847d);
                break;
            case -82:
                tw4.e1.m(getContext(), R.string.inx, R.string.f46545yv, mb.f151812d);
                break;
            default:
                qo4.q1 q1VarAa2 = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa();
                AppCompatActivity activity2 = getActivity();
                ((com.tencent.mm.app.f7) q1VarAa2).getClass();
                if (!com.tencent.mm.ui.ic.a(activity2, i16, i17, str, 4)) {
                    tw4.e1.s(getContext(), getContext().getString(R.string.iqb, Integer.valueOf(i16), Integer.valueOf(i17)), getString(R.string.f46545yv), ab.f151382d);
                    break;
                }
                break;
        }
    }
}
