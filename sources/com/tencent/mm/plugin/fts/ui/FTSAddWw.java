package com.tencent.mm.plugin.fts.ui;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.transition.Transition;
import android.transition.TransitionInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.OpenIMSearchFriendtLogStruct;
import com.tencent.mm.plugin.fts.ui.widget.FTSLocalPageRelevantView;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wq4.ok5;

@tw4.a(3)
/* loaded from: classes9.dex */
public class FTSAddWw extends FTSBaseUI {
    public static final /* synthetic */ int P = 0;
    public TextView A;
    public TextView B;
    public boolean C;
    public boolean D;
    public FTSLocalPageRelevantView F;
    public j H;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public ok5 f129569J;
    public int K;
    public Dialog L;

    /* renamed from: q, reason: collision with root package name */
    public View f129571q;

    /* renamed from: r, reason: collision with root package name */
    public View f129572r;

    /* renamed from: s, reason: collision with root package name */
    public View f129573s;

    /* renamed from: t, reason: collision with root package name */
    public View f129574t;

    /* renamed from: u, reason: collision with root package name */
    public View f129575u;

    /* renamed from: v, reason: collision with root package name */
    public View f129576v;

    /* renamed from: w, reason: collision with root package name */
    public View f129577w;

    /* renamed from: x, reason: collision with root package name */
    public ImageView f129578x;

    /* renamed from: y, reason: collision with root package name */
    public TextView f129579y;

    /* renamed from: z, reason: collision with root package name */
    public TextView f129580z;

