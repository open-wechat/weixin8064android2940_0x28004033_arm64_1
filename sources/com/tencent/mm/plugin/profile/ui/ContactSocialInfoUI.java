package com.tencent.mm.plugin.profile.ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.base.preference.KeyValuePreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import eo4.e;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;
import nt0.w1;
import nz0.k;
import oq4.l;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import rj.v;
import rz0.a;
import rz0.p0;
import rz0.v1;
import tw4.e1;
import ur.d;
import yf3.c4;
import yf3.d4;
import yf3.f4;

/* loaded from: classes7.dex */
public class ContactSocialInfoUI extends MMPreference {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f144947t = 0;

    /* renamed from: e, reason: collision with root package name */
    public r f144948e;

    /* renamed from: f, reason: collision with root package name */
    public d3 f144949f;

    /* renamed from: g, reason: collision with root package name */
    public a f144950g;

    /* renamed from: h, reason: collision with root package name */
    public String f144951h;

    /* renamed from: i, reason: collision with root package name */
    public String f144952i;

    /* renamed from: m, reason: collision with root package name */
    public String f144953m;

    /* renamed from: n, reason: collision with root package name */
    public String f144954n;

    /* renamed from: o, reason: collision with root package name */
    public String f144955o;

    /* renamed from: p, reason: collision with root package name */
    public String f144956p;

    /* renamed from: q, reason: collision with root package name */
    public JSONObject f144957q;

    /* renamed from: r, reason: collision with root package name */
    public long f144958r;

    /* renamed from: s, reason: collision with root package name */
    public String f144959s;

