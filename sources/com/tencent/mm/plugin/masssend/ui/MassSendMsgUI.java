package com.tencent.mm.plugin.masssend.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import c90.v0;
import com.google.android.gms.gcm.Task;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v2;
import com.tencent.mm.pluginsdk.ui.chat.AppPanel;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import com.tencent.mm.pluginsdk.ui.chat.q4;
import com.tencent.mm.pluginsdk.ui.chat.r4;
import com.tencent.mm.pluginsdk.ui.tools.g7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.contact.h5;
import com.tencent.mm.ui.ic;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.g0;
import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.vfs.w6;
import d05.j0;
import d35.b;
import d35.l2;
import d35.o0;
import d35.w2;
import d90.g1;
import h43.d0;
import h43.k0;
import h43.y;
import iw1.c0;
import iw1.e0;
import j15.c;
import j15.d;
import j43.a2;
import j43.b2;
import j43.c2;
import j43.d1;
import j43.d2;
import j43.e2;
import j43.f1;
import j43.f2;
import j43.i1;
import j43.m1;
import j43.n1;
import j43.o1;
import j43.p1;
import j43.q1;
import j43.q2;
import j43.u;
import j43.u1;
import j43.v1;
import j43.y1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import lq1.v;
import nt0.n8;
import nt0.w1;
import nt0.x1;
import ql3.f;
import rd5.t0;
import tw4.a;
import tw4.e1;
import w90.e;
import wq4.a84;
import wq4.ik4;
import x90.x;

@a(3)
/* loaded from: classes7.dex */
public class MassSendMsgUI extends MMActivity implements u0 {

    /* renamed from: w */
    public static final /* synthetic */ int f139763w = 0;

    /* renamed from: e */
    public List f139764e;

    /* renamed from: f */
    public String f139765f;

    /* renamed from: g */
    public int f139766g;

    /* renamed from: h */
    public int f139767h;

    /* renamed from: i */
    public ChatFooter f139768i;

    /* renamed from: m */
    public String f139769m;

    /* renamed from: n */
    public TextView f139770n;

    /* renamed from: o */
    public TextView f139771o;

    /* renamed from: p */
    public View f139772p;

    /* renamed from: t */
    public g0 f139776t;

    /* renamed from: u */
    public u f139777u;

    /* renamed from: q */
    public r3 f139773q = null;

    /* renamed from: r */
    public String f139774r = "";

    /* renamed from: s */
    public boolean f139775s = false;

    /* renamed from: v */
    public final com.tencent.mm.pluginsdk.ui.chat.u f139778v = new b2(this);

    public static void K6(MassSendMsgUI massSendMsgUI) throws Resources.NotFoundException {
        massSendMsgUI.getClass();
        g1 g1Var = (g1) n0.c(g1.class);
        String title = massSendMsgUI.getResources().getString(R.string.m67, Integer.valueOf(((ArrayList) massSendMsgUI.f139764e).size()));
        List memberList = massSendMsgUI.f139764e;
        ((v0) g1Var).getClass();
        o.g(title, "title");
        o.g(memberList, "memberList");
        Intent intent = new Intent();
        intent.putExtra("titile", title);
        intent.putExtra("custom_contact", x8.c1(memberList, ","));
        h5.e();
        intent.putExtra("list_attr", h5.f193825a);
        intent.putExtra("KEY_NEED_SEAR_HEADER", false);
        j0.a(intent, b.class);
        j0.a(intent, o0.class);
        j0.a(intent, w2.class);
        j0.a(intent, l2.class);
        c cVar = new c();
        d dVar = cVar.f276078a;
        dVar.f276079a = massSendMsgUI;
        dVar.f276082d.D(false);
        cVar.d(intent);
        cVar.a("com.tencent.mm.ui.mvvm.MvvmContactListUI");
        cVar.f();
    }

