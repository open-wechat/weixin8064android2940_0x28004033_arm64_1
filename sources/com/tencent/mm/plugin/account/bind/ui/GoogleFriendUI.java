package com.tencent.mm.plugin.account.bind.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.account.friend.ui.InviteFriendUI;
import com.tencent.mm.plugin.appbrand.jsapi.sensor.z;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.k7;
import com.tencent.rtmp.TXLiveConstants;
import ht4.y0;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import nz0.i;
import nz0.k;
import qz0.l3;
import qz0.o3;
import qz0.p3;
import qz0.q3;
import qz0.t3;
import qz0.u3;
import qz0.v3;
import qz0.w3;
import r53.i3;
import rg0.j1;
import rt.a0;
import rt.e0;
import rz0.m1;
import rz0.n1;
import rz0.q0;
import rz0.r0;
import rz0.t0;
import tw4.e1;
import ur.d;
import vr.v1;
import wq4.nq3;
import wq4.tw3;
import yz0.e;

/* loaded from: classes4.dex */
public class GoogleFriendUI extends MMActivity implements u0, AdapterView.OnItemClickListener, l3, e0 {

    /* renamed from: v */
    public static final /* synthetic */ int f68835v = 0;

    /* renamed from: e */
    public TextView f68836e;

    /* renamed from: f */
    public ListView f68837f;

    /* renamed from: g */
    public o3 f68838g;

    /* renamed from: h */
    public String f68839h;

    /* renamed from: m */
    public String f68841m;

    /* renamed from: n */
    public String f68842n;

    /* renamed from: o */
    public String f68843o;

    /* renamed from: q */
    public ProgressDialog f68845q;

    /* renamed from: r */
    public n1 f68846r;

    /* renamed from: u */
    public int f68849u;

    /* renamed from: i */
    public boolean f68840i = false;

    /* renamed from: p */
    public boolean f68844p = false;

    /* renamed from: s */
    public final ArrayList f68847s = new ArrayList();

    /* renamed from: t */
    public final HashMap f68848t = new HashMap();

