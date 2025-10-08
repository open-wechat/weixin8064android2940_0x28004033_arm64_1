package com.tencent.mm.msgsubscription.ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import com.tencent.mm.R;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import com.tencent.mm.msgsubscription.report.SubscribeMsgReporter$SubscribeMsgSettingReportInfo;
import com.tencent.mm.msgsubscription.voice.PlayVoiceData;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.SelectPreference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import com.tencent.mm.ui.widget.dialog.g0;
import java.util.concurrent.atomic.AtomicLong;
import uw0.l;
import uw0.n;
import uw0.o;
import uw0.p;
import uw0.q;
import uw0.t;
import xw0.b;
import xw0.e;

/* loaded from: classes9.dex */
public class SubscribeMsgDetailUI extends MMPreference {

    /* renamed from: v */
    public static final /* synthetic */ int f67737v = 0;

    /* renamed from: e */
    public r f67738e;

    /* renamed from: g */
    public boolean f67740g;

    /* renamed from: h */
    public boolean f67741h;

    /* renamed from: i */
    public String f67742i;

    /* renamed from: m */
    public String f67743m;

    /* renamed from: n */
    public SubscribeMsgReporter$SubscribeMsgSettingReportInfo f67744n;

    /* renamed from: o */
    public SelectPreference f67745o;

    /* renamed from: p */
    public SelectPreference f67746p;

    /* renamed from: q */
    public SelectPreference f67747q;

    /* renamed from: r */
    public SelectPreference f67748r;

    /* renamed from: f */
    public SubscribeMsgTmpItem f67739f = null;

    /* renamed from: s */
    public SelectPreference f67749s = null;

    /* renamed from: t */
    public SelectPreference f67750t = null;