    public final void M6(String str) {
        Intent intent = new Intent("android.intent.action.DIAL");
        intent.setFlags(268435456);
        intent.setData(Uri.parse("tel:" + str));
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/ContactSocialInfoUI", "dial", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/profile/ui/ContactSocialInfoUI", "dial", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void N6() {
        Intent intent = new Intent();
        intent.putExtra("rawUrl", this.f144957q.optString("ShopUrl"));
        intent.putExtra("geta8key_username", w1.s());
        l.j(getContext(), "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent, null);
    }

    public final boolean O6(String str, Bitmap bitmap) {
        if (bitmap == null) {
            return false;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        return p0.i(str, getContext(), byteArrayOutputStream.toByteArray());
    }

    public final void P6(String str, String str2, boolean z16) {
        if (x8.K0(str2) || x8.K0(str)) {
            ((h0) this.f144948e).w(str);
            return;
        }
        KeyValuePreference keyValuePreference = (KeyValuePreference) ((h0) this.f144948e).h(str);
        if (keyValuePreference != null) {
            keyValuePreference.T = true;
            keyValuePreference.V = 5;
            if (z16) {
                keyValuePreference.f186198y = getResources().getColor(R.color.f36137vo);
            }
            keyValuePreference.P(str2);
            keyValuePreference.W(false);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50387aa;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        String str;
        setMMTitle(R.string.bhk);
        setBackBtn(new c4(this));
        this.f144948e = getPreferenceScreen();
        String stringExtra = getIntent().getStringExtra("Contact_Mobile_MD5");
        String stringExtra2 = getIntent().getStringExtra("Contact_full_Mobile_MD5");
        if (x8.K0(stringExtra) && x8.K0(stringExtra2)) {
            if (x8.K0(this.f144949f.h1())) {
                this.f144950g = k.aa().g(this.f144959s);
            } else {
                this.f144950g = k.aa().g(this.f144949f.h1());
            }
        } else if ((stringExtra != null && stringExtra.length() > 0) || (stringExtra2 != null && stringExtra2.length() > 0)) {
            a aVarH = k.aa().h(stringExtra);
            this.f144950g = aVarH;
            if (aVarH == null || aVarH.e() == null || this.f144950g.e().length() <= 0) {
                a aVarH2 = k.aa().h(stringExtra2);
                this.f144950g = aVarH2;
                if (aVarH2 != null && aVarH2.e() != null) {
                    this.f144950g.e().getClass();
                }
            }
        }
        a aVar = this.f144950g;
        if (aVar == null || aVar.e() == null || this.f144950g.e().length() <= 0) {
            m2.e("MicroMsg.ContactSocialInfoUI", "error : this is not the mobile contact, MD5 = null", null);
        } else {
            StringBuilder sb6 = new StringBuilder();
            String strH = this.f144950g.h();
            if (strH == null) {
                strH = "";
            }
            sb6.append(strH);
            sb6.append(" ");
            String strF = this.f144950g.f();
            if (strF == null) {
                strF = "";
            }
            sb6.append(strF.replace(" ", ""));
            this.f144951h = sb6.toString();
        }
        P6("contact_info_social_mobile", this.f144951h, true);
        int iQ1 = x8.q1((Integer) n8.b().q().l(9, null));
        this.f144958r = getIntent().getLongExtra("Contact_Uin", 0L);
        String stringExtra3 = getIntent().getStringExtra("Contact_QQNick");
        this.f144952i = stringExtra3;
        if (this.f144958r != 0 && iQ1 != 0) {
            if (stringExtra3 == null || stringExtra3.length() == 0) {
                v1 v1VarG = k.sa().g(this.f144958r);
                if (v1VarG == null) {
                    v1VarG = null;
                }
                if (v1VarG != null) {
                    this.f144952i = v1VarG.c();
                }
            }
            String str2 = this.f144952i;
            if (str2 == null) {
                str2 = "";
            }
            this.f144953m = str2;
            this.f144953m += " " + new v(this.f144958r).longValue();
        }
        P6("contact_info_social_qq", this.f144953m, true);
        String strD = ((com.tencent.mm.plugin.zero.a) ((e) j1.s(e.class))).b().d("LinkedinPluginClose");
        if (!(x8.K0(strD) || x8.O(strD, 0) == 0) || x8.K0(this.f144949f.f248414t1)) {
            this.f144954n = "";
        } else {
            this.f144954n = this.f144949f.f248416u1;
        }
        P6("contact_info_social_linkedin", this.f144954n, true);
        P6("contact_info_social_facebook", null, false);
        String stringExtra4 = getIntent().getStringExtra("verify_gmail");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        this.f144956p = stringExtra4;
        String stringExtra5 = getIntent().getStringExtra("profileName");
        String strQ1 = x8.Q1(this.f144956p);
        if (stringExtra5 == null) {
            stringExtra5 = strQ1;
        }
        this.f144955o = stringExtra5;
        if (x8.K0(this.f144956p) || x8.K0(this.f144955o)) {
            P6("contact_info_social_googlecontacts", "", false);
        } else {
            P6("contact_info_social_googlecontacts", this.f144955o + '\n' + this.f144956p, false);
        }
        if (w1.s().equals(this.f144949f.h1())) {
            str = (String) n8.b().q().m(y2.USERINFO_PROFILE_WEIDIANINFO_STRING, null);
            m2.j("MicroMsg.ContactSocialInfoUI", "in self social info page, weishop info:%s", str);
        } else {
            str = this.f144949f.f248420w1;
            m2.j("MicroMsg.ContactSocialInfoUI", "weiShopInfo:%s", str);
        }
        if (!x8.K0(str)) {
            try {
                this.f144957q = new JSONObject(str);
            } catch (JSONException e16) {
                m2.n("MicroMsg.ContactSocialInfoUI", e16, "", new Object[0]);
                this.f144957q = null;
            }
        }
        JSONObject jSONObject = this.f144957q;
        if (jSONObject != null) {
            P6("contact_info_social_weishop", jSONObject.optString("ShopName"), true);
        } else {
            P6("contact_info_social_weishop", "", false);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("Contact_User");
        boolean z16 = x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f144959s = stringExtra;
        this.f144949f = ((o3) n8.b().r()).n(this.f144959s, true);
        initView();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(r rVar, Preference preference) {
        int iLastIndexOf;
        String str = preference.f186190q;
        m2.j("MicroMsg.ContactSocialInfoUI", str + " item has been clicked!", null);
        if (str.equals("contact_info_social_mobile")) {
            if (this.f144950g == null || this.f144949f == null) {
                return false;
            }
            if (((o3) n8.b().r()).h(this.f144950g.i())) {
                a aVar = this.f144950g;
                String[] stringArray = (aVar == null || x8.K0(aVar.f350861p)) ? getResources().getStringArray(R.array.f34862a4) : getResources().getStringArray(R.array.f34861a3);
                ((d) ((vr.v1) n0.c(vr.v1.class))).aa().getClass();
                e1.g(this, null, stringArray, null, new d4(this, stringArray));
                return false;
            }
            String str2 = this.f144951h;
            if (str2 == null || str2.length() == 0 || (iLastIndexOf = this.f144951h.lastIndexOf(32) + 1) <= 0) {
                return false;
            }
            M6(this.f144951h.substring(iLastIndexOf));
            return false;
        }
        if (str.equals("contact_info_social_qq")) {
            return false;
        }
        if (str.equals("contact_info_social_linkedin")) {
            String str3 = this.f144949f.f248418v1;
            if (x8.K0(str3)) {
                m2.e("MicroMsg.ContactSocialInfoUI", "this liurl is null!", null);
                return false;
            }
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str3);
            intent.putExtra("geta8key_username", w1.s());
            l.j(this, "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent, null);
            return false;
        }
        if (str.equals("contact_info_social_facebook") || str.equals("contact_info_social_googlecontacts") || !str.equals("contact_info_social_weishop") || this.f144957q == null) {
            return false;
        }
        if (n8.b().q().m(y2.USERINFO_PROFILE_WEIDIANINFO_ALERT_INT, null) == null) {
            e1.n(this, R.string.bhm, R.string.f46545yv, new f4(this), null);
            return false;
        }
        N6();
        return false;
    }
}
