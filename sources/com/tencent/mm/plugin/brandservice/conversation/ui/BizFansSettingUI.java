package com.tencent.mm.plugin.brandservice.conversation.ui;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.r;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.wechat.iam.biz.u;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.q2;
import oh5.g;
import oh5.h;
import oh5.n;
import rd5.t0;
import rd5.u0;
import rj1.z0;
import us4.m;
import wk5.i0;
import wq4.cq5;
import wq4.dq5;
import wq4.ee3;
import wq4.fe3;
import wq4.sq5;
import yj1.a1;
import yj1.b1;
import yj1.d1;
import yj1.e1;
import yj1.f1;
import yj1.g1;
import yj1.h1;
import yj1.i1;
import yj1.j1;
import yj1.m1;
import yj1.n1;
import zj1.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/brandservice/conversation/ui/BizFansSettingUI;", "Lcom/tencent/mm/ui/base/preference/MMPreference;", "<init>", "()V", "plugin-brandservice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class BizFansSettingUI extends MMPreference {

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f88528q = 0;

    /* renamed from: g, reason: collision with root package name */
    public boolean f88531g;

    /* renamed from: o, reason: collision with root package name */
    public boolean f88536o;

    /* renamed from: p, reason: collision with root package name */
    public r3 f88537p;

    /* renamed from: e, reason: collision with root package name */
    public boolean f88529e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f88530f = true;

    /* renamed from: h, reason: collision with root package name */
    public final g f88532h = h.a(new e1(this));

    /* renamed from: i, reason: collision with root package name */
    public final g f88533i = h.a(new h1(this));

    /* renamed from: m, reason: collision with root package name */
    public final g f88534m = h.a(j1.f437217d);

    /* renamed from: n, reason: collision with root package name */
    public final q2 f88535n = l.d(m.b(this), null, null, new d1(this, null), 3, null);

    public static final void M6(BizFansSettingUI bizFansSettingUI) {
        r3 r3Var = bizFansSettingUI.f88537p;
        if (r3Var != null) {
            r3Var.dismiss();
            bizFansSettingUI.f88537p = null;
        }
        r3 r3VarP = tw4.e1.P(bizFansSettingUI, null, bizFansSettingUI.getString(R.string.f46576zq), true, false, m1.f437227d);
        bizFansSettingUI.f88537p = r3VarP;
        if (r3VarP != null) {
            r3VarP.setOnCancelListener(new n1(bizFansSettingUI));
        }
    }

    public final void N6() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        ee3 ee3Var = new ee3();
        String strC = u.f203017b.c();
        o.f(strC, "getPersonalCenterBizSync(...)");
        ee3Var.f398120d = strC;
        LinkedList linkedList = new LinkedList();
        linkedList.add("filter_spam_fansmsg");
        linkedList.add("close_notice_fansmsg");
        ee3Var.f398121e = linkedList;
        lVar.f66574a = ee3Var;
        lVar.f66575b = new fe3();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/mp/getsetting";
        lVar.f66577d = 26995;
        c3.d(lVar.a(), new a1(new c0(), new WeakReference(this)), false);
    }

    public final cq5 O6() {
        return (cq5) ((n) this.f88534m).getValue();
    }

    public final boolean P6() {
        LinkedList<sq5> list = O6().f396677e;
        o.f(list, "list");
        for (sq5 sq5Var : list) {
            if (o.b(sq5Var.f410110d, "filter_spam_fansmsg")) {
                return o.b(sq5Var.f410111e, "0");
            }
        }
        return true;
    }

    public final boolean Q6() {
        LinkedList<sq5> list = O6().f396677e;
        o.f(list, "list");
        for (sq5 sq5Var : list) {
            if (o.b(sq5Var.f410110d, "close_notice_fansmsg")) {
                return o.b(sq5Var.f410111e, "0");
            }
        }
        return true;
    }

    public final void R6(cq5 cq5Var, String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = cq5Var;
        lVar.f66575b = new dq5();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/mp/setsetting";
        lVar.f66577d = 29575;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        c0 c0Var = new c0();
        WeakReference weakReference = new WeakReference(this);
        this.f88536o = true;
        c3.d(oVarA, new i1(c0Var, this, weakReference, str), false);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        if (this.f88531g) {
            if (!Q6() && this.f88530f) {
                Intent intent = new Intent();
                intent.putExtra("key_remind_changed", this.f88531g);
                setResult(-1, intent);
            }
            if (Q6() && !this.f88530f) {
                z0.fa().x0();
                com.tencent.wechat.iam.biz.o oVar = com.tencent.wechat.iam.biz.o.f203015b;
                String strC = u.f203017b.c();
                o.f(strC, "getPersonalCenterBizSync(...)");
                oVar.a(strC, 4, c.f445209a);
            }
        }
        super.finish();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.layout.dyk;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.n4q);
        setTitleDividerVis(false);
        hideActionbarLine();
        setBackBtn(new f1(this));
        l.d(m.b(this), null, null, new g1(this, null), 3, null);
        N6();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(r rVar, Preference preference) {
        if (rVar == null) {
            return false;
        }
        o.d(preference);
        String str = preference.f186190q;
        m2.j("BizFans.BizFansSettingUI", str + " item has been clicked!", null);
        o.d(str);
        if (i0.l("biz_fans_msg_hide_disturb_pref", str, false) || i0.l("biz_fans_remind_pref", str, false)) {
            LinkedList linkedList = new LinkedList();
            sq5 sq5Var = new sq5();
            sq5Var.f410110d = "filter_spam_fansmsg";
            sq5Var.f410111e = ((CheckBoxPreference) ((n) this.f88532h).getValue()).V() ? "0" : "1";
            linkedList.add(sq5Var);
            sq5 sq5Var2 = new sq5();
            sq5Var2.f410110d = "close_notice_fansmsg";
            sq5Var2.f410111e = ((CheckBoxPreference) ((n) this.f88533i).getValue()).V() ? "0" : "1";
            linkedList.add(sq5Var2);
            O6().f396677e = linkedList;
            u0 u0Var = t0.f344539d;
            b1 b1Var = new b1(this);
            t0 t0Var = (t0) u0Var;
            t0Var.getClass();
            t0Var.z(b1Var, 800L, false);
            R6(O6(), str);
        }
        return false;
    }
}
