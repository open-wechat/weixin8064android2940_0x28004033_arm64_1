package com.tencent.mm.plugin.announcement;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.OplogServiceResultEvent;
import com.tencent.mm.autogen.mmdata.rpt.ViewRoomDescTipsStruct;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.ui.span.k1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.q3;
import com.tencent.mm.ui.tools.z3;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.xa;
import dl.xn;
import nt0.x1;
import q51.z1;
import qp4.m1;
import r53.i3;
import rd5.t0;
import rg0.j1;
import tw4.e1;
import wq4.kp5;

/* loaded from: classes7.dex */
public class RoomCardUI extends MMActivity implements u0 {

    /* renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f70320y = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f70321e;

    /* renamed from: f, reason: collision with root package name */
    public String f70322f;

    /* renamed from: g, reason: collision with root package name */
    public int f70323g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f70324h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f70325i;

    /* renamed from: m, reason: collision with root package name */
    public String f70326m;

    /* renamed from: n, reason: collision with root package name */
    public String f70327n;

    /* renamed from: o, reason: collision with root package name */
    public long f70328o;

    /* renamed from: p, reason: collision with root package name */
    public r3 f70329p;

    /* renamed from: q, reason: collision with root package name */
    public MMEditText f70330q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f70331r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f70332s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f70333t;

    /* renamed from: u, reason: collision with root package name */
    public LinearLayout f70334u;

    /* renamed from: v, reason: collision with root package name */
    public LinearLayout f70335v;

    /* renamed from: w, reason: collision with root package name */
    public z3 f70336w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f70337x;

