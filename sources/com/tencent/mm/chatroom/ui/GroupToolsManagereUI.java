package com.tencent.mm.chatroom.ui;

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.chatroom.storage.GroupToolItem;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class GroupToolsManagereUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ int f60825w = 0;

    /* renamed from: e, reason: collision with root package name */
    public LinearLayout f60826e;

    /* renamed from: f, reason: collision with root package name */
    public RecyclerView f60827f;

    /* renamed from: g, reason: collision with root package name */
    public LinearLayout f60828g;

    /* renamed from: h, reason: collision with root package name */
    public RecyclerView f60829h;

    /* renamed from: m, reason: collision with root package name */
    public d3 f60831m;

    /* renamed from: n, reason: collision with root package name */
    public androidx.recyclerview.widget.f1 f60832n;

    /* renamed from: o, reason: collision with root package name */
    public e3 f60833o;

    /* renamed from: p, reason: collision with root package name */
    public d3 f60834p;

    /* renamed from: s, reason: collision with root package name */
    public String f60837s;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f60830i = null;

    /* renamed from: q, reason: collision with root package name */
    public rm.h f60835q = null;

    /* renamed from: r, reason: collision with root package name */
    public LinkedList f60836r = new LinkedList();

    /* renamed from: t, reason: collision with root package name */
    public boolean f60838t = false;

    /* renamed from: u, reason: collision with root package name */
    public int f60839u = 0;

    /* renamed from: v, reason: collision with root package name */
    public final x2 f60840v = new o2(this);

    public final boolean K6() {
        if (this.f60838t) {
            tw4.e1.B(this, getString(R.string.ays), "", getString(R.string.ayu), getString(R.string.ayt), false, new r2(this), new s2(this));
        } else {
            km.m0.a(this.f60837s, 1, this.f60839u, this.f60835q.f346926t.size());
            finish();
        }
        return true;
    }

    public final void L6() {
        if (this.f60838t) {
            enableOptionMenu(0, true);
        } else {
            enableOptionMenu(0, false);
        }
    }

    public final void M6() {
        if (this.f60835q.f346926t.size() > 0) {
            this.f60826e.setVisibility(0);
        } else {
            this.f60826e.setVisibility(8);
        }
        if (this.f60836r.size() > 0) {
            this.f60828g.setVisibility(0);
        } else {
            this.f60828g.setVisibility(8);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44518sp;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.f35332c));
        setBackGroundColorResource(R.color.f35332c);
        setBackBtn(new p2(this));
        addTextOptionMenu(0, getString(R.string.ayv), new t2(this), null, com.tencent.mm.ui.xa.GREEN);
        L6();
        this.f60826e = (LinearLayout) findViewById(R.id.jb8);
        this.f60827f = (RecyclerView) findViewById(R.id.jb9);
        this.f60828g = (LinearLayout) findViewById(R.id.jb6);
        this.f60829h = (RecyclerView) findViewById(R.id.jb7);
        this.f60833o = new e3(getContext());
        this.f60827f.setLayoutManager(new LinearLayoutManager(this));
        this.f60827f.N(this.f60833o);
        AppCompatActivity context = getContext();
        LinkedList linkedList = this.f60835q.f346926t;
        x2 x2Var = this.f60840v;
        d3 d3Var = new d3(context, true, linkedList, x2Var);
        this.f60831m = d3Var;
        this.f60827f.setAdapter(d3Var);
        this.f60831m.notifyDataSetChanged();
        this.f60829h.setLayoutManager(new LinearLayoutManager(this));
        this.f60829h.N(this.f60833o);
        this.f60834p = new d3(getContext(), false, this.f60836r, x2Var);
        if (this.f60835q.E0()) {
            this.f60834p.f61187f = false;
        }
        this.f60829h.setAdapter(this.f60834p);
        this.f60834p.notifyDataSetChanged();
        M6();
        androidx.recyclerview.widget.f1 f1Var = new androidx.recyclerview.widget.f1(new v2(this.f60835q.f346926t, new q2(this)));
        this.f60832n = f1Var;
        f1Var.h(this.f60827f);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setSoftInputMode(32);
        String stringExtra = getIntent().getStringExtra("key_chatroomname");
        this.f60837s = stringExtra;
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.roomtools.GroupToolsManagereUI", "mChatRoomName is null", null);
            finish();
        } else {
            rm.h hVarX0 = ((nm.j) bv4.n0.c(nm.j.class)).ga().x0(this.f60837s);
            this.f60835q = hVarX0;
            if (hVarX0 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.roomtools.GroupToolsManagereUI", "tools is null", null);
                finish();
            } else {
                ArrayList parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("key_recent_use_tools");
                if (parcelableArrayListExtra == null) {
                    this.f60836r = new LinkedList();
                } else {
                    this.f60836r.addAll(parcelableArrayListExtra);
                }
                Iterator it = this.f60835q.f346926t.iterator();
                while (it.hasNext()) {
                    GroupToolItem groupToolItem = (GroupToolItem) it.next();
                    if (this.f60836r.contains(groupToolItem)) {
                        this.f60836r.remove(groupToolItem);
                    }
                }
                this.f60839u = this.f60835q.f346926t.size();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomtools.GroupToolsManagereUI", "mChatRoomName is %s, recentUseToolItemList:%s", this.f60837s, Integer.valueOf(this.f60836r.size()));
            }
        }
        initView();
        rg0.j1.d().a(3546, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        rg0.j1.d().s(3546, this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyUp(i16, keyEvent);
        }
        K6();
        return true;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomtools.GroupToolsManagereUI", "onSceneEnd errType = %d, errCode = %d, errMsg = %s, scenetype:%s", Integer.valueOf(i16), Integer.valueOf(i17), str, Integer.valueOf(n1Var.getType()));
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f60830i;
        if (r3Var != null && r3Var.isShowing()) {
            this.f60830i.dismiss();
        }
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomtools.GroupToolsManagereUI", "onSceneEnd result:%s", Boolean.valueOf(((nm.j) bv4.n0.c(nm.j.class)).ga().update(this.f60835q, new String[0])));
            km.m0.a(this.f60837s, 3, this.f60839u, this.f60835q.f346926t.size());
            finish();
        } else {
            AppCompatActivity context = getContext();
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                str = getString(R.string.k4u);
            }
            tw4.u7.makeText(context, str, 0).show();
        }
    }
}
