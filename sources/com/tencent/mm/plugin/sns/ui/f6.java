package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.i24;
import wq4.ly5;

/* loaded from: classes4.dex */
public class f6 extends n1 {

    /* renamed from: g, reason: collision with root package name */
    public WXMediaMessage f158509g;

    /* renamed from: h, reason: collision with root package name */
    public View f158510h;

    /* renamed from: i, reason: collision with root package name */
    public CdnImageView f158511i;

    /* renamed from: j, reason: collision with root package name */
    public TextView f158512j;

    /* renamed from: k, reason: collision with root package name */
    public TextView f158513k;

    /* renamed from: l, reason: collision with root package name */
    public ImageView f158514l;

    /* renamed from: m, reason: collision with root package name */
    public String f158515m;

    /* renamed from: n, reason: collision with root package name */
    public String f158516n;

    /* renamed from: o, reason: collision with root package name */
    public String f158517o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f158518p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f158519q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f158520r;

    /* renamed from: s, reason: collision with root package name */
    public tv0.w f158521s;

    /* renamed from: t, reason: collision with root package name */
    public int f158522t;

    /* renamed from: u, reason: collision with root package name */
    public int f158523u;

    /* renamed from: v, reason: collision with root package name */
    public String f158524v;

    /* renamed from: w, reason: collision with root package name */
    public final IListener f158525w;

    /* renamed from: x, reason: collision with root package name */
    public Bitmap f158526x;

    public f6(MMActivity mMActivity) {
        super(mMActivity);
        this.f158509g = null;
        this.f158511i = null;
        this.f158512j = null;
        this.f158513k = null;
        this.f158516n = "";
        this.f158517o = "";
        this.f158518p = false;
        this.f158519q = false;
        this.f158520r = false;
        this.f158521s = null;
        this.f158523u = 1;
        this.f158524v = "";
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        IListener<MusicPlayerEvent> iListener = new IListener<MusicPlayerEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.MusicWidget$1
            {
                this.__eventId = -1155728636;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.MusicWidget$1");
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.MusicWidget$1");
                int i16 = ((MusicPlayerEvent) iEvent).f51857g.f213155a;
                f6 f6Var = this.f156650d;
                if (i16 == 0 || i16 == 1) {
                    SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.MusicWidget");
                    ImageView imageView = f6Var.f158514l;
                    SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.MusicWidget");
                    imageView.setImageResource(R.drawable.as6);
                } else if (i16 == 2 || i16 == 3 || i16 == 4 || i16 == 7) {
                    SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.MusicWidget");
                    ImageView imageView2 = f6Var.f158514l;
                    SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.MusicWidget");
                    imageView2.setImageResource(R.drawable.as8);
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.MusicWidget$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.MusicWidget$1");
                return false;
            }
        };
        this.f158525w = iListener;
        iListener.alive();
    }