    public RoomCardUI() {
        new IListener<OplogServiceResultEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.announcement.RoomCardUI.13
            {
                this.__eventId = 1984241019;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                r3 r3Var;
                xn xnVar = ((OplogServiceResultEvent) iEvent).f51950g;
                String str = xnVar.f214589b;
                String str2 = xnVar.f214590c;
                int i16 = xnVar.f214588a;
                RoomCardUI roomCardUI = RoomCardUI.this;
                if (i16 != 0 && str2 != null) {
                    e1.r(roomCardUI, str2, str);
                    int i17 = RoomCardUI.f70320y;
                    roomCardUI.getClass();
                } else if (i16 == 0) {
                    if (roomCardUI.f70337x) {
                        roomCardUI.Q6(roomCardUI.f70330q.getText().toString());
                    } else {
                        roomCardUI.M6();
                    }
                }
                if (roomCardUI.f70337x || (r3Var = roomCardUI.f70329p) == null || !r3Var.isShowing()) {
                    return false;
                }
                roomCardUI.f70329p.dismiss();
                return false;
            }
        };
        this.f70337x = false;
    }

    public static void K6(RoomCardUI roomCardUI, int i16) {
        long j16;
        roomCardUI.getClass();
        ViewRoomDescTipsStruct viewRoomDescTipsStruct = new ViewRoomDescTipsStruct();
        viewRoomDescTipsStruct.p(roomCardUI.f70321e);
        viewRoomDescTipsStruct.f58715f = roomCardUI.f70323g;
        if (roomCardUI.f70324h) {
            j16 = 1;
        } else {
            j16 = roomCardUI.f70325i ? 2 : 0;
        }
        viewRoomDescTipsStruct.f58714e = j16;
        viewRoomDescTipsStruct.q("" + roomCardUI.f70328o);
        viewRoomDescTipsStruct.f58716g = (long) i16;
        viewRoomDescTipsStruct.k();
    }

    public final void L6() {
        if (O6()) {
            enableOptionMenu(true);
        } else {
            enableOptionMenu(false);
        }
    }

    public final void M6() {
        Intent intent = new Intent();
        intent.putExtra("room_name", this.f70322f);
        intent.putExtra("room_notice", this.f70326m);
        setResult(-1, intent);
        finish();
    }

    public final void N6() {
        if (!this.f70324h && !this.f70325i) {
            setResult(0);
            finish();
            return;
        }
        if (!O6()) {
            setResult(0);
            finish();
            return;
        }
        r1 r1Var = new r1(this);
        r1Var.g(getString(R.string.i3s));
        r1Var.m(R.string.i3u);
        r1Var.l(new l0(this));
        r1Var.j(getString(R.string.i3t));
        r1Var.i(new k0(this));
        r1Var.o();
    }

    public final boolean O6() {
        String string = this.f70330q.getText().toString();
        if (x8.K0(string)) {
            return !x8.K0(this.f70326m);
        }
        String str = this.f70326m;
        return str == null || !str.equals(string);
    }

    public final void P6(int i16, int i17, String str) {
        r3 r3Var = this.f70329p;
        if (r3Var != null && r3Var.isShowing()) {
            this.f70329p.dismiss();
        }
        r3 r3Var2 = this.f70329p;
        if (r3Var2 != null && r3Var2.isShowing()) {
            this.f70329p.dismiss();
        }
        if (i16 == 0 && i17 == 0) {
            m2.j("MicroMsg.RoomInfoUI", "dz[onSceneEnd : set announcement successfully!]", null);
            this.f70326m = this.f70330q.getText().toString();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(219L, 15L, 1L, true);
            M6();
            return;
        }
        m2.s("MicroMsg.RoomInfoUI", "dz[handleSetNoticeFailed:%s]", str);
        tl.a aVarB = tl.a.b(str);
        if (aVarB != null) {
            aVarB.d(this, new b0(this));
        }
        m2.j("MicroMsg.RoomInfoUI", "dz[onSceneEnd : set announcement failed:%d %d %s]", Integer.valueOf(i16), Integer.valueOf(i17), str);
    }

    public final void Q6(String str) {
        O6();
        kp5 kp5Var = new kp5();
        kp5Var.f403328d = this.f70321e;
        kp5Var.f403329e = str;
        kp5Var.f403334m = 1;
        kp5Var.b().j().m(this).s(new a0(this));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cha;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.i5r);
        setNavigationbarColor(getResources().getColor(R.color.aaw));
        getWindow().setBackgroundDrawable(new ColorDrawable(getResources().getColor(R.color.aaw)));
        this.f70336w = new z3(this);
        getWindow().setSoftInputMode(48);
        this.f70336w.f197543b = new c0(this);
        addTextOptionMenu(0, getString(R.string.f46352te), new d0(this), null, xa.BLACK);
        enableOptionMenu(true);
        this.f70334u = (LinearLayout) findViewById(R.id.gyx);
        this.f70335v = (LinearLayout) findViewById(R.id.m76);
        this.f70330q = (MMEditText) findViewById(R.id.kfc);
        this.f70331r = (TextView) findViewById(R.id.kfj);
        this.f70332s = (TextView) findViewById(R.id.kfe);
        this.f70333t = (ImageView) findViewById(R.id.kfd);
        this.f70330q.setText(this.f70326m);
        WindowManager windowManager = (WindowManager) getSystemService("window");
        this.f70330q.setMinHeight(((windowManager.getDefaultDisplay().getHeight() * 2) / 3) - 100);
        j1.i();
        Bundle bundleA = k1.a(true, vt0.d.a(((u1) ((i3) j1.s(i3.class))).fa().n(this.f70321e, true).h1()));
        bundleA.putInt("geta8key_scene", 31);
        ((w90.e) ((x90.x) n0.c(x90.x.class))).ob(this.f70330q, 1, bundleA, null, x90.x.f421566i1);
        ((TextView) findViewById(R.id.i0n)).setText(Integer.toString(q3.b(CdnLogic.kAppTypeNewLife, this.f70326m)));
        this.f70330q.setCursorVisible(false);
        this.f70330q.setFocusable(false);
        if (this.f70324h || this.f70325i) {
            this.f70335v.setVisibility(8);
        } else {
            removeOptionMenu(0);
            this.f70335v.setVisibility(0);
            this.f70330q.setFocusable(false);
            this.f70330q.setCursorVisible(false);
            this.f70330q.setOnLongClickListener(new e0(this));
        }
        if (this.f70328o != 0) {
            this.f70331r.setVisibility(0);
            this.f70331r.setText(m1.d("yyyy-MM-dd HH:mm", this.f70328o));
        } else {
            this.f70331r.setVisibility(8);
        }
        if (x8.K0(this.f70326m)) {
            this.f70330q.setEnabled(true);
            this.f70330q.setFocusableInTouchMode(true);
            this.f70330q.setFocusable(true);
            this.f70334u.setVisibility(8);
            this.f70330q.setMinHeight(((windowManager.getDefaultDisplay().getHeight() * 2) / 3) + 100);
            this.f70330q.requestFocus();
            this.f70330q.setCursorVisible(true);
            updateOptionMenuText(0, getContext().getString(R.string.f46412v5));
            updateOptionMenuStyle(0, xa.GREEN);
            L6();
            this.f70330q.performClick();
            showVKB();
        } else {
            this.f70334u.setVisibility(0);
        }
        p53.u0 u0Var = (p53.u0) n0.c(p53.u0.class);
        String str = this.f70327n;
        ((o53.a) u0Var).getClass();
        String strC = x1.c(str);
        TextView textView = this.f70332s;
        x90.x xVar = (x90.x) n0.c(x90.x.class);
        float textSize = this.f70332s.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, strC, textSize));
        ImageView imageView = this.f70333t;
        String str2 = this.f70327n;
        if (x8.K0(str2)) {
            imageView.setImageResource(R.drawable.bhm);
        } else {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) n0.c(rt.z.class))).aa(imageView, str2);
        }
        this.f70330q.addTextChangedListener(new m0(this, null));
        ((t0) t0.f344539d).a(new g0(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i17 == -1 && i16 == 6) {
            Q6(intent.getStringExtra("KEY_CONTENT_XML"));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        long j16;
        super.onCreate(bundle);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(219L, 0L, 1L, true);
        j1.n().f345592b.a(z1.CTRL_INDEX, this);
        this.f70321e = getIntent().getStringExtra("RoomInfo_Id");
        this.f70326m = getIntent().getStringExtra("room_notice");
        this.f70327n = getIntent().getStringExtra("room_notice_editor");
        this.f70328o = getIntent().getLongExtra("room_notice_publish_time", 0L);
        this.f70322f = getIntent().getStringExtra("room_name");
        this.f70323g = getIntent().getIntExtra("room_member_count", 0);
        getIntent().getStringExtra("room_owner_name");
        this.f70324h = getIntent().getBooleanExtra("Is_RoomOwner", false);
        this.f70325i = getIntent().getBooleanExtra("Is_RoomManager", false);
        initView();
        setBackBtn(new j0(this));
        ViewRoomDescTipsStruct viewRoomDescTipsStruct = new ViewRoomDescTipsStruct();
        viewRoomDescTipsStruct.p(this.f70321e);
        viewRoomDescTipsStruct.f58715f = this.f70323g;
        boolean z16 = this.f70324h;
        if (z16) {
            j16 = 1;
        } else {
            j16 = z16 ? 2 : 0;
        }
        viewRoomDescTipsStruct.f58714e = j16;
        viewRoomDescTipsStruct.q("" + this.f70328o);
        viewRoomDescTipsStruct.f58716g = 1L;
        viewRoomDescTipsStruct.k();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        j1.n().f345592b.s(z1.CTRL_INDEX, this);
        r3 r3Var = this.f70329p;
        if (r3Var == null || !r3Var.isShowing()) {
            return;
        }
        this.f70329p.dismiss();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        super.onKeyDown(i16, keyEvent);
        if (keyEvent.getKeyCode() != 4) {
            return false;
        }
        N6();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f70336w.d();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f70336w.e();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var.getType() == 993) {
            P6(i16, i17, str);
        } else {
            m2.s("MicroMsg.RoomInfoUI", "error cgi type callback:[%d]", Integer.valueOf(n1Var.getType()));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        if (z16) {
            this.f70336w.e();
        }
    }
}