    public static void L6(MassSendMsgUI massSendMsgUI, String str, int i16) {
        massSendMsgUI.getClass();
        y yVar = new y();
        yVar.f259053m = massSendMsgUI.f139765f;
        yVar.f259054n = ((ArrayList) massSendMsgUI.f139764e).size();
        yVar.f259051h = str;
        yVar.f259056p = i16;
        yVar.f259061u = 2;
        yVar.f259055o = 43;
        h43.g0 g0Var = new h43.g0(yVar, massSendMsgUI.f139775s, 0);
        n8.e().g(g0Var);
        r3 r3Var = massSendMsgUI.f139773q;
        if (r3Var == null || !r3Var.isShowing()) {
            return;
        }
        massSendMsgUI.f139773q.setOnCancelListener(new v1(massSendMsgUI, g0Var));
    }

    public final void M6(Intent intent) {
        String stringExtra = intent.getStringExtra("CropImage_OutputPath");
        if (stringExtra == null) {
            return;
        }
        boolean zA = w1.a(stringExtra, null, intent.getBooleanExtra("CropImage_Compress_Img", true));
        y yVarE0 = k0.da().e0(stringExtra, this.f139765f, ((ArrayList) this.f139764e).size(), zA ? 1 : 0);
        if (yVarE0 == null) {
            return;
        }
        h43.g0 g0Var = new h43.g0(yVarE0, this.f139775s, zA ? 1 : 0);
        n8.e().g(g0Var);
        this.f139773q = e1.P(getContext(), getString(R.string.yv), getString(R.string.iin), true, true, new e2(this, g0Var));
    }

    public final void N6(Intent intent) {
        String stringExtra = intent.getStringExtra("VideoRecorder_FileName");
        int intExtra = intent.getIntExtra("VideoRecorder_VideoLength", 0);
        y yVar = new y();
        yVar.f259053m = this.f139765f;
        yVar.f259054n = ((ArrayList) this.f139764e).size();
        yVar.f259051h = stringExtra;
        yVar.f259056p = intExtra;
        yVar.f259055o = 43;
        h43.g0 g0Var = new h43.g0(yVar, this.f139775s, 0);
        n8.e().g(g0Var);
        this.f139773q = e1.P(getContext(), getString(R.string.yv), getString(R.string.iin), true, true, new d2(this, g0Var));
    }

    public final SpannableString O6(int i16) {
        if (this.f139764e == null) {
            return new SpannableString("");
        }
        StringBuilder sb6 = new StringBuilder();
        for (int i17 = 0; i17 < ((ArrayList) this.f139764e).size(); i17++) {
            p53.u0 u0Var = (p53.u0) n0.c(p53.u0.class);
            String str = (String) ((ArrayList) this.f139764e).get(i17);
            ((o53.a) u0Var).getClass();
            String strC = x1.c(str);
            if (i17 == ((ArrayList) this.f139764e).size() - 1) {
                sb6.append(strC);
            } else {
                sb6.append(strC + ",  ");
            }
        }
        return ((e) ((x) n0.c(x.class))).Ia(this, sb6.toString(), i16);
    }

    public final void P6(boolean z16, String str) {
        int i16;
        int i17;
        int i18;
        if (z16) {
            i16 = 246;
            i17 = 247;
            i18 = 255;
        } else {
            i16 = 233;
            i17 = 234;
            i18 = 242;
        }
        int iL = (int) (w6.l(str) / 1024);
        int[] iArr = {512, 1024, 2048, 5120, 8192, Task.EXTRAS_LIMIT_BYTES, 15360, 20480};
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        int iQ1 = x8.q1((Integer) f.u(iL, iArr, i17, i18));
        com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var2.idkeyStat(106L, iQ1, 1L, false);
        g0Var2.idkeyStat(106L, i16, 1L, false);
    }

    public final void Q6(Intent intent) {
        aw0.j0 j0Var = new aw0.j0();
        this.f139773q = e1.P(this, getString(R.string.yv), getString(R.string.zq), true, true, new p1(this, j0Var));
        j0Var.a(this, intent, this.f139765f, false, new u1(this));
    }

