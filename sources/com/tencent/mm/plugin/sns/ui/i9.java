package com.tencent.mm.plugin.sns.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SightSendResultEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.i24;
import wq4.ly5;

/* loaded from: classes4.dex */
public class i9 extends n1 {

    /* renamed from: g */
    public View f158799g;

    /* renamed from: h */
    public com.tencent.mm.plugin.sight.decode.model.a f158800h;

    /* renamed from: i */
    public String f158801i;

    /* renamed from: j */
    public String f158802j;

    /* renamed from: k */
    public ProgressBar f158803k;

    /* renamed from: l */
    public String f158804l;

    /* renamed from: m */
    public boolean f158805m;

    /* renamed from: n */
    public Bitmap f158806n;

    /* renamed from: o */
    public int f158807o;

    /* renamed from: p */
    public oq3.n f158808p;

    /* renamed from: q */
    public tv0.w f158809q;

    /* renamed from: r */
    public int f158810r;

    /* renamed from: s */
    public String f158811s;

    /* renamed from: t */
    public final IListener f158812t;

    /* renamed from: u */
    public com.tencent.mm.plugin.sns.model.h8 f158813u;

    /* renamed from: v */
    public String f158814v;

    /* renamed from: w */
    public ProgressDialog f158815w;

    public i9(MMActivity mMActivity) {
        super(mMActivity);
        this.f158799g = null;
        this.f158801i = "";
        this.f158802j = "";
        this.f158804l = "";
        this.f158805m = false;
        this.f158806n = null;
        this.f158808p = null;
        this.f158809q = null;
        this.f158810r = 1;
        this.f158811s = "";
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f158812t = new IListener<SightSendResultEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.SightWidget$1
            {
                this.__eventId = 2027183784;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SightWidget$1");
                SightSendResultEvent sightSendResultEvent = (SightSendResultEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SightWidget$1");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "on sight send result callback, type %d", Integer.valueOf(sightSendResultEvent.f52125g.f214020a));
                dl.ru ruVar = sightSendResultEvent.f52125g;
                if (ruVar.f214020a == 1) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "come event done", null);
                    SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.SightWidget");
                    i9 i9Var = this.f156933d;
                    i9Var.f158802j = null;
                    SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.SightWidget");
                    SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.SightWidget");
                    i9Var.f158804l = null;
                    SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.SightWidget");
                    SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SightWidget");
                    ProgressDialog progressDialog = i9Var.f158815w;
                    SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SightWidget");
                    if (progressDialog != null) {
                        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SightWidget");
                        ProgressDialog progressDialog2 = i9Var.f158815w;
                        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SightWidget");
                        progressDialog2.dismiss();
                    }
                    SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SightWidget");
                    com.tencent.mm.plugin.sight.decode.model.a aVar = i9Var.f158800h;
                    SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SightWidget");
                    aVar.c(i9.o(i9Var), false, 0);
                    SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SightWidget");
                    ProgressBar progressBar = i9Var.f158803k;
                    SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SightWidget");
                    progressBar.setVisibility(8);
                    if (ruVar.f214021b && i9Var.f158813u != null) {
                        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SightWidget");
                        i9Var.q();
                        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SightWidget");
                    }
                    Boolean boolValueOf = Boolean.valueOf(ruVar.f214021b);
                    Long lValueOf = Long.valueOf(com.tencent.mm.vfs.w6.l(null));
                    SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SightWidget");
                    String str = i9Var.f158804l;
                    SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SightWidget");
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "mux finish %B videoPath %s %d md5 %s", boolValueOf, null, lValueOf, str);
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SightWidget$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SightWidget$1");
                return false;
            }
        };
        this.f158813u = null;
        this.f158814v = "";
        this.f158815w = null;
    }

    public static /* synthetic */ String o(i9 i9Var) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SightWidget");
        String str = i9Var.f158802j;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SightWidget");
        return str;
    }

    public static /* synthetic */ oq3.n p(i9 i9Var) {
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SightWidget");
        oq3.n nVar = i9Var.f158808p;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SightWidget");
        return nVar;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public View b() {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SightWidget");
        MMActivity mMActivity = this.f159994d;
        View viewInflate = View.inflate(mMActivity, R.layout.d32, null);
        this.f158799g = viewInflate;
        com.tencent.mm.plugin.sight.decode.model.a aVar = (com.tencent.mm.plugin.sight.decode.model.a) viewInflate.findViewById(R.id.h88);
        this.f158800h = aVar;
        aVar.setDrawableWidth(is4.a.b(mMActivity, 90));
        this.f158803k = (ProgressBar) this.f158799g.findViewById(R.id.iln);
        mMActivity.getResources().getDisplayMetrics();
        this.f158799g.findViewById(R.id.bkg).setOnClickListener(new g9(this));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "videoPath " + this.f158802j + " thumbPath " + this.f158801i + " " + com.tencent.mm.vfs.w6.l(this.f158802j) + " " + com.tencent.mm.vfs.w6.l(this.f158801i), null);
        if (com.tencent.mm.vfs.w6.k(this.f158802j)) {
            this.f158800h.c(this.f158802j, false, 0);
            this.f158803k.setVisibility(8);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "videopath exist videopath %s md5 %s", this.f158802j, this.f158804l);
        } else {
            com.tencent.mm.memory.r rVarN = pw3.x0.n(this.f158801i);
            if (rVarN != null) {
                rVarN.f64966h = false;
                Bitmap bitmap = rVarN.f64962d;
                this.f158806n = bitmap;
                if (pw3.x0.f(bitmap)) {
                    this.f158800h.setThumbBmp(this.f158806n);
                }
            }
            this.f158803k.setVisibility(0);
        }
        View view = this.f158799g;
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SightWidget");
        return view;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean c(int i16, int i17, nn5.i iVar, String str, List list, i24 i24Var, LinkedList linkedList, int i18, boolean z16, List list2, PInt pInt, String str2, int i19, int i26) {
        SnsMethodCalculate.markStartTimeMs("commit", "com.tencent.mm.plugin.sns.ui.SightWidget");
        if (this.f158813u != null) {
            SnsMethodCalculate.markEndTimeMs("commit", "com.tencent.mm.plugin.sns.ui.SightWidget");
            return false;
        }
        this.f158814v = str;
        LinkedList linkedList2 = new LinkedList();
        if (list != null) {
            new LinkedList();
            ((m70.e) ((n70.z) bv4.n0.c(n70.z.class))).getClass();
            List listB = qp4.c.b();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                if (!((ArrayList) listB).contains(str3)) {
                    ly5 ly5Var = new ly5();
                    ly5Var.f404517d = str3;
                    linkedList2.add(ly5Var);
                }
            }
        }
        MMActivity mMActivity = this.f159994d;
        com.tencent.mm.plugin.sns.model.h8 h8Var = new com.tencent.mm.plugin.sns.model.h8(15, mMActivity);
        this.f158813u = h8Var;
        pInt.value = h8Var.k();
        if (i18 > dw3.a.f216871a) {
            this.f158813u.t(1, 3);
        }
        com.tencent.mm.plugin.sns.model.h8 h8Var2 = this.f158813u;
        h8Var2.s(str);
        h8Var2.w(new LinkedList());
        h8Var2.A(i24Var);
        h8Var2.X(linkedList2);
        h8Var2.G(i16);
        h8Var2.S(i17);
        h8Var2.x(list2);
        if (z16) {
            this.f158813u.y(1);
        } else {
            this.f158813u.y(0);
        }
        com.tencent.mm.plugin.sns.model.h8 h8Var3 = this.f158813u;
        h8Var3.x(list2);
        h8Var3.G(i16);
        this.f158813u.N(this.f158807o);
        this.f158813u.E(this.f158810r, this.f158811s);
        this.f158813u.O(null, null, null, i19, i26);
        m(this.f158813u);
        if (com.tencent.mm.vfs.w6.k(this.f158802j)) {
            q();
            SnsMethodCalculate.markEndTimeMs("commit", "com.tencent.mm.plugin.sns.ui.SightWidget");
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "commit file is not exist " + this.f158802j, null);
        MMActivity mMActivity2 = this.f159994d;
        this.f158815w = tw4.e1.P(mMActivity2, mMActivity2.getString(R.string.yv), mMActivity.getString(R.string.jeu), false, true, new h9(this));
        SnsMethodCalculate.markEndTimeMs("commit", "com.tencent.mm.plugin.sns.ui.SightWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public boolean e() {
        SnsMethodCalculate.markStartTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.SightWidget");
        super.e();
        ProgressDialog progressDialog = this.f158815w;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        this.f158812t.dead();
        if (pw3.x0.f(this.f158806n)) {
            this.f158806n.recycle();
        }
        SnsMethodCalculate.markEndTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.SightWidget");
        return false;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean f() {
        SnsMethodCalculate.markStartTimeMs("enableNext", "com.tencent.mm.plugin.sns.ui.SightWidget");
        SnsMethodCalculate.markEndTimeMs("enableNext", "com.tencent.mm.plugin.sns.ui.SightWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public void g(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.SightWidget");
        SnsMethodCalculate.markEndTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.SightWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean h() {
        SnsMethodCalculate.markStartTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.SightWidget");
        SnsMethodCalculate.markEndTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.SightWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public void i(Bundle bundle) {
        String str;
        SnsMethodCalculate.markStartTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.SightWidget");
        super.i(bundle);
        MMActivity mMActivity = this.f159994d;
        this.f158809q = tv0.w.f(mMActivity.getIntent());
        this.f158801i = mMActivity.getIntent().getStringExtra("KSightThumbPath");
        this.f158802j = mMActivity.getIntent().getStringExtra("KSightPath");
        this.f158804l = mMActivity.getIntent().getStringExtra("sight_md5");
        this.f158807o = mMActivity.getIntent().getIntExtra("Ksnsupload_source", 0);
        SightSendResultEvent sightSendResultEvent = new SightSendResultEvent();
        sightSendResultEvent.f52125g.f214020a = 2;
        sightSendResultEvent.e();
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(this.f158802j);
        dl.su suVar = sightSendResultEvent.f52126h;
        if (zK0) {
            suVar.getClass();
            this.f158802j = "";
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SightWidget", "videoPath is null %s", "");
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f158804l)) {
            suVar.getClass();
            str = "";
        } else {
            str = this.f158804l;
        }
        this.f158804l = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "oncreate thumb path %s videopath %s md5 %s", this.f158801i, this.f158802j, str);
        this.f158812t.alive();
        if (mMActivity.getIntent().getBooleanExtra("SendAppMessageWrapper_TokenValid", true)) {
            this.f158810r = 1;
        } else {
            this.f158810r = 0;
        }
        String stringExtra = mMActivity.getIntent().getStringExtra("SendAppMessageWrapper_PkgName");
        this.f158811s = stringExtra != null ? stringExtra : "";
        SnsMethodCalculate.markEndTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.SightWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean j() {
        SnsMethodCalculate.markStartTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.SightWidget");
        SnsMethodCalculate.markEndTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.SightWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SightWidget");
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SightWidget");
        return false;
    }

    public final void q() {
        SnsMethodCalculate.markStartTimeMs("commitDone", "com.tencent.mm.plugin.sns.ui.SightWidget");
        if (this.f158805m) {
            SnsMethodCalculate.markEndTimeMs("commitDone", "com.tencent.mm.plugin.sns.ui.SightWidget");
            return;
        }
        boolean zF = this.f158813u.f(this.f158802j, this.f158801i, this.f158814v, this.f158804l);
        MMActivity mMActivity = this.f159994d;
        if (!zF) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "videopath " + com.tencent.mm.vfs.w6.l(this.f158802j) + " thumb: " + com.tencent.mm.vfs.w6.l(this.f158801i), null);
            tw4.u7.makeText(mMActivity, R.string.iil, 0).show();
            SnsMethodCalculate.markEndTimeMs("commitDone", "com.tencent.mm.plugin.sns.ui.SightWidget");
            return;
        }
        SightSendResultEvent sightSendResultEvent = new SightSendResultEvent();
        dl.ru ruVar = sightSendResultEvent.f52125g;
        ruVar.f214020a = 0;
        ruVar.f214021b = true;
        sightSendResultEvent.e();
        this.f158805m = true;
        int i16 = this.f158813u.i();
        tv0.w wVar = this.f158809q;
        if (wVar != null) {
            wVar.a(i16);
            com.tencent.mm.plugin.sns.statistics.q0.f155239b.c(this.f158809q);
        }
        com.tencent.mm.plugin.sns.model.l4.cb().a();
        r90.o4 o4Var = new r90.o4();
        o4Var.f343512g = false;
        o4Var.f343506a = true;
        ((q90.t4) ((r90.p4) bv4.n0.c(r90.p4.class))).ya(mMActivity, null, 4, o4Var);
        mMActivity.setResult(-1);
        mMActivity.finish();
        SnsMethodCalculate.markEndTimeMs("commitDone", "com.tencent.mm.plugin.sns.ui.SightWidget");
    }
}
