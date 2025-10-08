package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes4.dex */
public class SnsStrangerCommentDetailUI extends MMActivity implements com.tencent.mm.plugin.sns.model.h0 {

    /* renamed from: z */
    public static final /* synthetic */ int f157636z = 0;

    /* renamed from: e */
    public ListView f157637e;

    /* renamed from: f */
    public SnsCommentFooter f157638f;

    /* renamed from: g */
    public View f157639g;

    /* renamed from: h */
    public LinearLayout f157640h;

    /* renamed from: i */
    public List f157641i;

    /* renamed from: m */
    public ImageView f157642m;

    /* renamed from: n */
    public TextView f157643n;

    /* renamed from: o */
    public long f157644o;

    /* renamed from: p */
    public SnsInfo f157645p;

    /* renamed from: q */
    public mh f157646q;

    /* renamed from: r */
    public wo f157647r;

    /* renamed from: s */
    public String f157648s;

    /* renamed from: w */
    public int f157652w;

    /* renamed from: x */
    public com.tencent.mm.storage.d3 f157653x;

    /* renamed from: t */
    public boolean f157649t = false;

    /* renamed from: u */
    public int f157650u = -1;

    /* renamed from: v */
    public boolean f157651v = false;

    /* renamed from: y */
    public final ht4.o0 f157654y = new oo(this);

    public static /* synthetic */ ListView K6(SnsStrangerCommentDetailUI snsStrangerCommentDetailUI) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        ListView listView = snsStrangerCommentDetailUI.f157637e;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        return listView;
    }

    public static /* synthetic */ com.tencent.mm.storage.d3 L6(SnsStrangerCommentDetailUI snsStrangerCommentDetailUI) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        com.tencent.mm.storage.d3 d3Var = snsStrangerCommentDetailUI.f157653x;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        return d3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0118  */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void M6() {
        /*
            Method dump skipped, instructions count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI.M6():void");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        return R.layout.cr0;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        this.f157637e = (ListView) findViewById(R.id.p7);
        this.f157638f = (SnsCommentFooter) findViewById(R.id.c76);
        this.f157639g = View.inflate(this, R.layout.cts, null);
        SnsMethodCalculate.markStartTimeMs("initHeader", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        this.f157640h = (LinearLayout) this.f157639g.findViewById(R.id.qg);
        this.f157642m = (ImageView) this.f157639g.findViewById(R.id.od);
        this.f157643n = (TextView) this.f157639g.findViewById(R.id.qo);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).da(this.f157642m, this.f157645p.getUserName(), fz3.d.f234378a.i());
        p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
        String userName = this.f157645p.getUserName();
        ((o53.a) u0Var).getClass();
        String strC = nt0.x1.c(userName);
        TextView textView = this.f157643n;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        float textSize = this.f157643n.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, strC, textSize));
        this.f157642m.setContentDescription(String.format(getResources().getString(R.string.j1u), strC));
        M6();
        SnsMethodCalculate.markStartTimeMs("setImageClick", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        for (int i16 = 0; i16 < ((ArrayList) this.f157641i).size(); i16++) {
            qh qhVar = new qh();
            qhVar.f160373a = this.f157645p.getLocalid();
            qhVar.f160374b = i16;
            ((View) ((ArrayList) this.f157641i).get(i16)).setTag(qhVar);
            ((View) ((ArrayList) this.f157641i).get(i16)).setOnClickListener(new qo(this));
        }
        SnsMethodCalculate.markEndTimeMs("setImageClick", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        SnsMethodCalculate.markEndTimeMs("initHeader", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        SnsMethodCalculate.markStartTimeMs("initCommentList", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        this.f157637e.addHeaderView(this.f157639g);
        this.f157647r = new wo(this, this);
        this.f157637e.post(new ro(this));
        this.f157637e.setAdapter((ListAdapter) this.f157647r);
        this.f157637e.setOnScrollListener(new so(this));
        SnsMethodCalculate.markEndTimeMs("initCommentList", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        SnsMethodCalculate.markStartTimeMs("initFooter", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        this.f157638f.setAfterEditAction(new ho(this));
        this.f157638f.I();
        this.f157638f.H();
        this.f157638f.setOnCommentSendImp(new io(this));
        this.f157638f.setCommentHint(getString(R.string.je0) + this.f157648s + getString(R.string.j8z));
        SnsMethodCalculate.markEndTimeMs("initFooter", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        setToTop(new jo(this));
        setBackBtn(new ko(this));
        addIconOptionMenu(0, R.raw.icons_outlined_more, new lo(this));
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsStrangerCommentDetailUI", "onAcvityResult requestCode:" + i16, null);
        if (i17 != -1) {
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
            return;
        }
        if (i16 == 1 && i17 == -1) {
            Cursor cursorManagedQuery = managedQuery(intent.getData(), null, null, null, null);
            if (cursorManagedQuery.moveToFirst()) {
                Intent intent2 = new Intent("android.intent.action.EDIT", Uri.parse("content://com.android.contacts/contacts/" + cursorManagedQuery.getString(cursorManagedQuery.getColumnIndexOrThrow("_id"))));
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent2);
                Collections.reverse(arrayList);
                ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsStrangerCommentDetailUI", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                startActivity((Intent) arrayList.get(0));
                ie0.a.f(this, "com/tencent/mm/plugin/sns/ui/SnsStrangerCommentDetailUI", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        }
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        super.onCreate(bundle);
        setMMTitle(R.string.j9r);
        this.f157644o = getIntent().getLongExtra("INTENT_SNSID", 0L);
        this.f157648s = getIntent().getStringExtra("INTENT_TALKER");
        this.f157645p = com.tencent.mm.plugin.sns.model.l4.ic().e1(this.f157644o);
        this.f157652w = getIntent().getIntExtra("INTENT_SOURCE", -1);
        rg0.j1.i();
        this.f157653x = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(this.f157648s, true);
        if (this.f157645p == null || this.f157648s == null) {
            finish();
            SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        } else {
            this.f157646q = new mh(this);
            com.tencent.mm.plugin.sns.model.l4.Qb().add(this.f157654y);
            initView();
            SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        com.tencent.mm.plugin.sns.model.l4.Qb().remove(this.f157654y);
        com.tencent.mm.plugin.sns.model.l4.Na().O(this);
        wo woVar = this.f157647r;
        if (woVar != null) {
            woVar.c();
        }
        super.onDestroy();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onImageFinish(String str, int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        SnsMethodCalculate.markEndTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        com.tencent.mm.plugin.sns.model.l4.Zb().w(this);
        super.onPause();
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        com.tencent.mm.plugin.sns.model.l4.Zb().c(this);
        super.onResume();
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSetbg() {
        SnsMethodCalculate.markStartTimeMs("onSetbg", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        SnsMethodCalculate.markEndTimeMs("onSetbg", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSightFinish(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        SnsMethodCalculate.markEndTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onThumbFinish(String str) {
        SnsMethodCalculate.markStartTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        M6();
        SnsMethodCalculate.markEndTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
    }
}
