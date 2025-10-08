package com.tencent.mm.plugin.profile.ui.newbizinfo;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import bu0.x2;
import bu0.z;
import cg3.p;
import cg3.t;
import cg3.y;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExDeviceCheckDeviceIsBoundEvent;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import com.tencent.mm.msgsubscription.api.ISubscribeMsgService$Companion$SubscribeMsgListWrapper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import dl.h5;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import lv0.b0;
import mw0.i;
import mw0.l;
import mw0.m;
import nt0.b2;
import nt0.n8;
import ow0.g;
import vj.n;
import vj.o;
import wq4.mc4;
import wq4.tq5;
import wq4.yo5;

/* loaded from: classes7.dex */
public class NewBizInfoSettingUI extends MMPreference {

    /* renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ int f145119w = 0;

    /* renamed from: e, reason: collision with root package name */
    public r f145120e;

    /* renamed from: f, reason: collision with root package name */
    public d3 f145121f;

    /* renamed from: g, reason: collision with root package name */
    public o f145122g;

    /* renamed from: i, reason: collision with root package name */
    public n f145124i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f145125m;

    /* renamed from: n, reason: collision with root package name */
    public int f145126n;

    /* renamed from: o, reason: collision with root package name */
    public long f145127o;

    /* renamed from: p, reason: collision with root package name */
    public long f145128p;

    /* renamed from: r, reason: collision with root package name */
    public SubscribeMsgRequestResult f145130r;

    /* renamed from: v, reason: collision with root package name */
    public yo5 f145134v;

    /* renamed from: h, reason: collision with root package name */
    public SharedPreferences f145123h = null;

    /* renamed from: q, reason: collision with root package name */
    public final i f145129q = l.f307374a.a("name_biz");

    /* renamed from: s, reason: collision with root package name */
    public final ArrayList f145131s = new ArrayList();

    /* renamed from: t, reason: collision with root package name */
    public r3 f145132t = null;

    /* renamed from: u, reason: collision with root package name */
    public boolean f145133u = false;

    static {
        w9.a(R.string.fy9);
    }

    public final void M6(o oVar, boolean z16) {
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((h0) this.f145120e).h("contact_info_subscribe_bizinfo");
        CheckBoxPreference checkBoxPreference2 = (CheckBoxPreference) ((h0) this.f145120e).h("contact_info_locate");
        mc4 mc4Var = new mc4();
        mc4Var.f404841d = oVar.field_brandFlag;
        mc4Var.f404842e = this.f145121f.h1();
        if (N6(this.f145126n)) {
            ((b0) n8.b().x()).f(new s53.h0(58, mc4Var));
        } else {
            ((b0) n8.b().x()).f(new s53.h0(47, mc4Var));
        }
        x2.Ka().update(oVar, new String[0]);
        checkBoxPreference.W(oVar.c1());
        if (checkBoxPreference2 != null) {
            checkBoxPreference2.W(oVar.D0());
        }
        if (z16) {
            initView();
            ((h0) this.f145120e).notifyDataSetChanged();
        }
    }

    public final boolean N6(int i16) {
        return i16 == 81 || i16 == 92 || i16 == 93 || i16 == 94;
    }

    public final void O6() {
        o oVar;
        d3 d3Var = this.f145121f;
        if (d3Var == null || !d3Var.u2() || d3.q4(this.f145121f.h1()) || b2.Z(this.f145121f.h1()) || (oVar = this.f145122g) == null || !oVar.V0()) {
            ((h0) this.f145120e).m("contact_is_mute", true);
        } else {
            ((h0) this.f145120e).m("contact_is_mute", false);
        }
        ((h0) this.f145120e).m("contact_info_verifyuser_weibo", true);
        ((h0) this.f145120e).m("contact_info_subscribe_bizinfo", true);
        ((h0) this.f145120e).m("contact_info_template_recv", true);
        ((h0) this.f145120e).m("contact_info_locate", true);
    }

    public final void P6(boolean z16) {
        o oVar;
        if (this.f145121f == null || (oVar = this.f145122g) == null || !oVar.V0()) {
            return;
        }
        tq5 tq5Var = new tq5();
        tq5Var.f410951e = b2.N(this.f145121f) ? 1 : 0;
        tq5Var.f410950d = getIntent().getIntExtra("key_start_biz_profile_setting_from_scene", 0);
        x2.Ca().b(this.f145121f.h1(), z16 ? 15 : 16, 0, 0.0f, 0.0f, 0, null, 0, null, tq5Var);
    }

