package xp4;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.ContactListExpandPreference;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes7.dex */
public class t1 implements zw.f {

    /* renamed from: a */
    public final Context f426114a;

    /* renamed from: b */
    public com.tencent.mm.ui.base.preference.r f426115b;

    /* renamed from: c */
    public String f426116c;

    /* renamed from: f */
    public u1 f426119f;

    /* renamed from: j */
    public String f426123j;

    /* renamed from: d */
    public final HashMap f426117d = new HashMap();

    /* renamed from: e */
    public boolean f426118e = false;

    /* renamed from: g */
    public zw.i f426120g = null;

    /* renamed from: h */
    public View.OnClickListener f426121h = null;

    /* renamed from: i */
    public c2 f426122i = null;

    /* renamed from: k */
    public boolean f426124k = false;

    /* renamed from: l */
    public final View.OnClickListener f426125l = new p1(this);

    /* renamed from: m */
    public final zw.i f426126m = new q1(this);

    /* renamed from: n */
    public final zw.h f426127n = new r1(this);

    public t1(Context context) {
        s1 s1Var = new s1(this);
        this.f426114a = context;
        u1 u1Var = new u1(context);
        this.f426119f = u1Var;
        u1Var.f426133d = s1Var;
    }

    public final void a(String str) {
        u1 u1Var = this.f426119f;
        u1Var.C = str;
        boolean zE4 = com.tencent.mm.storage.d3.E4(str);
        u1Var.f426139m = zE4;
        if (!zE4 && bv4.n0.c(o3.class) != null) {
            ((s) ((o3) bv4.n0.c(o3.class))).getClass();
            u1Var.f426140n = bu0.z.f(str);
        }
        if (!u1Var.f426140n) {
            u1Var.f426143q = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(str);
        }
        if (u1Var.f426140n && bv4.n0.c(o3.class) != null) {
            o3 o3Var = (o3) bv4.n0.c(o3.class);
            String str2 = u1Var.C;
            ((s) o3Var).getClass();
            wu0.f fVar = new wu0.f();
            fVar.f417286g = cu0.r.k(str2);
            fVar.f417281b = true;
            fVar.f417298s = true;
            fVar.f417294o = R.raw.default_avatar;
            u1Var.E = fVar.a();
        }
        u1 u1Var2 = this.f426119f;
        u1Var2.A = this.f426118e;
        u1Var2.h();
        b();
    }

    public void b() {
        String strConcat;
        if (this.f426115b == null || this.f426116c == null) {
            return;
        }
        HashMap map = this.f426117d;
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.ui.base.preference.h0) this.f426115b).w((String) it.next());
        }
        map.clear();
        if (this.f426124k) {
            return;
        }
        int iN = ((com.tencent.mm.ui.base.preference.h0) this.f426115b).n(this.f426116c);
        zw.i iVar = this.f426120g;
        if (iVar == null) {
            iVar = this.f426126m;
        }
        View.OnClickListener onClickListener = this.f426121h;
        if (onClickListener == null) {
            onClickListener = this.f426125l;
        }
        com.tencent.mm.storage.e2 e2Var = this.f426119f.f426143q;
        boolean z16 = e2Var != null && e2Var.S0();
        u1 u1Var = this.f426119f;
        boolean zE4 = u1Var.f426140n ? u1Var.f426142p : com.tencent.mm.storage.d3.E4(u1Var.C);
        u1 u1Var2 = this.f426119f;
        if (u1Var2.f426140n) {
            z16 = u1Var2.f426141o;
        }
        int i16 = u1Var2.f426147u + ((!zE4 || z16) ? 2 : 1);
        Context context = this.f426114a;
        int iF = u1Var2.f(context);
        int i17 = 0;
        int i18 = 0;
        while (i17 < this.f426119f.getCount() && i17 < i16) {
            ContactListExpandPreference contactListExpandPreference = new ContactListExpandPreference(context, 1);
            if (i18 >= 0) {
                strConcat = "pref_contact_list_row_" + i18;
            } else {
                strConcat = "pref_contact_list_row_".concat(i18 == -1 ? "header" : i18 == -2 ? "footer" : "unkown");
            }
            contactListExpandPreference.J(strConcat);
            zw.j jVar = contactListExpandPreference.M;
            u1 u1Var3 = this.f426119f;
            j2 j2Var = (j2) jVar;
            j2Var.getClass();
            j2Var.f426005a = u1Var3;
            j2Var.f426006b = i18;
            j2 j2Var2 = (j2) contactListExpandPreference.M;
            j2Var2.f426007c = iF;
            j2Var2.f426008d = z16;
            j2Var2.f426012h = onClickListener;
            j2Var2.f426010f = this.f426127n;
            j2Var2.f426011g = iVar;
            ((com.tencent.mm.ui.base.preference.h0) this.f426115b).d(contactListExpandPreference, iN + i18);
            map.put(contactListExpandPreference.f186190q, contactListExpandPreference);
            i17 += iF;
            i18++;
        }
        c(false);
    }

    public void c(boolean z16) {
        for (Preference preference : this.f426117d.values()) {
            if (preference instanceof ContactListExpandPreference) {
                ((ContactListExpandPreference) preference).c0(z16);
            }
        }
    }
}
