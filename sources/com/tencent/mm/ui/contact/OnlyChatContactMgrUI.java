package com.tencent.mm.ui.contact;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GetSnsTagListEvent;
import com.tencent.mm.autogen.mmdata.rpt.BatchSocialBlackLogStruct;
import com.tencent.mm.chatroom.ui.SelectMemberScrollBar;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class OnlyChatContactMgrUI extends MMActivity implements k4, ht4.x0, com.tencent.mm.modelbase.u0 {

    /* renamed from: v */
    public static final /* synthetic */ int f193576v = 0;

    /* renamed from: e */
    public ListView f193577e;

    /* renamed from: f */
    public i7 f193578f;

    /* renamed from: g */
    public TextView f193579g;

    /* renamed from: h */
    public ContactCountView f193580h;

    /* renamed from: i */
    public EditText f193581i;

    /* renamed from: m */
    public Button f193582m;

    /* renamed from: n */
    public Button f193583n;

    /* renamed from: o */
    public Button f193584o;

    /* renamed from: p */
    public com.tencent.mm.ui.widget.dialog.r3 f193585p;

    /* renamed from: q */
    public final int f193586q = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("MMBatchModContactTypeMaxNumForServer", 30);

    /* renamed from: r */
    public final int f193587r = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("MMBatchModContactTypeMaxNumForClient", 30);

    /* renamed from: s */
    public int f193588s;

    /* renamed from: t */
    public int f193589t;

    /* renamed from: u */
    public BatchSocialBlackLogStruct f193590u;

    @Override // com.tencent.mm.ui.contact.k4
    public ListView M3() {
        return this.f193577e;
    }

    @Override // com.tencent.mm.ui.contact.k4
    public String P5(com.tencent.mm.ui.contact.item.d dVar) {
        return null;
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        this.f193578f.s();
        int iT = this.f193578f.t();
        this.f193580h.setFixedContactCount(iT);
        this.f193579g.setVisibility(iT == 0 ? 0 : 8);
        this.f193583n.setEnabled(iT > 0);
    }

    @Override // com.tencent.mm.ui.contact.k4
    public Activity getActivity() {
        return this;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c8j;
    }

    @Override // com.tencent.mm.ui.contact.k4
    public boolean m5(com.tencent.mm.ui.contact.item.d dVar) {
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws ClassNotFoundException {
        ArrayList arrayListP1;
        super.onActivityResult(i16, i17, intent);
        if (i17 != -1 || intent == null) {
            return;
        }
        if (i16 != 3) {
            if (i16 == 2) {
                ArrayList arrayListP12 = com.tencent.mm.sdk.platformtools.x8.P1(intent.getStringExtra("Select_Contact").split(","));
                if (arrayListP12 == null || arrayListP12.isEmpty()) {
                    return;
                }
                tw4.e1.A(this, getString(R.string.eb), "", getString(R.string.ec), getString(R.string.sg), new s6(this, arrayListP12), null, R.color.ch);
                return;
            }
            if (i16 != 1 || (arrayListP1 = com.tencent.mm.sdk.platformtools.x8.P1(intent.getStringExtra("Select_Contact").split(","))) == null || arrayListP1.isEmpty()) {
                return;
            }
            dv0.j0 j0Var = new dv0.j0(arrayListP1, 8388608, 1, this.f193586q);
            rg0.j1.n().f345592b.g(j0Var);
            this.f193590u.f52678e = arrayListP1.size();
            this.f193590u.f52681h = this.f193578f.t();
            this.f193590u.f52686m = System.currentTimeMillis() - this.f193590u.f52686m;
            this.f193585p = tw4.e1.P(getContext(), getString(R.string.yv), getString(R.string.e_), true, true, new t6(this, j0Var));
            return;
        }
        int intExtra = intent.getIntExtra("label_id", 0);
        ArrayList arrayListO2 = kz2.r.aa().o2(intExtra + "");
        Intent intent2 = new Intent(this, (Class<?>) SelectContactsFromRangeUI.class);
        intent2.putExtra("list_type", 1);
        intent2.putExtra("filter_type", "@all.contact.android");
        String[] strArr = new String[0];
        if (arrayListO2 != null) {
            strArr = (String[]) arrayListO2.toArray(strArr);
        }
        intent2.putExtra("already_select_contact", strArr);
        intent2.putExtra("max_limit_num", this.f193587r);
        startActivityForResult(intent2, 1);
        BatchSocialBlackLogStruct batchSocialBlackLogStruct = this.f193590u;
        batchSocialBlackLogStruct.f52685l = batchSocialBlackLogStruct.b("selecttagid", intExtra + "", true);
        BatchSocialBlackLogStruct batchSocialBlackLogStruct2 = this.f193590u;
        batchSocialBlackLogStruct2.f52684k = batchSocialBlackLogStruct2.b("selecttagname", kz2.r.aa().X1(intExtra + ""), true);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.e5);
        this.f193577e = (ListView) findViewById(R.id.jf5);
        setToTop(new w6(this));
        this.f193579g = (TextView) findViewById(R.id.dfx);
        this.f193578f = new i7(this, this);
        boolean booleanExtra = getIntent().getBooleanExtra("intent_status_mgr", false);
        if (booleanExtra) {
            this.f193578f.f194114f = true;
        }
        this.f193577e.setOnItemClickListener(new x6(this));
        this.f193577e.setOnItemLongClickListener(new a7(this));
        this.f193577e.setOnTouchListener(new b7(this));
        this.f193577e.setAdapter((ListAdapter) this.f193578f);
        ListView listView = this.f193577e;
        ContactCountView contactCountView = new ContactCountView(this);
        this.f193580h = contactCountView;
        listView.addFooterView(contactCountView, null, false);
        this.f193580h.setFixedContactCount(this.f193578f.t());
        this.f193579g.setVisibility(this.f193578f.t() == 0 ? 0 : 8);
        ((SelectMemberScrollBar) findViewById(R.id.jft)).setOnScrollBarTouchListener(new c7(this));
        MMEditText mMEditText = (MMEditText) findViewById(R.id.mjh);
        this.f193581i = mMEditText;
        mMEditText.addTextChangedListener(new e7(this));
        this.f193582m = (Button) findViewById(R.id.lf);
        this.f193583n = (Button) findViewById(R.id.hq1);
        Button button = (Button) findViewById(R.id.crz);
        this.f193584o = button;
        button.setEnabled(false);
        this.f193582m.setVisibility(booleanExtra ? 8 : 0);
        this.f193583n.setVisibility(booleanExtra ? 8 : 0);
        this.f193584o.setVisibility(booleanExtra ? 0 : 8);
        this.f193583n.setEnabled(this.f193578f.t() > 0);
        this.f193582m.setOnClickListener(new f7(this));
        this.f193583n.setOnClickListener(new g7(this));
        setBackBtn(new h7(this));
        rg0.j1.i();
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().a(this);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(3990, this);
        if (((ArrayList) com.tencent.mm.plugin.sns.model.l4.Mc().G0()).size() == 0) {
            GetSnsTagListEvent getSnsTagListEvent = new GetSnsTagListEvent();
            getSnsTagListEvent.f51760g.f213834a = 1;
            getSnsTagListEvent.e();
        }
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.OnlyChatContactMgrUI)).sd(this, qq1.a.ContactSocialBlackList);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        rg0.j1.i();
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().e(this);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(3990, this);
        this.f193578f.k();
        super.onDestroy();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        String errMsg;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnlyChatContactMgrUI", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str + " " + n1Var.getType(), null);
        if (n1Var instanceof dv0.j0) {
            com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f193585p;
            if (r3Var != null) {
                r3Var.dismiss();
                this.f193585p = null;
            }
            dv0.j0 j0Var = (dv0.j0) n1Var;
            int i18 = j0Var.f216348g;
            List list = j0Var.f216346e;
            if (i16 == 0 && i17 == 0) {
                Toast.makeText(this, getString(i18 == 1 ? R.string.ej : R.string.em), 0).show();
                BatchSocialBlackLogStruct batchSocialBlackLogStruct = this.f193590u;
                batchSocialBlackLogStruct.f52679f = batchSocialBlackLogStruct.f52678e;
                batchSocialBlackLogStruct.f52680g = batchSocialBlackLogStruct.b("modifiedsucfriendlist", com.tencent.mm.sdk.platformtools.x8.c1(list, "#"), true);
                if (j0Var.f216348g == 1) {
                    BatchSocialBlackLogStruct batchSocialBlackLogStruct2 = this.f193590u;
                    batchSocialBlackLogStruct2.f52682i = batchSocialBlackLogStruct2.f52681h + ((LinkedList) list).size();
                } else {
                    BatchSocialBlackLogStruct batchSocialBlackLogStruct3 = this.f193590u;
                    batchSocialBlackLogStruct3.f52682i = batchSocialBlackLogStruct3.f52681h - ((LinkedList) list).size();
                }
                BatchSocialBlackLogStruct batchSocialBlackLogStruct4 = this.f193590u;
                batchSocialBlackLogStruct4.f52683j = 1L;
                batchSocialBlackLogStruct4.f52687n = batchSocialBlackLogStruct4.b("sessionid", hashCode() + "", true);
                this.f193590u.k();
                return;
            }
            int i19 = R.string.eh;
            if (i17 == -3503) {
                com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(this);
                String errMsg2 = n1Var.getReqResp().getRespObj().getErrMsg();
                String string = getString(R.string.eh);
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                if (errMsg2 == null) {
                    errMsg2 = string;
                }
                r1Var.g(errMsg2);
                r1Var.a(true);
                r1Var.j(getString(R.string.hmr));
                r1Var.m(R.string.hms);
                r1Var.b(new u6(this));
                r1Var.o();
                return;
            }
            com.tencent.mm.ui.widget.dialog.r1 r1Var2 = new com.tencent.mm.ui.widget.dialog.r1(this);
            if (i17 == -3500) {
                errMsg = getString(i18 == 1 ? R.string.ei : R.string.el, Integer.valueOf(j0Var.f216352n - ((LinkedList) list).size()));
            } else {
                errMsg = n1Var.getReqResp().getRespObj().getErrMsg();
                if (com.tencent.mm.sdk.platformtools.x8.K0(errMsg)) {
                    if (i18 != 1) {
                        i19 = R.string.ek;
                    }
                    errMsg = getString(i19);
                }
            }
            r1Var2.g(errMsg);
            r1Var2.m(R.string.x1);
            r1Var2.l(new v6(this));
            r1Var2.o();
        }
    }

    @Override // com.tencent.mm.ui.contact.k4
    public boolean t4(com.tencent.mm.ui.contact.item.d dVar) {
        if (!(dVar instanceof com.tencent.mm.ui.contact.item.u)) {
            return false;
        }
        return ((LinkedList) this.f193578f.f193886r).contains(((com.tencent.mm.ui.contact.item.u) dVar).f193896y);
    }
}
