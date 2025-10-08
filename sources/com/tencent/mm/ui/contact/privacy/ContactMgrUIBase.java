package com.tencent.mm.ui.contact.privacy;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import com.tencent.mm.R;
import com.tencent.mm.chatroom.ui.SelectMemberScrollBar;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.zero.a;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.contact.ContactCountView;
import com.tencent.mm.ui.contact.item.d;
import com.tencent.mm.ui.contact.item.u;
import com.tencent.mm.ui.contact.k4;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.dialog.r3;
import eo4.e;
import ht4.x0;
import ht4.y0;
import i05.j;
import i05.j0;
import i05.m;
import i05.n;
import i05.o;
import i05.r;
import i05.s;
import i05.t;
import i05.v;
import i05.w;
import i05.x;
import i05.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import je0.c;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public abstract class ContactMgrUIBase extends MMActivity implements k4, x0, u0 {
    public static final /* synthetic */ int F = 0;
    public boolean A;
    public boolean B;

    /* renamed from: g */
    public ListView f194161g;

    /* renamed from: h */
    public y f194162h;

    /* renamed from: i */
    public TextView f194163i;

    /* renamed from: m */
    public TextView f194164m;

    /* renamed from: n */
    public View f194165n;

    /* renamed from: o */
    public ContactCountView f194166o;

    /* renamed from: p */
    public EditText f194167p;

    /* renamed from: q */
    public Button f194168q;

    /* renamed from: r */
    public Button f194169r;

    /* renamed from: s */
    public Button f194170s;

    /* renamed from: t */
    public String f194171t;

    /* renamed from: u */
    public int f194172u;

    /* renamed from: y */
    public int f194176y;

    /* renamed from: z */
    public int f194177z;

    /* renamed from: e */
    public List f194159e = new ArrayList();

    /* renamed from: f */
    public final List f194160f = new ArrayList();

    /* renamed from: v */
    public r3 f194173v = null;

    /* renamed from: w */
    public final int f194174w = ((a) ((e) j1.s(e.class))).b().b("MMBatchModContactTypeMaxNumForServer", 30);

    /* renamed from: x */
    public final int f194175x = ((a) ((e) j1.s(e.class))).b().b("MMBatchModContactTypeMaxNumForClient", 30);
    public final Handler C = new Handler(Looper.getMainLooper());
    public final Runnable D = new m(this);
    public final j0 E = new j0(this);

    public abstract y K6(k4 k4Var);

    public CharSequence L6() {
        return getResources().getString(R.string.hlf);
    }

    public ListView M3() {
        return this.f194161g;
    }

    public abstract void M6();

    public abstract void N6();

    public void O6(Intent intent, Context context) {
    }

    @Override // com.tencent.mm.ui.contact.k4
    public String P5(d dVar) {
        return null;
    }

    public abstract boolean P6(AdapterView adapterView, View view, int i16, long j16);

    public abstract void Q6(AdapterView adapterView, View view, int i16, long j16);

    public void R6(Intent intent, Context context) {
    }

    public void S6(Intent intent) {
        intent.putExtra("already_select_contact", (String[]) this.f194159e.toArray(new String[0]));
        intent.putExtra("privacy_del_tips", this.f194171t);
        intent.putExtra("privacy_source_type", this.f194162h.v());
    }

    public void T6() {
        if (this.A) {
            this.A = false;
            Toast.makeText(this, getString(R.string.hld), 0).show();
        }
        if (this.B) {
            this.B = false;
            Toast.makeText(this, getString(R.string.hle), 0).show();
        }
    }

    public void U6() {
        if (this.A) {
            this.A = false;
            Toast.makeText(this, getString(R.string.ej), 0).show();
        }
        if (this.B) {
            this.B = false;
            Toast.makeText(this, getString(R.string.em), 0).show();
        }
    }

    public void V6() {
        this.f194166o.setFixedContactCount(this.f194162h.u());
        this.f194163i.setVisibility(this.f194162h.u() == 0 ? 0 : 8);
        this.f194169r.setEnabled(this.f194162h.u() > 0);
    }

    public synchronized void W6() {
        this.C.removeCallbacksAndMessages(null);
        this.C.post(this.D);
    }

    public synchronized void X6() {
        this.C.removeCallbacksAndMessages(null);
        this.C.postDelayed(this.D, 350L);
    }

    public void Y6() {
    }

    public void Z6() {
    }

    public void g(int i16, y0 y0Var, Object obj) {
        m2.j("MicroMsg.ContactMgrUIBase", "onNotifyChange: event = " + i16 + " stg = " + y0Var + " obj = " + obj, null);
        if (i16 == 4) {
            X6();
        }
    }

    public Activity getActivity() {
        return this;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c_y;
    }

    @Override // com.tencent.mm.ui.contact.k4
    public boolean m5(d dVar) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x002d  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityResult(int r8, int r9, android.content.Intent r10) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.contact.privacy.ContactMgrUIBase.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(L6());
        this.f194161g = (ListView) findViewById(R.id.jf5);
        setToTop(new n(this));
        this.f194163i = (TextView) findViewById(R.id.dfx);
        this.f194164m = (TextView) findViewById(R.id.aw0);
        this.f194162h = K6(this);
        this.f194165n = findViewById(R.id.meq);
        String stringExtra = getIntent().getStringExtra("intent_status_show_bottom_tips");
        if (x8.K0(stringExtra)) {
            this.f194164m.setVisibility(8);
        } else {
            this.f194164m.setText(stringExtra);
            this.f194164m.setVisibility(0);
        }
        this.f194161g.setOnItemClickListener(new o(this));
        this.f194161g.setOnItemLongClickListener(new r(this));
        this.f194161g.setOnTouchListener(new s(this));
        this.f194161g.setAdapter((ListAdapter) this.f194162h);
        ListView listView = this.f194161g;
        ContactCountView contactCountView = new ContactCountView(this);
        this.f194166o = contactCountView;
        listView.addFooterView(contactCountView, null, false);
        this.f194166o.setVisible(false);
        ((SelectMemberScrollBar) findViewById(R.id.jft)).setOnScrollBarTouchListener(new t(this));
        MMEditText mMEditText = (MMEditText) findViewById(R.id.mjh);
        this.f194167p = mMEditText;
        mMEditText.addTextChangedListener(new v(this));
        View view = this.f194165n;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/contact/privacy/ContactMgrUIBase", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/contact/privacy/ContactMgrUIBase", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f194168q = (Button) findViewById(R.id.lf);
        this.f194169r = (Button) findViewById(R.id.hq1);
        Button button = (Button) findViewById(R.id.crz);
        this.f194170s = button;
        button.setEnabled(false);
        this.f194168q.setVisibility(0);
        this.f194169r.setVisibility(0);
        this.f194170s.setVisibility(8);
        this.f194168q.setOnClickListener(new w(this));
        this.f194169r.setOnClickListener(new x(this));
        setBackBtn(new j(this));
        V6();
        j1.i();
        ((u1) ((i3) j1.s(i3.class))).fa().a(this);
        j1.i();
        j1.n().f345592b.a(3990, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.E.c();
        j1.i();
        ((u1) ((i3) j1.s(i3.class))).fa().e(this);
        j1.i();
        j1.n().f345592b.s(3990, this);
        this.f194162h.k();
        super.onDestroy();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.ContactMgrUIBase", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str + ", scene type = " + n1Var.getType(), null);
    }

    public boolean t4(d dVar) {
        if (!(dVar instanceof u)) {
            return false;
        }
        return ((LinkedList) this.f194162h.f266069r).contains(((u) dVar).f193896y);
    }
}