    /* renamed from: p, reason: collision with root package name */
    public String f129570p = "";
    public int E = 1;
    public String G = "";
    public int M = -1;
    public final au0.e N = new x(this);

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, q35.m
    public boolean G0() {
        W6(this.f129597n);
        hideVKB();
        return true;
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public c0 L6(t0 t0Var) {
        if (this.H == null) {
            this.H = new j(t0Var);
        }
        return this.H;
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, com.tencent.mm.plugin.fts.ui.t0
    public void O4(View view, js2.g gVar, boolean z16) {
        if (!(gVar instanceof rs2.c) || System.currentTimeMillis() - this.I <= 1000) {
            return;
        }
        this.I = System.currentTimeMillis();
        this.f129570p = gVar.g();
        W6(gVar.g());
        OpenIMSearchFriendtLogStruct openIMSearchFriendtLogStruct = new OpenIMSearchFriendtLogStruct();
        openIMSearchFriendtLogStruct.p(this.G);
        openIMSearchFriendtLogStruct.f56873e = 1L;
        openIMSearchFriendtLogStruct.k();
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public void P6() {
        super.P6();
        setBackBtn(new v(this));
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public void U6() {
        super.U6();
        View view = this.f129572r;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSAddWw", "startSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSAddWw", "startSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public void V6() {
        super.V6();
        OpenIMSearchFriendtLogStruct openIMSearchFriendtLogStruct = new OpenIMSearchFriendtLogStruct();
        openIMSearchFriendtLogStruct.p(this.G);
        openIMSearchFriendtLogStruct.f56873e = 3L;
        openIMSearchFriendtLogStruct.k();
        View view = this.f129572r;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSAddWw", "stopSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSAddWw", "stopSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void W6(String str) {
        this.C = true;
        this.D = false;
        this.E = 1;
        if (str == null || str.length() == 0 || str.trim().length() == 0) {
            return;
        }
        this.M = Character.isDigit(str.charAt(0)) ? 15 : 3;
        this.K = 0;
        ((n60.k) ((o60.b0) bv4.n0.c(o60.b0.class))).getClass();
        ox0.e0 e0Var = new ox0.e0(str, 1);
        rg0.j1.d().g(e0Var);
        this.L = tw4.e1.P(this, getString(R.string.f46545yv), getString(R.string.icm), true, true, new y(this, e0Var));
    }

    public final void X6() {
        String str = this.f129569J.f406625d;
        boolean z16 = x8.f182599a;
        if ((str == null ? "" : str).length() > 0) {
            int i16 = this.f129569J.f406633o;
            if (2 == i16) {
                this.M = 15;
            } else if (1 == i16) {
                this.M = 1;
            }
            Intent intent = new Intent();
            intent.putExtra("Contact_User", str);
            intent.putExtra("AntispamTicket", this.f129569J.f406635q);
            if (this.M == 15 && 2 == this.f129569J.f406633o) {
                intent.putExtra("Contact_Search_Mobile", this.f129570p.trim());
            }
            if (x8.K0(this.f129569J.f406636r)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSAddFriendUI", "FinderUsername is empty", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSAddFriendUI", "FinderUsername is " + this.f129569J.f406636r, null);
            }
            intent.putExtra("key_add_contact_openim_appid", this.f129569J.f406632n);
            intent.putExtra("key_add_contact_openim_finder_username", this.f129569J.f406636r);
            intent.putExtra("Contact_Nick", this.f129569J.f406626e);
            intent.putExtra("Contact_PyInitial", this.f129569J.f406627f);
            intent.putExtra("Contact_QuanPin", this.f129569J.f406628g);
            intent.putExtra("Contact_Sex", this.f129569J.f406629h);
            intent.putExtra("key_add_contact_custom_detail_visible", this.f129569J.f406634p.f400930d);
            intent.putExtra("key_add_contact_custom_detail", this.f129569J.f406634p.f400931e);
            intent.putExtra("Contact_Scene", this.M);
            intent.putExtra("key_ww_add_session_id", this.G);
            intent.putExtra("add_more_friend_search_scene", 2);
            oq4.l.j(this, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bbs;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        OpenIMSearchFriendtLogStruct openIMSearchFriendtLogStruct = new OpenIMSearchFriendtLogStruct();
        openIMSearchFriendtLogStruct.p(this.G);
        openIMSearchFriendtLogStruct.f56873e = 2L;
        openIMSearchFriendtLogStruct.k();
        finish();
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, q35.v
    public void onClickBackBtn(View view) {
        super.onClickBackBtn(view);
        OpenIMSearchFriendtLogStruct openIMSearchFriendtLogStruct = new OpenIMSearchFriendtLogStruct();
        openIMSearchFriendtLogStruct.p(this.G);
        openIMSearchFriendtLogStruct.f56873e = 2L;
        openIMSearchFriendtLogStruct.k();
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, q35.m
    public void onClickClearTextBtn(View view) {
        super.onClickClearTextBtn(view);
        if (this.f129595i.getFtsEditText().k()) {
            return;
        }
        this.f129595i.getFtsEditText().m();
        showVKB();
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.G = rj.k.g((System.currentTimeMillis() + "").getBytes());
        es2.p.f223687c = es2.n.g(16);
        Transition transitionInflateTransition = TransitionInflater.from(this).inflateTransition(android.R.transition.fade);
        transitionInflateTransition.excludeTarget(getWindow().getDecorView().findViewById(R.id.f39176ei), true);
        transitionInflateTransition.excludeTarget(android.R.id.statusBarBackground, true);
        getWindow().setEnterTransition(transitionInflateTransition);
        setActionbarColor(getContext().getResources().getColor(R.color.a07));
        hideActionbarLine();
        this.f129596m = getContext().getResources().getString(R.string.bkh);
        this.f129595i.getFtsEditText().setHint(N6());
        this.f129571q = findViewById(R.id.ago);
        this.f129572r = findViewById(R.id.cag);
        this.f129573s = findViewById(R.id.f41686gx3);
        this.f129577w = findViewById(R.id.cah);
        this.f129574t = findViewById(R.id.f42492kc2);
        this.f129575u = findViewById(R.id.ji8);
        this.f129576v = findViewById(R.id.mdu);
        this.F = (FTSLocalPageRelevantView) findViewById(R.id.lts);
        this.f129578x = (ImageView) findViewById(R.id.ca7);
        this.f129579y = (TextView) findViewById(R.id.cfq);
        this.f129580z = (TextView) findViewById(R.id.cal);
        this.A = (TextView) findViewById(R.id.cam);
        this.B = (TextView) findViewById(R.id.mdw);
        try {
            String strOptString = mh4.i2.d("webSearchBar").optString("wording");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSAddFriendUI", "set searchNetworkTips %s", strOptString);
            this.B.setText(strOptString);
        } catch (Exception unused) {
        }
        getContentView().postDelayed(new t(this), 128L);
        this.f129571q.setOnClickListener(new u(this));
        rg0.j1.d().p(r41.e.CTRL_INDEX, this, this.N);
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (!this.C || this.D) {
            return;
        }
        mh4.e3.c(this.f129597n, this.E, 3, 16);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        mh4.l2.o();
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, q35.l
    public void p2(String str, String str2, List list, q35.n nVar) {
        super.p2(str, str2, list, nVar);
        this.C = false;
    }
}