    public final void R6(String str, int i16) {
        this.f139773q = e1.P(this, getString(R.string.yv), getString(R.string.zq), true, true, new i1(this, new aw0.j0()));
        ot4.d.b(new m1(this, str, i16), "MassSend_Remux");
    }

    public final void S6(Intent intent) {
        if (v2.a(this)) {
            Q6(intent);
        } else {
            e1.n(this, R.string.k77, R.string.yv, new n1(this, intent), new o1(this));
        }
    }

    public void T6(l3 l3Var) {
        o3 o3Var = new o3(getContext(), 1, 0, false);
        o3Var.m(getResources().getString(R.string.sg), getResources().getString(R.string.ya));
        d1 d1Var = new d1(this, o3Var);
        j43.e1 e1Var = new j43.e1(this, o3Var, l3Var);
        o3Var.D = d1Var;
        o3Var.E = e1Var;
        View viewInflate = ad.b(getContext()).inflate(R.layout.dnc, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.r3y);
        textView.setText(O6((int) textView.getTextSize()));
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.r3x);
        if (((ArrayList) this.f139764e).size() > 1) {
            textView2.setText(getResources().getString(R.string.m65, Integer.valueOf(((ArrayList) this.f139764e).size())));
        } else {
            textView2.setText(getResources().getString(R.string.m66));
        }
        oj.p0(textView2.getPaint());
        viewInflate.findViewById(R.id.r2c).setOnClickListener(new f1(this));
        o3Var.k(viewInflate, 0, 0);
        o3Var.A();
    }

    public final void U6() {
        j70.o oVar = (j70.o) n0.c(j70.o.class);
        String strM = vj0.b.m();
        String str = "microMsg." + System.currentTimeMillis() + ResourcesUtils.JPG;
        ((i70.e) oVar).getClass();
        if (g7.k(this, strM, str, 2)) {
            return;
        }
        co.a.makeText(this, getString(R.string.igw), 1).show();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getCustomBounceId() {
        return R.id.r3z;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bx4;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        setMMTitle(R.string.gtc);
        this.f139770n = (TextView) findViewById(R.id.jcu);
        this.f139771o = (TextView) findViewById(R.id.jct);
        TextView textView = this.f139770n;
        textView.setText(O6((int) textView.getTextSize()));
        this.f139771o.setText(getResources().getQuantityString(R.plurals.u, ((ArrayList) this.f139764e).size(), Integer.valueOf(((ArrayList) this.f139764e).size())));
        ChatFooter chatFooter = (ChatFooter) findViewById(R.id.k52);
        this.f139768i = chatFooter;
        chatFooter.setActivity(this);
        MassSendLayout massSendLayout = (MassSendLayout) findViewById(R.id.jcy);
        massSendLayout.setPanel(this.f139768i.getPanel());
        massSendLayout.setChatFooter(this.f139768i);
        this.f139777u = new u(this, this.f139768i, this.f139765f, this.f139764e, this.f139775s);
        this.f139768i.setSupportPasteImg(false);
        this.f139768i.setFooterEventListener(this.f139777u);
        this.f139768i.setSmileyPanelCallback(new q2(this.f139777u));
        ChatFooter chatFooter2 = this.f139768i;
        int iIntValue = ((Integer) n8.b().q().l(18, -1)).intValue();
        if (iIntValue == -1) {
            iIntValue = 1;
        }
        chatFooter2.setMode(iIntValue);
        this.f139768i.setUserName("masssendapp");
        this.f139768i.f179696h.p();
        AppPanel appPanel = this.f139768i.f179696h;
        appPanel.A.f179855y.f180351a = false;
        appPanel.g();
        AppPanel appPanel2 = this.f139768i.f179696h;
        appPanel2.A.f179856z.f180351a = false;
        appPanel2.g();
        this.f139768i.L();
        this.f139768i.getChatFooterPanel().setShowGame(false);
        if (((Boolean) n8.b().q().l(66832, Boolean.FALSE)).booleanValue()) {
            this.f139768i.Z();
            this.f139768i.a0();
        }
        ChatFooter chatFooter3 = this.f139768i;
        a2 a2Var = new a2(this);
        chatFooter3.getClass();
        r4 r4Var = new r4(chatFooter3, a2Var);
        chatFooter3.f179769u4 = r4Var;
        chatFooter3.f179719m.addTextChangedListener(r4Var);
        this.f139768i.M();
        this.f139768i.N();
        this.f139768i.P();
        this.f139768i.Y(true, true);
        this.f139768i.U(true);
        this.f139768i.J(true);
        this.f139768i.setAppPanelListener(this.f139778v);
        this.f139768i.X(cv0.c.g());
        this.f139768i.G();
        this.f139768i.I();
        this.f139768i.K();
        this.f139768i.H();
        this.f139768i.O();
        if (!((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_mass_send_emoji, false)) {
            this.f139768i.e0();
        }
        boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_mass_send_finder, false);
        AppPanel appPanel3 = this.f139768i.f179696h;
        appPanel3.A.E.f180351a = !(!zNa);
        appPanel3.g();
        boolean z16 = appPanel3.A.E.f180351a;
        setBackBtn(new q1(this));
        ((LinearLayout) findViewById(R.id.jcd)).setOnClickListener(new j43.x1(this));
        View viewFindViewById = findViewById(R.id.r3z);
        this.f139772p = viewFindViewById;
        viewFindViewById.setOnTouchListener(new y1(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        m2.j("MicroMsg.MassSendMsgUI", "onAcvityResult requestCode:" + i16, null);
        if (i17 != -1) {
            return;
        }
        if (i16 > 0 && i16 <= 10) {
            T6(new f2(this, i16, intent));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        String[] strArrSplit;
        super.onCreate(bundle);
        n8.e().a(193, this);
        this.f139775s = getIntent().getBooleanExtra("mass_send_again", false);
        this.f139765f = getIntent().getStringExtra("mass_send_contact_list");
        this.f139766g = getIntent().getIntExtra("mass_send_contact_chatroom", 0);
        this.f139767h = getIntent().getIntExtra("mass_send_contact_label", 0);
        String str = this.f139765f;
        this.f139764e = new ArrayList();
        if (str != null && !str.equals("") && (strArrSplit = str.split(";")) != null && strArrSplit.length > 0) {
            this.f139764e = x8.P1(strArrSplit);
        }
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        n8.e().s(193, this);
        super.onDestroy();
        ChatFooter chatFooter = this.f139768i;
        if (chatFooter != null) {
            chatFooter.D();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) throws Resources.NotFoundException {
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 0 || !this.f139768i.o0()) {
            return super.onKeyDown(i16, keyEvent);
        }
        this.f139768i.setBottomPanelVisibility(8);
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() throws Resources.NotFoundException {
        this.f139768i.E0(q4.Pause);
        this.f139768i.u0();
        super.onPause();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            m2.j("MicroMsg.MassSendMsgUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        m2.j("MicroMsg.MassSendMsgUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 != 16) {
            return;
        }
        if (iArr[0] == 0) {
            U6();
        } else {
            e1.B(this, getString(R.string.hh8), getString(R.string.hht), getString(R.string.g6z), getString(R.string.aq7), false, new c2(this), null);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() throws Resources.NotFoundException {
        super.onResume();
        ChatFooter chatFooter = this.f139768i;
        if (chatFooter != null) {
            chatFooter.setLastText(this.f139774r);
            this.f139768i.v0(getContext(), this);
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        r3 r3Var;
        m2.j("MicroMsg.MassSendMsgUI", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
        r3 r3Var2 = this.f139773q;
        if (r3Var2 != null) {
            r3Var2.dismiss();
            this.f139773q = null;
        }
        u uVar = this.f139777u;
        if (uVar != null && (r3Var = uVar.f276772f) != null) {
            r3Var.dismiss();
            uVar.f276772f = null;
        }
        if (i16 != 0 || i17 != 0) {
            if (i16 == 4 && i17 == -24) {
                m2.e("MicroMsg.MassSendMsgUI", "onSceneEnd, masssend err spam", null);
                co.a.makeText(this, R.string.gt8, 0).show();
                return;
            }
            if (i16 == 2 || i16 == 1 || i16 == 3) {
                this.f139768i.setLastText(this.f139774r);
            }
            qo4.q1 q1VarAa = ((ur.d) ((vr.v1) n0.c(vr.v1.class))).aa();
            AppCompatActivity context = getContext();
            ((f7) q1VarAa).getClass();
            ic.a(context, i16, i17, str, 4);
            if (i17 != -71) {
                if (i17 != -34) {
                    co.a.makeText(this, R.string.iil, 0).show();
                    return;
                } else {
                    co.a.makeText(this, R.string.gt7, 0).show();
                    return;
                }
            }
            int iC = k0.fa().c();
            r1 r1Var = new r1(getContext());
            r1Var.t(getString(R.string.m69, Integer.valueOf(iC)));
            r1Var.n(getString(R.string.vi));
            r1Var.l(new j43.w1(this));
            r1Var.o();
            return;
        }
        a84 a84Var = (a84) ((h43.g0) n1Var).f259007e.f66621b.f66604a;
        LinkedList linkedList = a84Var.f394529i;
        if (linkedList == null) {
            m2.e("MicroMsg.MassSendMsgUI", "[dealInsertTipSysMsg] Fail: resp.NewMsgIdForNewXmlList null", null);
        } else if (linkedList.size() != a84Var.f394528h) {
            m2.e("MicroMsg.MassSendMsgUI", "[dealInsertTipSysMsg] Fail: resp.NewMsgIdForNewXmlList.size()[%s] != resp.NewMsgIdForNewXmlCount[%s]", Integer.valueOf(a84Var.f394529i.size()), Integer.valueOf(a84Var.f394528h));
        } else {
            HashMap map = new HashMap();
            long j16 = a84Var.f394527g;
            Iterator it = a84Var.f394529i.iterator();
            while (it.hasNext()) {
                ik4 ik4Var = (ik4) it.next();
                map.put(ik4Var.f401679d, Long.valueOf(ik4Var.f401680e));
            }
            m2.j("MassSysTipHelper", "insertSysTip talkerMap:" + map + ", masMsgId:" + j16, null);
            ((t0) t0.f344539d).g(new d0(map, j16));
        }
        y yVarS0 = k0.da().s0(Long.toString(a84Var.f394527g));
        int i18 = yVarS0 != null ? yVarS0.f259055o : 0;
        int size = ((ArrayList) this.f139764e).size();
        HashMap map2 = new HashMap();
        map2.put("mass_send_msg_type", Integer.valueOf(i18));
        map2.put("mass_send_users_from_contact", Integer.valueOf((size - this.f139766g) - this.f139767h));
        map2.put("mass_send_users_from_room", Integer.valueOf(this.f139766g));
        map2.put("mass_send_users_from_tags", Integer.valueOf(this.f139767h));
        map2.put("mass_send_to_list_count", Integer.valueOf(size));
        map2.put("mass_send_source", Integer.valueOf(this.f139775s ? 2 : 1));
        ((kq1.a) ((v) n0.c(v.class))).lc("mass_send_success", map2, 31081);
        this.f139774r = "";
        Intent intent = new Intent(this, (Class<?>) MassSendHistoryUI.class);
        intent.addFlags(67108864);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/masssend/ui/MassSendMsgUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/masssend/ui/MassSendMsgUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        finish();
    }
}