    public static /* synthetic */ WXMediaMessage o(f6 f6Var) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.MusicWidget");
        WXMediaMessage wXMediaMessage = f6Var.f158509g;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.MusicWidget");
        return wXMediaMessage;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public View b() {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.MusicWidget");
        MMActivity mMActivity = this.f159994d;
        View viewInflate = com.tencent.mm.ui.ad.b(mMActivity).inflate(R.layout.d2x, (ViewGroup) null);
        this.f158510h = viewInflate;
        this.f158511i = (CdnImageView) viewInflate.findViewById(R.id.h9t);
        this.f158512j = (TextView) this.f158510h.findViewById(R.id.odj);
        this.f158513k = (TextView) this.f158510h.findViewById(R.id.m4o);
        View viewFindViewById = this.f158510h.findViewById(R.id.nh7);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/MusicWidget", "initView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/sns/ui/MusicWidget", "initView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f158512j.setText(this.f158509g.title);
        byte[] bArr = this.f158509g.thumbData;
        if (bArr != null) {
            this.f158526x = com.tencent.mm.sdk.platformtools.x.C(bArr);
        }
        this.f158511i.setImageBitmap(this.f158526x);
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f158509g.description)) {
            this.f158513k.setVisibility(8);
        } else {
            this.f158513k.setText(this.f158509g.description);
            this.f158513k.setVisibility(0);
        }
        ImageView imageView = (ImageView) this.f158510h.findViewById(R.id.nh7);
        this.f158514l = imageView;
        imageView.setVisibility(0);
        if (q() && this.f158520r) {
            this.f158514l.setImageResource(R.drawable.as6);
        } else {
            this.f158514l.setImageResource(R.drawable.as8);
        }
        this.f158514l.setOnClickListener(new e6(this));
        pw3.x0.A0(this.f158511i, mMActivity);
        View view = this.f158510h;
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.MusicWidget");
        return view;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean c(int i16, int i17, nn5.i iVar, String str, List list, i24 i24Var, LinkedList linkedList, int i18, boolean z16, List list2, PInt pInt, String str2, int i19, int i26) {
        WXMediaMessage wXMediaMessage;
        SnsMethodCalculate.markStartTimeMs("commit", "com.tencent.mm.plugin.sns.ui.MusicWidget");
        com.tencent.mm.plugin.sns.model.h8 h8VarS = com.tencent.mm.plugin.sns.model.l4.Vc().s(this.f158509g, str, this.f158516n, this.f158517o);
        if (h8VarS == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MusicWidget", "packHelper == null, %s, %s", this.f158516n, this.f158517o);
            SnsMethodCalculate.markEndTimeMs("commit", "com.tencent.mm.plugin.sns.ui.MusicWidget");
            return false;
        }
        pInt.value = h8VarS.k();
        if (i18 > dw3.a.f216871a) {
            h8VarS.t(1, 4);
        }
        h8VarS.N(this.f158522t);
        if (this.f158518p) {
            h8VarS.N(5);
        }
        h8VarS.w(linkedList);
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
        h8VarS.X(linkedList2);
        if (iVar != null) {
            h8VarS.U(iVar.f312929d, iVar.f312930e);
        }
        h8VarS.A(i24Var);
        if (z16) {
            h8VarS.y(1);
        } else {
            h8VarS.y(0);
        }
        h8VarS.x(list2);
        h8VarS.G(i16);
        h8VarS.O(null, null, null, i19, i26);
        h8VarS.E(this.f158523u, this.f158524v);
        if (this.f158519q && (wXMediaMessage = this.f158509g) != null) {
            h8VarS.R(wXMediaMessage.mediaTagName);
            String str4 = this.f158516n;
            WXMediaMessage wXMediaMessage2 = this.f158509g;
            h8VarS.T(str4, wXMediaMessage2.messageExt, wXMediaMessage2.messageAction);
        }
        m(h8VarS);
        int i27 = h8VarS.i();
        tv0.w wVar = this.f158521s;
        if (wVar != null) {
            wVar.a(i27);
            com.tencent.mm.plugin.sns.statistics.q0.f155239b.c(this.f158521s);
        }
        com.tencent.mm.plugin.sns.model.l4.Vc().d();
        this.f159994d.finish();
        SnsMethodCalculate.markEndTimeMs("commit", "com.tencent.mm.plugin.sns.ui.MusicWidget");
        return false;
    }

    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public boolean e() {
        SnsMethodCalculate.markStartTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.MusicWidget");
        super.e();
        Bitmap bitmap = this.f158526x;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f158526x.recycle();
        }
        this.f158525w.dead();
        if (q() && this.f158520r) {
            p();
        }
        boolean zQ = q();
        SnsMethodCalculate.markEndTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.MusicWidget");
        return zQ;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean f() {
        SnsMethodCalculate.markStartTimeMs("enableNext", "com.tencent.mm.plugin.sns.ui.MusicWidget");
        SnsMethodCalculate.markEndTimeMs("enableNext", "com.tencent.mm.plugin.sns.ui.MusicWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public void g(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.MusicWidget");
        SnsMethodCalculate.markEndTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.MusicWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean h() {
        SnsMethodCalculate.markStartTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.MusicWidget");
        SnsMethodCalculate.markEndTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.MusicWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public void i(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.MusicWidget");
        super.i(bundle);
        MMActivity mMActivity = this.f159994d;
        this.f158509g = new SendMessageToWX.Req(mMActivity.getIntent().getBundleExtra("Ksnsupload_timeline")).message;
        this.f158515m = mMActivity.getIntent().getStringExtra("Ksnsupload_musicid");
        this.f158521s = tv0.w.f(mMActivity.getIntent());
        String stringExtra = mMActivity.getIntent().getStringExtra("Ksnsupload_appid");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f158516n = stringExtra;
        String stringExtra2 = mMActivity.getIntent().getStringExtra("Ksnsupload_appname");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f158517o = stringExtra2;
        this.f158518p = mMActivity.getIntent().getBooleanExtra("KThrid_app", false);
        this.f158519q = mMActivity.getIntent().getBooleanExtra("KSnsAction", false);
        this.f158522t = mMActivity.getIntent().getIntExtra("Ksnsupload_source", 0);
        if (mMActivity.getIntent().getBooleanExtra("SendAppMessageWrapper_TokenValid", true)) {
            this.f158523u = 1;
        } else {
            this.f158523u = 0;
        }
        String stringExtra3 = mMActivity.getIntent().getStringExtra("SendAppMessageWrapper_PkgName");
        this.f158524v = stringExtra3 != null ? stringExtra3 : "";
        SnsMethodCalculate.markEndTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.MusicWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean j() {
        SnsMethodCalculate.markStartTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.MusicWidget");
        SnsMethodCalculate.markEndTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.MusicWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.MusicWidget");
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.MusicWidget");
        return false;
    }

    public final void p() {
        SnsMethodCalculate.markStartTimeMs("doStopPlayMusic", "com.tencent.mm.plugin.sns.ui.MusicWidget");
        new com.tencent.mm.sdk.platformtools.q3(this.f159994d.getMainLooper()).post(new c6(this));
        SnsMethodCalculate.markEndTimeMs("doStopPlayMusic", "com.tencent.mm.plugin.sns.ui.MusicWidget");
    }

    public boolean q() {
        SnsMethodCalculate.markStartTimeMs("isPlay", "com.tencent.mm.plugin.sns.ui.MusicWidget");
        boolean zC = iv0.m.c();
        SnsMethodCalculate.markEndTimeMs("isPlay", "com.tencent.mm.plugin.sns.ui.MusicWidget");
        return zC;
    }
}
