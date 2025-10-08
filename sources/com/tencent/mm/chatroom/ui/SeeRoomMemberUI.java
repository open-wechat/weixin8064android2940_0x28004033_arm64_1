package com.tencent.mm.chatroom.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;
import com.tencent.mm.R;
import com.tencent.mm.chatroom.ui.ChatroomInfoUI;
import com.tencent.mm.plugin.appbrand.jsapi.ic;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class SeeRoomMemberUI extends MMActivity implements com.tencent.mm.modelbase.u0, pm.b {

    /* renamed from: z */
    public static int f60995z = 5;

    /* renamed from: e */
    public GridView f60996e;

    /* renamed from: f */
    public s9 f60997f;

    /* renamed from: g */
    public com.tencent.mm.storage.e2 f60998g;

    /* renamed from: h */
    public String f60999h;

    /* renamed from: i */
    public String f61000i;

    /* renamed from: m */
    public String f61001m;

    /* renamed from: n */
    public String f61002n;

    /* renamed from: o */
    public String f61003o;

    /* renamed from: p */
    public boolean f61004p;

    /* renamed from: q */
    public boolean f61005q;

    /* renamed from: r */
    public String f61006r;

    /* renamed from: s */
    public String f61007s;

    /* renamed from: t */
    public MMEditText f61008t;

    /* renamed from: u */
    public boolean f61009u;

    /* renamed from: v */
    public int f61010v;

    /* renamed from: w */
    public int f61011w;

    /* renamed from: x */
    public int f61012x;

    /* renamed from: y */
    public final AdapterView.OnItemClickListener f61013y = new j9(this);

    public static String L6(com.tencent.mm.storage.e2 e2Var, String str) {
        return e2Var == null ? "" : e2Var.I0(str);
    }

    public final void K6(String str) {
        if (str == null || str.equals("")) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        com.tencent.mm.roomsdk.model.factory.a aVarB = ((r80.e) ((s80.e) bv4.n0.c(s80.e.class))).aa(this.f61000i).b(this.f61000i, linkedList, 0);
        aVarB.f181769b = new l9(this);
        aVarB.f181770c = new m9(this);
        aVarB.c(this, getString(R.string.yv), getString(R.string.i4_), true, true, new n9(this, aVarB));
    }

    public int M6(Context context) {
        if (context == null) {
            return 0;
        }
        int width = (int) ((((WindowManager) context.getSystemService("window")).getDefaultDisplay().getWidth() - (context.getResources().getDimension(R.dimen.hp) * 1.0f)) / ((int) ((context.getResources().getDimension(R.dimen.hx) * 2.0f) + context.getResources().getDimension(R.dimen.i3))));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SeeRoomMemberUI", "[getWrapColNum] :%s", Integer.valueOf(width));
        f60995z = width;
        return width;
    }

    @Override // pm.b
    public void c1() {
        if (this.f60998g != null) {
            setMMTitle(this.f60999h + "(" + this.f60998g.J0().size() + ")");
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cjb;
    }

    @Override // pm.b
    public void i1() {
        com.tencent.mm.storage.f2 f2VarA = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a();
        String str = this.f61001m;
        if (str == null) {
            str = this.f61000i;
        }
        this.f60998g = f2VarA.G0(str);
        iw.i iVar = (iw.i) bv4.n0.c(iw.i.class);
        String str2 = this.f61000i;
        ((hw.a) iVar).getClass();
        runOnUiThread(new k9(this, nt0.s1.m(str2)));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(this.f60999h + "(" + this.f61010v + ")");
        setBackBtn(new e9(this));
        this.f61008t = (MMEditText) findViewById(R.id.k13);
        GridView gridView = (GridView) findViewById(R.id.bgx);
        this.f60996e = gridView;
        gridView.setNumColumns(M6(this));
        this.f60996e.setColumnWidth(getResources().getDimensionPixelSize(R.dimen.hp));
        com.tencent.mm.storage.e2 e2Var = this.f60998g;
        String str = this.f61000i;
        LinkedList linkedList = new LinkedList();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(null)) {
            throw null;
        }
        com.tencent.mm.storage.g9 g9VarE0 = ((com.tencent.mm.storage.h9) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Na()).e0("@t.qq.com");
        if (g9VarE0 != null) {
            linkedList.add(g9VarE0.f183412b);
        }
        this.f60997f = new s9(this, this, e2Var, str, linkedList, this.f61007s);
        this.f61008t.addTextChangedListener(new f9(this));
        this.f60996e.setOnItemClickListener(this.f61013y);
        this.f60996e.setOnItemLongClickListener(new i9(this));
        this.f60996e.setAdapter((ListAdapter) this.f60997f);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        boolean z16 = true;
        if (i16 != 1) {
            if (i16 == 2 && intent != null) {
                K6(intent.getStringExtra("Select_Contact"));
                return;
            }
            return;
        }
        if (intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("Select_Contact");
        ChatroomInfoUI.LocalHistoryInfo localHistoryInfo = (ChatroomInfoUI.LocalHistoryInfo) intent.getParcelableExtra("select_record_msg_info");
        if (com.tencent.mm.storage.d3.A4(this.f61000i) && !nt0.b2.C(this.f61000i) && !nt0.q1.a(stringExtra)) {
            tw4.e1.r(this, getString(R.string.i5c), getString(R.string.yv));
            return;
        }
        String strS = nt0.w1.s();
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (strS == null) {
            strS = "";
        }
        if (!strS.equals(stringExtra)) {
            iw.i iVar = (iw.i) bv4.n0.c(iw.i.class);
            String str = this.f61000i;
            ((hw.a) iVar).getClass();
            List listM = nt0.s1.m(str);
            boolean z18 = false;
            if (listM != null) {
                Iterator it = listM.iterator();
                while (it.hasNext()) {
                    if (((String) it.next()).equals(stringExtra)) {
                        z18 = true;
                    }
                }
            }
            z16 = z18;
        }
        if (z16) {
            tw4.e1.r(this, getString(R.string.d8), getString(R.string.yv));
        } else {
            if (com.tencent.mm.sdk.platformtools.x8.P1(stringExtra.split(",")) == null) {
                return;
            }
            new pm.n(this, this.f61000i, intent.getStringExtra("Select_Contact"), localHistoryInfo, intent.getLongExtra("select_record_fake_msg_id", 0L), this);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f60996e.setNumColumns(M6(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(219L, 2L, 1L, true);
        rg0.j1.n().f345592b.a(ic.CTRL_INDEX, this);
        this.f61000i = getIntent().getStringExtra("RoomInfo_Id");
        this.f61001m = getIntent().getStringExtra("Chat_User");
        getIntent().getStringExtra("Chatroom_member_list");
        this.f61004p = getIntent().getBooleanExtra("Is_Chatroom", true);
        this.f61005q = getIntent().getBooleanExtra("Is_Lbsroom", false);
        this.f61009u = getIntent().getBooleanExtra("Is_RoomOwner", false);
        this.f61007s = getIntent().getStringExtra("room_owner_name");
        this.f60999h = getIntent().getStringExtra("Add_address_titile");
        com.tencent.mm.storage.f2 f2VarA = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a();
        String str = this.f61001m;
        if (str == null) {
            str = this.f61000i;
        }
        this.f60998g = f2VarA.G0(str);
        this.f61010v = getIntent().getIntExtra("room_member_count", 0);
        this.f61006r = getIntent().getStringExtra("room_name");
        this.f61011w = getIntent().getIntExtra("offset", 0);
        this.f61012x = getIntent().getIntExtra("first_pos", 0);
        initView();
        if (this.f60997f != null) {
            i1();
            this.f60996e.setSelection(this.f61012x * f60995z < this.f60997f.getCount() ? this.f61012x * f60995z : this.f60997f.getCount() - 1);
            this.f60996e.postDelayed(new d9(this), 100L);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        rg0.j1.n().f345592b.s(ic.CTRL_INDEX, this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        s9 s9Var = this.f60997f;
        if (s9Var != null) {
            s9Var.c(this.f61008t.getText().toString());
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        tl.a aVarB = tl.a.b(str);
        if (aVarB != null) {
            aVarB.c(this, null, null);
        }
    }
}