    /* renamed from: u */
    public final AtomicLong f67751u = new AtomicLong(0);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void M6() {
        /*
            r5 = this;
            com.tencent.mm.ui.base.preference.SelectPreference r0 = r5.f67750t
            r1 = 0
            if (r0 == 0) goto L92
            com.tencent.mm.ui.base.preference.SelectPreference r2 = r5.f67749s
            if (r0 == r2) goto L92
            java.lang.String r0 = r0.f186190q
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r2 = "MicroMsg.AppBrandAuthorizeDetailUI"
            java.lang.String r3 = "setResData, has changed, state:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r0)
            com.tencent.mm.ui.base.preference.SelectPreference r0 = r5.f67750t
            java.lang.String r0 = r0.f186190q
            r0.getClass()
            int r2 = r0.hashCode()
            r3 = -1
            r4 = 1
            switch(r2) {
                case -539313406: goto L4d;
                case 1193881254: goto L41;
                case 1670060592: goto L35;
                case 1820626124: goto L29;
                default: goto L27;
            }
        L27:
            r0 = r3
            goto L58
        L29:
            java.lang.String r2 = "preference_key_accept"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L33
            goto L27
        L33:
            r0 = 3
            goto L58
        L35:
            java.lang.String r2 = "preference_key_accept_allow_play_voice"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L3f
            goto L27
        L3f:
            r0 = 2
            goto L58
        L41:
            java.lang.String r2 = "preference_key_accept_allow_force_notify"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L4b
            goto L27
        L4b:
            r0 = r4
            goto L58
        L4d:
            java.lang.String r2 = "preference_key_no_accept"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L57
            goto L27
        L57:
            r0 = r1
        L58:
            switch(r0) {
                case 0: goto L73;
                case 1: goto L6c;
                case 2: goto L65;
                case 3: goto L5c;
                default: goto L5b;
            }
        L5b:
            goto L7b
        L5c:
            com.tencent.mm.msgsubscription.SubscribeMsgTmpItem r0 = r5.f67739f
            r0.f67695u = r1
            r0.f67698x = r1
            r5.f67740g = r4
            goto L7b
        L65:
            com.tencent.mm.msgsubscription.SubscribeMsgTmpItem r0 = r5.f67739f
            r0.f67695u = r4
            r5.f67740g = r4
            goto L7b
        L6c:
            com.tencent.mm.msgsubscription.SubscribeMsgTmpItem r0 = r5.f67739f
            r0.f67698x = r4
            r5.f67740g = r4
            goto L7b
        L73:
            com.tencent.mm.msgsubscription.SubscribeMsgTmpItem r0 = r5.f67739f
            r0.f67695u = r1
            r0.f67698x = r1
            r5.f67740g = r1
        L7b:
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            java.lang.String r1 = "key_data"
            com.tencent.mm.msgsubscription.SubscribeMsgTmpItem r2 = r5.f67739f
            r0.putExtra(r1, r2)
            java.lang.String r1 = "key_status_subscribed"
            boolean r2 = r5.f67740g
            r0.putExtra(r1, r2)
            r5.setResult(r3, r0)
            goto L96
        L92:
            r0 = 0
            r5.setResult(r1, r0)
        L96:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.msgsubscription.ui.SubscribeMsgDetailUI.M6():void");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        M6();
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        fixStatusbar(true);
        super.onCreate(bundle);
        setBackBtn(new l(this));
        Parcelable parcelableExtra = getIntent().getParcelableExtra("key_data");
        this.f67740g = getIntent().getBooleanExtra("key_status_subscribed", false);
        this.f67741h = getIntent().getBooleanExtra("key_from_biz", false);
        this.f67742i = getIntent().getStringExtra("key_biz_username");
        this.f67743m = getIntent().getStringExtra("key_template_id");
        this.f67744n = (SubscribeMsgReporter$SubscribeMsgSettingReportInfo) getIntent().getParcelableExtra("key_report_info");
        if (parcelableExtra instanceof SubscribeMsgTmpItem) {
            this.f67739f = (SubscribeMsgTmpItem) parcelableExtra;
            if (getIntent() == null || x8.K0(this.f67739f.f67682e)) {
                setMMTitle(R.string.ci);
            } else {
                setMMTitle(this.f67739f.f67682e);
            }
        } else {
            finish();
        }
        r preferenceScreen = getPreferenceScreen();
        this.f67738e = preferenceScreen;
        ((h0) preferenceScreen).t();
        SelectPreference selectPreference = new SelectPreference(this);
        this.f67745o = selectPreference;
        selectPreference.J("preference_key_no_accept");
        this.f67745o.R(R.string.akm);
        ((h0) this.f67738e).d(this.f67745o, -1);
        SelectPreference selectPreference2 = new SelectPreference(this);
        this.f67746p = selectPreference2;
        selectPreference2.J("preference_key_accept");
        this.f67746p.R(R.string.akk);
        ((h0) this.f67738e).d(this.f67746p, -1);
        this.f67747q = null;
        SubscribeMsgTmpItem subscribeMsgTmpItem = this.f67739f;
        if (subscribeMsgTmpItem.f67694t) {
            SelectPreference selectPreference3 = new SelectPreference(this);
            this.f67747q = selectPreference3;
            selectPreference3.J("preference_key_accept_allow_play_voice");
            this.f67747q.R(R.string.akl);
            ((h0) this.f67738e).d(this.f67747q, -1);
        } else if (subscribeMsgTmpItem.f67697w) {
            SelectPreference selectPreference4 = new SelectPreference(this);
            this.f67748r = selectPreference4;
            selectPreference4.J("preference_key_accept_allow_force_notify");
            this.f67748r.R(R.string.aka);
            SelectPreference selectPreference5 = this.f67748r;
            selectPreference5.T(selectPreference5.f186180d.getResources().getString(R.string.akb));
            ((h0) this.f67738e).d(this.f67748r, -1);
        }
        if (this.f67741h) {
            ((h0) this.f67738e).d(new t(this, this, new uw0.r(this)), -1);
        } else if (this.f67739f.f67686i.size() > 0) {
            ((h0) this.f67738e).d(new t(this, this, new n(this)), -1);
        }
        if (this.f67740g) {
            SubscribeMsgTmpItem subscribeMsgTmpItem2 = this.f67739f;
            if (subscribeMsgTmpItem2.f67694t && subscribeMsgTmpItem2.f67695u) {
                SelectPreference selectPreference6 = this.f67747q;
                if (selectPreference6 != null) {
                    selectPreference6.N = true;
                    this.f67749s = selectPreference6;
                }
            } else if (subscribeMsgTmpItem2.f67697w && subscribeMsgTmpItem2.f67698x) {
                SelectPreference selectPreference7 = this.f67748r;
                if (selectPreference7 != null) {
                    selectPreference7.N = true;
                    this.f67749s = selectPreference7;
                }
            } else {
                SelectPreference selectPreference8 = this.f67746p;
                selectPreference8.N = true;
                this.f67749s = selectPreference8;
            }
        } else {
            SelectPreference selectPreference9 = this.f67745o;
            selectPreference9.N = true;
            this.f67749s = selectPreference9;
        }
        ((h0) this.f67738e).notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(r rVar, Preference preference) throws Resources.NotFoundException {
        m2.j("MicroMsg.AppBrandAuthorizeDetailUI", "onPreferenceTreeClick, key:%s", preference.f186190q);
        if (preference.f186190q.equalsIgnoreCase("preference_key_accept_allow_play_voice")) {
            this.f67745o.N = false;
            this.f67746p.N = false;
            SelectPreference selectPreference = this.f67747q;
            if (!selectPreference.N) {
                selectPreference.N = true;
                this.f67750t = selectPreference;
                if (this.f67739f.f67696v.isEmpty()) {
                    m2.j("MicroMsg.AppBrandAuthorizeDetailUI", "audioTemplateUrl is null, do not show audio sample dialog", null);
                } else {
                    g0 g0Var = new g0(this);
                    g0Var.setTitle(R.string.akq);
                    g0Var.f198420z.setVisibility(0);
                    g0Var.f198408n.setVisibility(0);
                    g0Var.f198408n.setText(R.string.ako);
                    g0Var.t(R.string.akn, new o(this, g0Var));
                    g0Var.x(getString(R.string.akp), true, new p(this));
                    g0Var.M = new q(this);
                    g0Var.show();
                }
            }
        } else if (preference.f186190q.equalsIgnoreCase("preference_key_accept_allow_force_notify")) {
            SelectPreference selectPreference2 = this.f67748r;
            selectPreference2.N = true;
            this.f67745o.N = false;
            this.f67746p.N = false;
            this.f67750t = selectPreference2;
        } else if (preference.f186190q.equalsIgnoreCase("preference_key_accept")) {
            this.f67745o.N = false;
            SelectPreference selectPreference3 = this.f67746p;
            selectPreference3.N = true;
            SelectPreference selectPreference4 = this.f67747q;
            if (selectPreference4 != null) {
                selectPreference4.N = false;
            }
            SelectPreference selectPreference5 = this.f67748r;
            if (selectPreference5 != null) {
                selectPreference5.N = false;
            }
            this.f67750t = selectPreference3;
        } else if (preference.f186190q.equalsIgnoreCase("preference_key_no_accept")) {
            SelectPreference selectPreference6 = this.f67745o;
            selectPreference6.N = true;
            this.f67746p.N = false;
            SelectPreference selectPreference7 = this.f67747q;
            if (selectPreference7 != null) {
                selectPreference7.N = false;
            }
            SelectPreference selectPreference8 = this.f67748r;
            if (selectPreference8 != null) {
                selectPreference8.N = false;
            }
            this.f67750t = selectPreference6;
        }
        ((h0) this.f67738e).notifyDataSetChanged();
        return false;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        AtomicLong atomicLong = this.f67751u;
        d0.d(z9.f182649a, new PlayVoiceData(atomicLong.get(), "", 1), e.class, b.f427948d);
        atomicLong.set(0L);
    }
}
