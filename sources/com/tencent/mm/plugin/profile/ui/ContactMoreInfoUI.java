package com.tencent.mm.plugin.profile.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import androidx.recyclerview.widget.LinearLayoutManager;
import bg3.b;
import bg3.c;
import bg3.f;
import bg3.h;
import bg3.i;
import bv4.n0;
import c75.r;
import c75.s;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.profile.half_screen.k1;
import com.tencent.mm.plugin.profile.j1;
import com.tencent.mm.plugin.profile.l1;
import com.tencent.mm.repairer.config.remark.RepairerConfigFriendPermissionFold;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import com.tencent.mm.storage.f2;
import com.tencent.mm.storage.v9;
import com.tencent.mm.storage.x9;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import di5.p;
import is4.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.p1;
import nt0.n8;
import oh5.g;
import oh5.n;
import pb3.t0;
import ph5.p0;
import r53.i3;
import ur.d;
import us4.m;
import vr.v1;
import yf3.a3;
import yf3.a4;
import yf3.b3;
import yf3.b4;
import yf3.c3;
import yf3.e3;
import yf3.g3;
import yf3.h3;
import yf3.i2;
import yf3.j2;
import yf3.j3;
import yf3.k2;
import yf3.k3;
import yf3.l2;
import yf3.l3;
import yf3.m3;
import yf3.n2;
import yf3.n3;
import yf3.o2;
import yf3.o3;
import yf3.q2;
import yf3.r2;
import yf3.s2;
import yf3.s3;
import yf3.t2;
import yf3.u2;
import yf3.u3;
import yf3.v2;
import yf3.w1;
import yf3.w2;
import yf3.w3;
import yf3.x1;
import yf3.x2;
import yf3.x3;
import yf3.y2;
import yf3.y3;
import yf3.z2;
import yf3.z3;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/profile/ui/ContactMoreInfoUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class ContactMoreInfoUI extends MMActivity {
    public static final /* synthetic */ int A = 0;

    /* renamed from: e, reason: collision with root package name */
    public WxRecyclerView f144928e;

    /* renamed from: f, reason: collision with root package name */
    public String f144929f;

    /* renamed from: g, reason: collision with root package name */
    public d3 f144930g;

    /* renamed from: h, reason: collision with root package name */
    public v9 f144931h;

    /* renamed from: i, reason: collision with root package name */
    public String f144932i;

    /* renamed from: n, reason: collision with root package name */
    public e2 f144934n;

    /* renamed from: p, reason: collision with root package name */
    public t0 f144936p;

    /* renamed from: r, reason: collision with root package name */
    public String f144938r;

    /* renamed from: s, reason: collision with root package name */
    public String f144939s;

    /* renamed from: t, reason: collision with root package name */
    public String f144940t;

    /* renamed from: u, reason: collision with root package name */
    public long f144941u;

    /* renamed from: v, reason: collision with root package name */
    public String f144942v;

    /* renamed from: y, reason: collision with root package name */
    public String f144945y;

    /* renamed from: m, reason: collision with root package name */
    public final LifecycleScope f144933m = new LifecycleScope("MicroMsg.ContactMoreInfoUI", null, 1);

    /* renamed from: o, reason: collision with root package name */
    public final h f144935o = new h();

    /* renamed from: q, reason: collision with root package name */
    public final List f144937q = new ArrayList();

    /* renamed from: w, reason: collision with root package name */
    public final g f144943w = oh5.h.a(new w1(this));

    /* renamed from: x, reason: collision with root package name */
    public final g f144944x = oh5.h.a(new b4(this));

    /* renamed from: z, reason: collision with root package name */
    public final q3 f144946z = new q3(Looper.getMainLooper());

    public static final void K6(ContactMoreInfoUI contactMoreInfoUI, c cVar, d3 d3Var, int i16) {
        contactMoreInfoUI.getClass();
        cVar.f15683i = true;
        cVar.f15691t = new x1(contactMoreInfoUI, d3Var, i16);
    }

    public static final void L6(ContactMoreInfoUI contactMoreInfoUI, d3 d3Var, int i16) {
        if (d3Var == null) {
            contactMoreInfoUI.getClass();
            return;
        }
        boolean z16 = true;
        l1.fa(contactMoreInfoUI.getIntent(), i16, 1, d3Var.h1());
        m2.j("MicroMsg.ContactMoreInfoUI", "click event", null);
        if (d3Var.u2()) {
            Intent intent = new Intent(contactMoreInfoUI.getIntent());
            intent.putExtra("Contact_User", d3Var.h1());
            intent.putExtra("scroll_to", i16);
            intent.putExtra("view_mode", true);
            ((d) ((v1) n0.c(v1.class))).f375172d.j(intent, contactMoreInfoUI);
            return;
        }
        String str = contactMoreInfoUI.f144929f;
        if (str == null) {
            str = "";
        }
        m2.j("MicroMsg.ContactMoreInfoUI", "username is " + str + ", contact: " + d3Var.h1() + ", nickname: " + d3Var.S0() + ", remark: " + d3Var.F0() + ", username: " + contactMoreInfoUI.f144929f, null);
        if (x8.K0(str)) {
            m2.s("MicroMsg.ContactMoreInfoUI", "view stranger remark, username is null", null);
            return;
        }
        String stringExtra = contactMoreInfoUI.getIntent().getStringExtra("Contact_Nick");
        m2.j("MicroMsg.ContactMoreInfoUI", "nickname: " + stringExtra, null);
        Intent intent2 = new Intent(contactMoreInfoUI.getIntent());
        intent2.putExtra("Contact_mode_name_type", 0);
        intent2.putExtra("Contact_ModStrangerRemark", true);
        intent2.putExtra("Contact_User", str);
        String strS0 = d3Var.S0();
        if (!(strS0 == null || strS0.length() == 0)) {
            stringExtra = strS0;
        }
        intent2.putExtra("Contact_Nick", stringExtra);
        String strF0 = d3Var.F0();
        if (strF0 != null && strF0.length() != 0) {
            z16 = false;
        }
        if (z16) {
            v9 v9Var = contactMoreInfoUI.f144931h;
            strF0 = v9Var != null ? v9Var.field_conRemark : null;
        }
        intent2.putExtra("Contact_RemarkName", strF0);
        Intent intent3 = contactMoreInfoUI.getIntent();
        int intExtra = intent3 != null ? intent3.getIntExtra("key_label_click_source", 0) : 0;
        if (intExtra != 0) {
            intent2.putExtra("CONTACT_INFO_UI_SOURCE", intExtra);
        }
        ((d) ((v1) n0.c(v1.class))).f375172d.v(intent2, contactMoreInfoUI);
    }

    public static /* synthetic */ void P6(ContactMoreInfoUI contactMoreInfoUI, int i16, p pVar, p pVar2, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            pVar = w3.f436042d;
        }
        if ((i17 & 4) != 0) {
            pVar2 = x3.f436066d;
        }
        contactMoreInfoUI.O6(i16, pVar, pVar2);
    }

    public final void M6(c cVar, d3 d3Var, f fVar, boolean z16) {
        j1 j1Var = j1.f144791a;
        Intent intent = getIntent();
        o.f(intent, "getIntent(...)");
        List listH = j1Var.h(d3Var, intent);
        String strR = a.r(this, R.string.o2m);
        o.f(strR, "getString(...)");
        cVar.f15681g = ph5.n0.e0(listH, strR, null, null, 0, null, null, 62, null);
        if (z16) {
            l.d(m.b(this), p1.f293214a, null, new s3(cVar, fVar, this, d3Var, listH, null), 2, null);
        } else {
            o.g(fVar, "<set-?>");
            cVar.f15688q = fVar;
        }
    }

    public final boolean N6() {
        d3 d3Var = this.f144930g;
        return (d3Var != null && !d3Var.u2()) && getIntent().getBooleanExtra("User_Verify", false);
    }

    public final void O6(int i16, p pVar, p pVar2) {
        c cVar;
        h hVar = this.f144935o;
        c cVar2 = new c(((ArrayList) hVar.f15701d).size(), i16, i16, null, Integer.MAX_VALUE, false, null, null, null, null, f.f15697e, p0.f327427d, null, b.f15677d);
        Object obj = this.f144930g;
        if (obj != null) {
            cVar = cVar2;
            pVar.invoke(cVar, obj);
        } else {
            cVar = cVar2;
        }
        ((ArrayList) hVar.f15701d).add(cVar);
        ((ArrayList) this.f144937q).add(new y3(this, pVar2, cVar));
    }

    public final void Q6(int i16, int i17) {
        h hVar = this.f144935o;
        ((ArrayList) hVar.f15701d).add(new bg3.d(((ArrayList) hVar.f15701d).size(), i16, i17, true));
    }

    public final void R6() {
        getIntent().getBooleanExtra("Is_RoomOwner", false);
        this.f144932i = getIntent().getStringExtra("Contact_ChatRoomId");
        this.f144929f = getIntent().getStringExtra("Contact_User");
        d3 d3VarN = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(this.f144929f, true);
        this.f144930g = d3VarN;
        if (!x8.K0(d3VarN != null ? d3VarN.Q0() : null)) {
            s53.n0 n0VarRa = ((u1) ((i3) rg0.j1.s(i3.class))).Ra();
            d3 d3Var = this.f144930g;
            this.f144931h = ((x9) n0VarRa).G0(d3Var != null ? d3Var.Q0() : null);
        }
        v9 v9Var = this.f144931h;
        if (v9Var == null || v9Var.systemRowid < 0) {
            this.f144931h = ((x9) ((u1) ((i3) rg0.j1.s(i3.class))).Ra()).G0(this.f144929f);
        }
        StringBuilder sb6 = new StringBuilder();
        d3 d3Var2 = this.f144930g;
        sb6.append(d3Var2 != null ? d3Var2.Q0() : null);
        sb6.append(" ?: ");
        d3 d3Var3 = this.f144930g;
        sb6.append(d3Var3 != null ? d3Var3.h1() : null);
        sb6.append(" ?: ");
        sb6.append(this.f144929f);
        sb6.append(", nickname: ");
        d3 d3Var4 = this.f144930g;
        sb6.append((Object) (d3Var4 != null ? d3Var4.C2 : null));
        sb6.append(", ");
        d3 d3Var5 = this.f144930g;
        sb6.append(d3Var5 != null ? d3Var5.k2() : null);
        sb6.append(", ");
        d3 d3Var6 = this.f144930g;
        sb6.append(d3Var6 != null ? d3Var6.S0() : null);
        sb6.append(", stranger: ");
        sb6.append(this.f144931h);
        m2.j("MicroMsg.ContactMoreInfoUI", sb6.toString(), null);
        this.f144938r = getIntent().getStringExtra("KLinkedInAddFriendNickName");
        this.f144939s = getIntent().getStringExtra("KLinkedInAddFriendPubUrl");
        this.f144940t = getIntent().getStringExtra("verify_gmail");
        getIntent().getStringExtra("profileName");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a26;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        WxRecyclerView wxRecyclerView;
        super.onCreate(bundle);
        R6();
        StringBuilder sb6 = new StringBuilder("onCreate, contact: ");
        sb6.append(this.f144930g);
        sb6.append(", isContact:");
        d3 d3Var = this.f144930g;
        sb6.append(d3Var != null ? Boolean.valueOf(d3Var.u2()) : null);
        sb6.append(" desc: ");
        d3 d3Var2 = this.f144930g;
        sb6.append(d3Var2 != null ? d3Var2.f248410r1 : null);
        sb6.append(", stranger: ");
        sb6.append(this.f144931h);
        sb6.append(", stranger desc: ");
        v9 v9Var = this.f144931h;
        sb6.append(v9Var != null ? v9Var.field_conDescription : null);
        sb6.append(", chatRoomName: ");
        sb6.append(getIntent().getStringExtra("Contact_RoomNickname"));
        sb6.append(", addScene: ");
        sb6.append(((Number) ((n) this.f144943w).getValue()).intValue());
        sb6.append(" searchMobile:");
        sb6.append((String) ((n) this.f144944x).getValue());
        m2.j("MicroMsg.ContactMoreInfoUI", sb6.toString(), null);
        if (!x8.K0(this.f144932i)) {
            this.f144934n = ((f2) n8.b().m()).G0(this.f144932i);
        }
        setMMTitle(R.string.nu_);
        k1 k1Var = (k1) component(k1.class);
        u3 u3Var = new u3(this);
        k1Var.getClass();
        k1Var.f144724g = u3Var;
        setBackBtn(new t2(this));
        d3 d3Var3 = this.f144930g;
        Q6(d3.d4(d3Var3 != null ? d3Var3.h1() : null) ? R.string.n_i : R.string.n_h, R.dimen.f36384j);
        O6(R.string.f48373gy2, new e3(this), new yf3.i3(this));
        d3 d3Var4 = this.f144930g;
        if (!d3.d4(d3Var4 != null ? d3Var4.h1() : null)) {
            O6(R.string.gxv, new j3(this), new k3(this));
            O6(R.string.gxu, l3.f435713d, new m3(this));
            O6(R.string.gxx, new n3(this), new o3(this));
            O6(R.string.n_6, new i2(this), new j2(this));
        }
        boolean z16 = false;
        if (qy1.d.g().c(new RepairerConfigFriendPermissionFold()) == 2) {
            d3 d3Var5 = this.f144930g;
            if (d3Var5 != null && d3Var5.u2()) {
                z16 = true;
            }
            if (z16 || N6()) {
                d3 d3Var6 = this.f144930g;
                if (!d3.d4(d3Var6 != null ? d3Var6.h1() : null)) {
                    Q6(R.string.n_3, R.dimen.f36687hp);
                }
                O6(R.string.n_c, k2.f435688d, new l2(this));
            }
        }
        Q6(R.string.n_8, R.dimen.f36687hp);
        O6(R.string.bcy, yf3.m2.f435742d, new n2(this));
        O6(R.string.f46934be5, o2.f435787d, new q2(this));
        O6(R.string.n_4, r2.f435888d, new s2(this));
        O6(R.string.bda, u2.f435981d, new v2(this));
        O6(R.string.bhc, w2.f436041d, new x2(this));
        O6(R.string.biq, y2.f436090d, new z2(this));
        P6(this, R.string.mf8, null, new a3(this), 2, null);
        P6(this, R.string.bd8, null, b3.f435392d, 2, null);
        P6(this, R.string.bhh, null, new c3(this), 2, null);
        P6(this, R.string.bhl, null, new yf3.d3(this), 2, null);
        P6(this, R.string.bhf, null, new g3(this), 2, null);
        P6(this, R.string.bhj, null, new h3(this), 2, null);
        h hVar = this.f144935o;
        ((ArrayList) hVar.f15701d).add(new bg3.a(((ArrayList) hVar.f15701d).size(), R.dimen.akf));
        this.f144936p = new t0(hVar, this, new s() { // from class: com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI$initItems$32
            @Override // c75.s
            public r getItemConvert(int type) {
                return type != 0 ? type != 1 ? new i() : new bg3.o() : new bg3.n();
            }
        }, true);
        WxRecyclerView wxRecyclerView2 = (WxRecyclerView) findViewById(R.id.m7k);
        wxRecyclerView2.setItemAnimator(null);
        wxRecyclerView2.setAdapter(this.f144936p);
        wxRecyclerView2.setLayoutManager(new LinearLayoutManager(this));
        this.f144928e = wxRecyclerView2;
        Intent intent = getIntent();
        d3 d3Var7 = this.f144930g;
        l1.fa(intent, 45, 1, d3Var7 != null ? d3Var7.h1() : null);
        int intExtra = getIntent().getIntExtra("scroll_to", -1);
        if (intExtra > 0 && (wxRecyclerView = this.f144928e) != null) {
            wxRecyclerView.post(new z3(this, intExtra));
        }
        ((u70.k2) component(u70.k2.class)).f370521m = true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        LifecycleScope lifecycleScope = this.f144933m;
        if (lifecycleScope != null) {
            lifecycleScope.onDestroy();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        MvvmList mvvmList;
        super.onResume();
        R6();
        m2.j("MicroMsg.ContactMoreInfoUI", "onResume, data: ".concat(ph5.n0.e0(this.f144935o.f15701d, "\n", null, null, 0, null, a4.f435368d, 30, null)), null);
        Iterator it = this.f144937q.iterator();
        while (it.hasNext()) {
            ((di5.a) it.next()).invoke();
        }
        t0 t0Var = this.f144936p;
        if (t0Var == null || (mvvmList = t0Var.H) == null) {
            return;
        }
        MvvmList.q(mvvmList, null, 1, null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        o.g(set, "set");
        set.add(sz2.m.class);
        set.add(k1.class);
        set.add(u70.k2.class);
        super.superImportUIComponents(set);
    }
}