    public final void Q6(boolean z16) {
        o oVar;
        if (this.f145121f != null) {
            if (this.f145123h == null) {
                this.f145123h = getSharedPreferences(getPackageName() + "_preferences", 0);
            }
            CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((h0) this.f145120e).h("contact_is_mute");
            if (z16 && (oVar = this.f145122g) != null && oVar.V0()) {
                setTitleMuteIconVisibility(0);
                if (checkBoxPreference != null) {
                    this.f145123h.edit().putBoolean("contact_is_mute", true).commit();
                }
            } else {
                setTitleMuteIconVisibility(8);
                if (checkBoxPreference != null) {
                    this.f145123h.edit().putBoolean("contact_is_mute", false).commit();
                }
            }
            if (checkBoxPreference != null) {
                checkBoxPreference.W(z16);
                ((h0) this.f145120e).notifyDataSetChanged();
            }
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.b_;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        HashSet hashSet = new HashSet();
        hashSet.add(cg3.o.class);
        return hashSet;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        o oVar;
        boolean z16;
        o oVar2;
        o oVar3;
        i iVar;
        o oVar4 = this.f145122g;
        if (oVar4 != null) {
            this.f145124i = oVar4.K0(false);
        }
        o oVar5 = this.f145122g;
        if (oVar5 == null || !oVar5.V0()) {
            ((h0) this.f145120e).m("contact_is_mute", true);
        } else {
            ((h0) this.f145120e).m("contact_is_mute", false);
        }
        ((h0) this.f145120e).m("contact_info_subscribe_msg", true);
        d3 d3Var = this.f145121f;
        if (d3Var != null && d3Var.u2() && (oVar3 = this.f145122g) != null && oVar3.V0() && (iVar = this.f145129q) != null) {
            ((g) iVar).k(this.f145122g.field_username, new y(this));
        }
        boolean zN = b2.N(this.f145121f);
        this.f145125m = zN;
        Q6(zN);
        getIntent().getBooleanExtra("KIsHardDevice", false);
        if (getIntent() == null || !getIntent().getBooleanExtra("KIsHardDevice", false)) {
            if (!this.f145121f.u2()) {
                m2.s("MicroMsg.NewBizInfoSettingUI", "%s is not my contact", this.f145121f.h1());
                O6();
                if (N6(this.f145126n)) {
                    if (this.f145122g == null) {
                        m2.e("MicroMsg.NewBizInfoSettingUI", "bizinfo is null in temp session", null);
                    } else {
                        ((CheckBoxPreference) ((h0) this.f145120e).h("contact_info_subscribe_bizinfo")).W(this.f145122g.c1());
                        ((h0) this.f145120e).m("contact_info_subscribe_bizinfo", false);
                    }
                }
            } else if (this.f145122g != null) {
                ((CheckBoxPreference) ((h0) this.f145120e).h("contact_info_subscribe_bizinfo")).W(this.f145122g.c1());
                if (this.f145122g.c1()) {
                    if (this.f145124i == null && (oVar = this.f145122g) != null) {
                        this.f145124i = oVar.K0(false);
                    }
                    n nVar = this.f145124i;
                    if (nVar == null || !nVar.p()) {
                        ((h0) this.f145120e).m("contact_info_template_recv", true);
                    } else {
                        oq4.l.g("brandservice");
                        ((h0) this.f145120e).m("contact_info_template_recv", false);
                    }
                } else {
                    ((h0) this.f145120e).m("contact_info_template_recv", true);
                }
                CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((h0) this.f145120e).h("contact_info_locate");
                if (this.f145122g.K0(false).n()) {
                    checkBoxPreference.W(this.f145122g.D0());
                } else {
                    ((h0) this.f145120e).m("contact_info_locate", true);
                    checkBoxPreference.W(this.f145122g.D0());
                }
            }
            o oVar6 = this.f145122g;
            if (oVar6 == null || !oVar6.V0()) {
                return;
            }
            ((h0) this.f145120e).h("contact_info_desc").R(R.string.n9x);
            return;
        }
        if (getIntent() == null) {
            z16 = false;
        } else {
            String stringExtra = getIntent().getStringExtra(TPDownloadProxyEnum.USER_DEVICE_ID);
            String stringExtra2 = getIntent().getStringExtra("device_type");
            ExDeviceCheckDeviceIsBoundEvent exDeviceCheckDeviceIsBoundEvent = new ExDeviceCheckDeviceIsBoundEvent();
            h5 h5Var = exDeviceCheckDeviceIsBoundEvent.f51467g;
            h5Var.f212995b = stringExtra;
            h5Var.f212994a = stringExtra2;
            exDeviceCheckDeviceIsBoundEvent.e();
            z16 = exDeviceCheckDeviceIsBoundEvent.f51468h.f213129a;
        }
        this.f145121f.u2();
        if (!this.f145121f.u2() || !z16) {
            m2.s("MicroMsg.NewBizInfoSettingUI", "%s is not my hard biz contact", this.f145121f.h1());
            O6();
            if (N6(this.f145126n)) {
                if (this.f145122g == null) {
                    m2.e("MicroMsg.NewBizInfoSettingUI", "bizinfo is null in temp session", null);
                    return;
                } else {
                    ((CheckBoxPreference) ((h0) this.f145120e).h("contact_info_subscribe_bizinfo")).W(this.f145122g.c1());
                    ((h0) this.f145120e).m("contact_info_subscribe_bizinfo", false);
                    return;
                }
            }
            return;
        }
        if (this.f145122g == null) {
            ((h0) this.f145120e).m("contact_info_subscribe_bizinfo", true);
            ((h0) this.f145120e).m("contact_info_locate", true);
            ((h0) this.f145120e).m("contact_info_template_recv", true);
            ((h0) this.f145120e).m("contact_info_subscribe_msg", true);
            return;
        }
        ((CheckBoxPreference) ((h0) this.f145120e).h("contact_info_subscribe_bizinfo")).W(this.f145122g.c1());
        CheckBoxPreference checkBoxPreference2 = (CheckBoxPreference) ((h0) this.f145120e).h("contact_info_locate");
        if (this.f145122g.K0(false).n()) {
            checkBoxPreference2.W(this.f145122g.D0());
        } else {
            ((h0) this.f145120e).m("contact_info_locate", true);
            checkBoxPreference2.W(this.f145122g.D0());
        }
        if (!this.f145122g.c1()) {
            ((h0) this.f145120e).m("contact_info_template_recv", true);
            return;
        }
        if (this.f145124i == null && (oVar2 = this.f145122g) != null) {
            this.f145124i = oVar2.K0(false);
        }
        n nVar2 = this.f145124i;
        if (nVar2 == null || !nVar2.p()) {
            ((h0) this.f145120e).m("contact_info_template_recv", true);
        } else {
            oq4.l.g("brandservice");
            ((h0) this.f145120e).m("contact_info_template_recv", false);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        i iVar;
        super.onActivityResult(i16, i17, intent);
        m2.j("MicroMsg.NewBizInfoSettingUI", "onActivityResult requestCode: %d, resultCode: %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 != 1001 || intent == null) {
            return;
        }
        boolean booleanExtra = intent.getBooleanExtra("key_need_update", false);
        ISubscribeMsgService$Companion$SubscribeMsgListWrapper iSubscribeMsgService$Companion$SubscribeMsgListWrapper = (ISubscribeMsgService$Companion$SubscribeMsgListWrapper) intent.getParcelableExtra("key_biz_data");
        if (!booleanExtra || iSubscribeMsgService$Companion$SubscribeMsgListWrapper == null || this.f145122g == null || (iVar = this.f145129q) == null) {
            return;
        }
        m mVar = new m();
        String str = this.f145122g.field_username;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        mVar.f307376a = str;
        ((ArrayList) mVar.f307378c).addAll(iSubscribeMsgService$Companion$SubscribeMsgListWrapper.f67712d);
        mVar.f307379d = iSubscribeMsgService$Companion$SubscribeMsgListWrapper.f67713e;
        mVar.f307384i = new t(this);
        ((g) iVar).m(mVar);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f145120e = getPreferenceScreen();
        this.f145128p = System.currentTimeMillis() / 1000;
        setMMTitle(R.string.bcp);
        setTitleDividerVis(false);
        hideActionbarLine();
        setBackBtn(new p(this));
        String stringExtra = getIntent().getStringExtra("Contact_User");
        boolean z16 = x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f145121f = ((o3) n8.b().r()).n(stringExtra, true);
        this.f145122g = z.b(stringExtra);
        Object[] objArr = new Object[3];
        objArr[0] = stringExtra;
        objArr[1] = Boolean.valueOf(this.f145121f != null);
        objArr[2] = Boolean.valueOf(this.f145122g != null);
        m2.j("MicroMsg.NewBizInfoSettingUI", "user:%s contact:%b, bizInfo:%b", objArr);
        this.f145126n = getIntent().getIntExtra("Contact_Scene", 9);
        this.f145127o = getIntent().getLongExtra("key_profile_enter_timestamp", 0L);
        initView();
        P6(true);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f145131s.clear();
        P6(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    @Override // com.tencent.mm.ui.base.preference.MMPreference
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r r20, com.tencent.mm.ui.base.preference.Preference r21) {
        /*
            Method dump skipped, instructions count: 932
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.ui.newbizinfo.NewBizInfoSettingUI.onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r, com.tencent.mm.ui.base.preference.Preference):boolean");
    }
}