    public static void K6(GoogleFriendUI googleFriendUI, u3 u3Var, ArrayList arrayList) {
        googleFriendUI.getClass();
        m2.j("MicroMsg.GoogleContact.GoogleFriendUI", "[handleGetGoogleContactListTaskReturn] success:%s", u3Var);
        if (u3Var == u3.SUCCESS && !googleFriendUI.f68844p) {
            googleFriendUI.f68846r = new n1(arrayList, googleFriendUI.f68849u, googleFriendUI.f68848t, googleFriendUI.f68842n);
            j1.d().g(googleFriendUI.f68846r);
            return;
        }
        if (u3Var == u3.NO_CONTACT) {
            googleFriendUI.M6();
            m2.j("MicroMsg.GoogleContact.GoogleFriendUI", "Google Contact is Empty.", null);
            googleFriendUI.N6(true);
            return;
        }
        if (u3Var != u3.ACCESS_DEDY) {
            if (googleFriendUI.f68844p) {
                return;
            }
            m2.j("MicroMsg.GoogleContact.GoogleFriendUI", "[handleGetGoogleContactListTaskReturn] start bindGoogleContactUI unknow error", null);
            googleFriendUI.M6();
            Intent intent = new Intent(googleFriendUI, (Class<?>) BindGoogleContactUI.class);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            a.d(googleFriendUI, arrayList2.toArray(), "com/tencent/mm/plugin/account/bind/ui/GoogleFriendUI", "handleGetGoogleContactListTaskReturn", "(Lcom/tencent/mm/plugin/account/bind/ui/GoogleFriendUI$FetchContactStatus;Ljava/util/ArrayList;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            googleFriendUI.startActivity((Intent) arrayList2.get(0));
            a.f(googleFriendUI, "com/tencent/mm/plugin/account/bind/ui/GoogleFriendUI", "handleGetGoogleContactListTaskReturn", "(Lcom/tencent/mm/plugin/account/bind/ui/GoogleFriendUI$FetchContactStatus;Ljava/util/ArrayList;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            googleFriendUI.finish();
            return;
        }
        googleFriendUI.M6();
        if (!w4.s(googleFriendUI)) {
            googleFriendUI.N6(false);
            return;
        }
        m2.j("MicroMsg.GoogleContact.GoogleFriendUI", "[handleGetGoogleContactListTaskReturn] start bindGoogleContactUI No Login or network unavaile.", null);
        Intent intent2 = new Intent(googleFriendUI, (Class<?>) BindGoogleContactUI.class);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(intent2);
        Collections.reverse(arrayList3);
        a.d(googleFriendUI, arrayList3.toArray(), "com/tencent/mm/plugin/account/bind/ui/GoogleFriendUI", "handleGetGoogleContactListTaskReturn", "(Lcom/tencent/mm/plugin/account/bind/ui/GoogleFriendUI$FetchContactStatus;Ljava/util/ArrayList;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        googleFriendUI.startActivity((Intent) arrayList3.get(0));
        a.f(googleFriendUI, "com/tencent/mm/plugin/account/bind/ui/GoogleFriendUI", "handleGetGoogleContactListTaskReturn", "(Lcom/tencent/mm/plugin/account/bind/ui/GoogleFriendUI$FetchContactStatus;Ljava/util/ArrayList;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        googleFriendUI.finish();
    }

    public final void L6(r0 r0Var, r0 r0Var2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(r0Var.field_googlegmail);
        m1 m1Var = new m1(arrayList);
        j1.d().g(m1Var);
        if (r0Var2 == null) {
            m1Var.f350974g = r0Var.field_googleitemid;
            r0Var.field_googlecgistatus = 0;
            ((i) ((e) n0.c(e.class))).getClass();
            k.ga().R0(r0Var);
        } else {
            m1Var.f350974g = r0Var2.field_googleitemid;
            r0Var2.field_googlecgistatus = 0;
            ((i) ((e) n0.c(e.class))).getClass();
            k.ga().R0(r0Var2);
        }
        this.f68838g.q();
    }

    public final void M6() {
        ProgressDialog progressDialog = this.f68845q;
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        this.f68845q.dismiss();
    }

    public final void N6(boolean z16) {
        this.f68836e.setVisibility(0);
        this.f68836e.setText(!w4.s(this) ? getString(R.string.fqw) : z16 ? getString(R.string.fqp) : getString(R.string.fqo));
    }

    public final void O6() {
        ProgressDialog progressDialog = this.f68845q;
        if (progressDialog == null || !progressDialog.isShowing()) {
            this.f68845q = e1.P(this, getString(R.string.yv), getString(R.string.zq), true, true, new t3(this));
        }
    }

    public final void P6() {
        if (this.f68840i) {
            this.f68842n = (String) j1.u().d().l(208901, null);
        } else {
            this.f68842n = (String) j1.u().d().l(208902, null);
            this.f68843o = (String) j1.u().d().l(208904, null);
        }
        if (TextUtils.isEmpty(this.f68842n) || (!this.f68840i && TextUtils.isEmpty(this.f68843o))) {
            startActivity(BindGoogleContactUI.class);
            finish();
        } else if (!this.f68840i) {
            O6();
            new w3(this, this.f68843o).execute(new Void[0]);
        } else {
            this.f68844p = false;
            O6();
            new v3(this, this, this.f68842n, null).execute(new Void[0]);
        }
    }

    @Override // rt.e0
    public void U(String str) {
        o3 o3Var = this.f68838g;
        if (o3Var != null) {
            o3Var.notifyDataSetChanged();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bi_;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.fqq);
        setBackBtn(new p3(this));
        this.f68836e = (TextView) findViewById(R.id.dez);
        ListView listView = (ListView) findViewById(R.id.gq8);
        this.f68837f = listView;
        listView.setAdapter((ListAdapter) this.f68838g);
        this.f68837f.setOnItemClickListener(this);
        k7 k7Var = new k7(true, true);
        k7Var.f197216i = new q3(this);
        addSearchMenu(true, k7Var);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        m2.j("MicroMsg.GoogleContact.GoogleFriendUI", "requestCode:%d, resultCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 == 2005) {
            if (i17 == -1) {
                this.f68840i = intent.getBooleanExtra("gpservices", false);
                P6();
            } else {
                this.f68840i = intent.getBooleanExtra("gpservices", false);
                finish();
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws ClassNotFoundException {
        super.onCreate(bundle);
        String str = (String) j1.u().d().l(208903, null);
        this.f68841m = str;
        if (TextUtils.isEmpty(str)) {
            finish();
        }
        this.f68849u = getIntent().getIntExtra("enter_scene", 0);
        o3 o3Var = new o3(this, this.f68841m);
        this.f68838g = o3Var;
        o3Var.f341093q = this;
        initView();
        boolean zB = q0.b(this);
        this.f68840i = zB;
        if (zB) {
            startActivityForResult(new Intent("com.tencent.mm.gms.CHECK_GP_SERVICES"), TXLiveConstants.PLAY_EVT_PLAY_PROGRESS);
        } else {
            P6();
        }
        ((i) ((e) n0.c(e.class))).getClass();
        t0 t0VarGa = k.ga();
        t0VarGa.f351015d.i("GoogleFriend", " delete from GoogleFriend");
        y0 y0Var = t0VarGa.f351016e;
        y0Var.b(5, y0Var, "");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((i) ((e) n0.c(e.class))).getClass();
        t0 t0VarGa = k.ga();
        t0VarGa.f351015d.i("GoogleFriend", " delete from GoogleFriend");
        y0 y0Var = t0VarGa.f351016e;
        y0Var.b(5, y0Var, "");
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/account/bind/ui/GoogleFriendUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        if (this.f68838g != null) {
            r0 r0Var = (r0) this.f68838g.getItem(i16 - this.f68837f.getHeaderViewsCount());
            if (r0Var != null) {
                String str = r0Var.field_username;
                d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str, true);
                if ((d3VarN == null || !d3VarN.u2()) && TextUtils.isEmpty(r0Var.field_nickname)) {
                    Intent intent = new Intent(this, (Class<?>) InviteFriendUI.class);
                    intent.putExtra("friend_type", 2);
                    intent.putExtra("friend_user_name", str);
                    intent.putExtra("friend_num", r0Var.field_googlegmail);
                    intent.putExtra("friend_nick", r0Var.field_googlename);
                    intent.putExtra("friend_weixin_nick", r0Var.field_nickname);
                    intent.putExtra("friend_googleID", r0Var.field_googleid);
                    intent.putExtra("friend_googleItemID", r0Var.field_googleitemid);
                    intent.putExtra("friend_scene", 58);
                    intent.putExtra("Contact_Scene", 58);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(intent);
                    Collections.reverse(arrayList2);
                    a.d(this, arrayList2.toArray(), "com/tencent/mm/plugin/account/bind/ui/GoogleFriendUI", "jumpToProfile", "(Lcom/tencent/mm/plugin/account/friend/model/GoogleFriendInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    startActivity((Intent) arrayList2.get(0));
                    a.f(this, "com/tencent/mm/plugin/account/bind/ui/GoogleFriendUI", "jumpToProfile", "(Lcom/tencent/mm/plugin/account/friend/model/GoogleFriendInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                } else {
                    Intent intent2 = new Intent();
                    intent2.putExtra("Contact_User", str);
                    intent2.putExtra("Contact_Nick", r0Var.field_nickname);
                    intent2.putExtra("Contact_ShowFMessageList", true);
                    intent2.putExtra("verify_gmail", r0Var.field_googlegmail);
                    intent2.putExtra("profileName", r0Var.field_googlename);
                    intent2.putExtra("Contact_Source_FMessage", 58);
                    intent2.putExtra("Contact_Scene", 58);
                    if (str != null && str.length() > 0) {
                        ((d) ((v1) n0.c(v1.class))).f375172d.i(intent2, getContext());
                    }
                }
            }
        }
        a.h(this, "com/tencent/mm/plugin/account/bind/ui/GoogleFriendUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        j1.d().a(z.CTRL_INDEX, this);
        j1.d().a(489, this);
        ((w) ((a0) n0.c(a0.class))).getClass();
        b1.da().f66469a.a(this, Looper.getMainLooper());
        o3 o3Var = this.f68838g;
        if (o3Var != null) {
            o3Var.q();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(i17);
        objArr[2] = TextUtils.isEmpty(str) ? "" : str;
        m2.j("MicroMsg.GoogleContact.GoogleFriendUI", "[onSceneEnd] errType:%d,errCode:%d,errMsg:%s", objArr);
        int type = n1Var.getType();
        if (i16 == 0 && i17 == 0) {
            if (type == 30 || type == 137) {
                if (this.f68838g != null) {
                    ((i) ((e) n0.c(e.class))).getClass();
                    k.ga().S0(null, 1);
                    this.f68838g.q();
                }
            } else if (type == 488) {
                tw3 tw3Var = (tw3) ((n1) n1Var).f350982d.f66621b.f66604a;
                synchronized (this) {
                    m2.j("MicroMsg.GoogleContact.GoogleFriendUI", "handleListGoogleContactCGIResponse Count:%d", Integer.valueOf(tw3Var.f411117d));
                    o3 o3Var = this.f68838g;
                    if (o3Var != null) {
                        o3Var.q();
                    }
                }
            } else if (type != 489) {
                m2.s("MicroMsg.GoogleContact.GoogleFriendUI", "Unknow scene type.", null);
            } else if (this.f68838g != null) {
                m1 m1Var = (m1) n1Var;
                m2.j("MicroMsg.GoogleContact.GoogleFriendUI", "count:%d", Integer.valueOf(((nq3) m1Var.f350971d.f66621b.f66604a).f405924d));
                String str2 = m1Var.f350974g;
                ((i) ((e) n0.c(e.class))).getClass();
                k.ga().S0(str2, 1);
                this.f68838g.q();
            }
        } else if (type == 30 || type == 137) {
            if (i17 == -87) {
                e1.r(this, getString(R.string.bc5), "");
            } else if ((i17 == -24 || i17 == -101) && !x8.K0(str)) {
                co.a.makeText(this, str, 1).show();
            }
            if (this.f68838g != null) {
                ((i) ((e) n0.c(e.class))).getClass();
                k.ga().S0(null, 2);
                this.f68838g.q();
            }
        } else if (type == 488) {
            N6(false);
        } else if (type != 489) {
            m2.s("MicroMsg.GoogleContact.GoogleFriendUI", "Unknow scene type.", null);
        } else if (this.f68838g != null) {
            m1 m1Var2 = (m1) n1Var;
            m2.j("MicroMsg.GoogleContact.GoogleFriendUI", "count:%d", Integer.valueOf(((nq3) m1Var2.f350971d.f66621b.f66604a).f405924d));
            String str3 = m1Var2.f350974g;
            ((i) ((e) n0.c(e.class))).getClass();
            k.ga().S0(str3, 1);
            this.f68838g.q();
        }
        M6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        j1.d().s(z.CTRL_INDEX, this);
        j1.d().s(489, this);
        ((w) ((a0) n0.c(a0.class))).getClass();
        b1.da().f66469a.j(this);
    }
}
