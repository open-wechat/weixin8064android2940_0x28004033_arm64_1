package com.tencent.mm.plugin.card.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class CardNewMsgUI extends MMActivity implements fm1.e0 {

    /* renamed from: o */
    public static final /* synthetic */ int f89516o = 0;

    /* renamed from: e */
    public ListView f89517e;

    /* renamed from: f */
    public s3 f89518f;

    /* renamed from: g */
    public View f89519g;

    /* renamed from: h */
    public View f89520h;

    /* renamed from: i */
    public View f89521i = null;

    /* renamed from: m */
    public boolean f89522m = false;

    /* renamed from: n */
    public final View.OnClickListener f89523n = new p3(this);

    /* JADX WARN: Removed duplicated region for block: B:23:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void K6() {
        /*
            r12 = this;
            fm1.f0 r0 = gm1.t0.ya()
            java.util.List r0 = r0.f231663b
            r1 = 0
            if (r0 == 0) goto L17
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L12
            goto L17
        L12:
            int r0 = r0.size()
            goto L18
        L17:
            r0 = r1
        L18:
            r2 = 8
            if (r0 <= 0) goto L6b
            android.widget.ListView r0 = r12.f89517e
            r0.setVisibility(r1)
            android.view.View r0 = r12.f89519g
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.lang.ThreadLocal r3 = je0.c.f279565a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r11.add(r2)
            java.util.Collections.reverse(r11)
            java.lang.Object[] r4 = r11.toArray()
            java.lang.String r5 = "com/tencent/mm/plugin/card/ui/CardNewMsgUI"
            java.lang.String r6 = "doUpdate"
            java.lang.String r7 = "()V"
            java.lang.String r8 = "android/view/View_EXEC_"
            java.lang.String r9 = "setVisibility"
            java.lang.String r10 = "(I)V"
            r3 = r0
            ie0.a.d(r3, r4, r5, r6, r7, r8, r9, r10)
            java.lang.Object r1 = r11.get(r1)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r0.setVisibility(r1)
            java.lang.String r4 = "com/tencent/mm/plugin/card/ui/CardNewMsgUI"
            java.lang.String r5 = "doUpdate"
            java.lang.String r6 = "()V"
            java.lang.String r7 = "android/view/View_EXEC_"
            java.lang.String r8 = "setVisibility"
            java.lang.String r9 = "(I)V"
            ie0.a.f(r3, r4, r5, r6, r7, r8, r9)
            r0 = 1
            r12.enableOptionMenu(r0)
            goto Lb8
        L6b:
            android.widget.ListView r0 = r12.f89517e
            r0.setVisibility(r2)
            android.view.View r0 = r12.f89519g
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.ThreadLocal r3 = je0.c.f279565a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            r2.add(r3)
            java.util.Collections.reverse(r2)
            java.lang.Object[] r4 = r2.toArray()
            java.lang.String r5 = "com/tencent/mm/plugin/card/ui/CardNewMsgUI"
            java.lang.String r6 = "doUpdate"
            java.lang.String r7 = "()V"
            java.lang.String r8 = "android/view/View_EXEC_"
            java.lang.String r9 = "setVisibility"
            java.lang.String r10 = "(I)V"
            r3 = r0
            ie0.a.d(r3, r4, r5, r6, r7, r8, r9, r10)
            java.lang.Object r2 = r2.get(r1)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r0.setVisibility(r2)
            java.lang.String r4 = "com/tencent/mm/plugin/card/ui/CardNewMsgUI"
            java.lang.String r5 = "doUpdate"
            java.lang.String r6 = "()V"
            java.lang.String r7 = "android/view/View_EXEC_"
            java.lang.String r8 = "setVisibility"
            java.lang.String r9 = "(I)V"
            ie0.a.f(r3, r4, r5, r6, r7, r8, r9)
            r12.enableOptionMenu(r1)
        Lb8:
            com.tencent.mm.plugin.card.ui.s3 r0 = r12.f89518f
            r0.notifyDataSetChanged()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.card.ui.CardNewMsgUI.K6():void");
    }

    public void L6(String str, boolean z16) {
        Intent intent = new Intent(this, (Class<?>) CardDetailUI.class);
        intent.putExtra("key_card_id", str);
        intent.putExtra("key_is_share_card", z16);
        intent.putExtra("key_from_scene", 4);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/CardNewMsgUI", "gotoCardDetailUI", "(Ljava/lang/String;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/card/ui/CardNewMsgUI", "gotoCardDetailUI", "(Ljava/lang/String;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // fm1.e0
    public void S4(gm1.k kVar) {
        int i16 = kVar.field_msg_type;
        if ((i16 & 1) == 0 || (i16 & 3) == 0) {
            return;
        }
        K6();
        this.f89518f.f();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.qr;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.auc);
        setBackBtn(new h3(this));
        this.f89517e = (ListView) findViewById(R.id.baz);
        s3 s3Var = new s3(this);
        this.f89518f = s3Var;
        this.f89517e.setAdapter((ListAdapter) s3Var);
        this.f89517e.setOnItemClickListener(new i3(this));
        this.f89517e.setOnItemLongClickListener(new j3(this));
        this.f89517e.setOnScrollListener(new k3(this));
        this.f89518f.f196428h = new l3(this);
        addTextOptionMenu(0, getString(R.string.arp), new m3(this));
        this.f89519g = findViewById(R.id.cho);
        K6();
        this.f89520h = ad.b(this).inflate(R.layout.qo, (ViewGroup) null);
        this.f89521i = ad.b(this).inflate(R.layout.byg, (ViewGroup) null);
        int iX0 = gm1.t0.Ba().x0();
        if (iX0 > 0) {
            this.f89517e.addFooterView(this.f89520h);
            return;
        }
        s3 s3Var2 = this.f89518f;
        if (!(s3Var2.f89780o >= s3Var2.f89781p) && iX0 == 0 && gm1.t0.Ba().getCount() > 0) {
            this.f89517e.addFooterView(this.f89521i);
            this.f89522m = true;
            return;
        }
        s3 s3Var3 = this.f89518f;
        if ((s3Var3.f89780o >= s3Var3.f89781p) && iX0 == 0) {
            gm1.t0.Ba().getCount();
        }
    }

    @Override // fm1.e0
    public void onChange() {
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        fm1.f0 f0VarYa = gm1.t0.ya();
        if (f0VarYa.f231662a == null) {
            f0VarYa.f231662a = new ArrayList();
        }
        ((ArrayList) f0VarYa.f231662a).add(new WeakReference(this));
        gm1.t0.ya().d();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.f89518f.c();
        gm1.t0.ya().f(this);
        if (gm1.t0.Ba().x0() > 0) {
            gm1.t0.Ba().f254462d.i("CardMsgInfo", " update CardMsgInfo set read_state = 0  where read_state = 1");
        }
        super.onDestroy();
    }
}
