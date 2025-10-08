package com.tencent.mm.ui.contact;

import android.content.Context;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelvoiceaddr.ui.VoiceSearchLayout;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ic;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

/* loaded from: classes7.dex */
public class ChatroomContactUI extends MMActivity implements com.tencent.mm.modelbase.u0, ht4.o0 {

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f193408v = 0;

    /* renamed from: e, reason: collision with root package name */
    public ListView f193409e;

    /* renamed from: f, reason: collision with root package name */
    public ContactCountView f193410f;

    /* renamed from: g, reason: collision with root package name */
    public VoiceSearchLayout f193411g;

    /* renamed from: h, reason: collision with root package name */
    public View f193412h;

    /* renamed from: i, reason: collision with root package name */
    public iw0.r f193413i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f193414m;

    /* renamed from: n, reason: collision with root package name */
    public r0 f193415n;

    /* renamed from: o, reason: collision with root package name */
    public w45.u f193416o;

    /* renamed from: p, reason: collision with root package name */
    public o55.r f193417p;

    /* renamed from: q, reason: collision with root package name */
    public String f193418q;

    /* renamed from: r, reason: collision with root package name */
    public int f193419r = 0;

    /* renamed from: s, reason: collision with root package name */
    public int f193420s = 0;

    /* renamed from: t, reason: collision with root package name */
    public final tw4.t4 f193421t = new x0(this);

    /* renamed from: u, reason: collision with root package name */
    public final com.tencent.mm.pluginsdk.ui.b0 f193422u = new com.tencent.mm.pluginsdk.ui.b0(new y0(this));

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44500s8;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        TextView textView = (TextView) findViewById(R.id.dg6);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(textView, arrayList.toArray(), "com/tencent/mm/ui/contact/ChatroomContactUI", "hideViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        textView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(textView, "com/tencent/mm/ui/contact/ChatroomContactUI", "hideViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ListView listView = (ListView) findViewById(R.id.f39476mf);
        this.f193409e = listView;
        listView.setAdapter((ListAdapter) null);
        TextView textView2 = (TextView) findViewById(R.id.dg6);
        this.f193414m = textView2;
        textView2.setText(R.string.f45868eu);
        View viewFindViewById = findViewById(R.id.f43543og0);
        this.f193412h = viewFindViewById;
        viewFindViewById.setOnTouchListener(new z0(this));
        r0 r0Var = new r0(this, "@all.chatroom.contact");
        this.f193415n = r0Var;
        r0Var.r(true);
        w45.u uVar = new w45.u(getContext(), 1);
        this.f193416o = uVar;
        uVar.f388953q = "@all.chatroom.contact";
        iw0.r rVar = new iw0.r(true, true);
        this.f193413i = rVar;
        a1 a1Var = new a1(this);
        rVar.f273177u = a1Var;
        rVar.f197216i = a1Var;
        addSearchMenu(true, rVar);
        this.f193415n.getClass();
        this.f193415n.getClass();
        this.f193415n.getClass();
        ListView listView2 = this.f193409e;
        com.tencent.mm.pluginsdk.ui.b0 b0Var = this.f193422u;
        listView2.setOnScrollListener(b0Var);
        this.f193415n.f194203s = b0Var;
        this.f193417p = new o55.r(getContext());
        this.f193409e.setOnItemClickListener(new b1(this));
        this.f193409e.setOnItemLongClickListener(new c1(this));
        this.f193409e.setOnTouchListener(new s0(this));
        ListView listView3 = this.f193409e;
        ContactCountView contactCountView = new ContactCountView(this);
        this.f193410f = contactCountView;
        listView3.addFooterView(contactCountView, null, false);
        setBackBtn(new t0(this));
        setToTop(new u0(this));
        this.f193409e.setAdapter((ListAdapter) this.f193415n);
        this.f193416o.y(false);
        this.f193409e.setVisibility(0);
        this.f193411g = new VoiceSearchLayout(this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(14);
        this.f193411g.setLayoutParams(layoutParams);
        this.f193411g.setTopMargin(com.tencent.mm.sdk.platformtools.j.d(this, 100.0f));
        this.f193411g.setVisibility(8);
        ((ViewGroup) findViewById(R.id.p7i)).addView(this.f193411g);
        VoiceSearchLayout voiceSearchLayout = this.f193411g;
        if (voiceSearchLayout != null) {
            voiceSearchLayout.setOnVisibleChangeListener(new w0(this));
        }
        if (this.f193415n.getCount() == 0) {
            this.f193414m.setSingleLine(false);
            this.f193414m.setPadding(40, 0, 40, 0);
            this.f193414m.setVisibility(0);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.f45838dw);
        initView();
        nt0.n8.e().a(138, this);
        ((ht4.y0) nt0.n8.b().r()).a(this.f193415n);
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.ChatroomContactUI)).sd(this, qq1.a.GroupChatList);
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        AdapterView.AdapterContextMenuInfo adapterContextMenuInfo = (AdapterView.AdapterContextMenuInfo) contextMenuInfo;
        if (((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(this.f193418q, true) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatroomContactUI", "onCreateContextMenu, contact is null, username = " + this.f193418q, null);
        } else if (nt0.b2.K(this.f193418q)) {
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context = view.getContext();
            p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
            String str = this.f193418q;
            ((o53.a) u0Var).getClass();
            String strC = nt0.x1.c(str);
            ((w90.e) xVar).getClass();
            contextMenu.setHeaderTitle(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strC));
            contextMenu.add(adapterContextMenuInfo.position, 1, 0, R.string.f45866eq);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        nt0.n8.e().s(138, this);
        ((ht4.y0) nt0.n8.b().r()).e(this.f193415n);
        r0 r0Var = this.f193415n;
        rw4.g gVar = r0Var.f194201q;
        if (gVar != null) {
            gVar.a();
            r0Var.f194201q = null;
        }
        this.f193415n.c();
        this.f193415n.f196428h = null;
        w45.u uVar = this.f193416o;
        rw4.g gVar2 = uVar.f388962z;
        if (gVar2 != null) {
            gVar2.a();
            uVar.f388962z = null;
        }
        this.f193416o.c();
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        ContactCountView contactCountView = this.f193410f;
        if (contactCountView != null) {
            contactCountView.setContactType(2);
            this.f193410f.a();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        nt0.n8.b().m().remove(this);
        iw0.r rVar = this.f193413i;
        if (rVar != null) {
            rVar.b();
            rVar.s();
        }
        w45.u uVar = this.f193416o;
        if (uVar != null) {
            nt0.n8.e().s(106, uVar);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ContactCountView contactCountView = this.f193410f;
        if (contactCountView != null) {
            contactCountView.setContactType(2);
            this.f193410f.a();
        }
        nt0.n8.b().m().add(this);
        if (this.f193413i != null && this.f193411g != null) {
            if (cv0.c.i() || !com.tencent.mm.sdk.platformtools.k2.d().equals("zh_CN")) {
                this.f193413i.f273174r = false;
            } else {
                iw0.r rVar = this.f193413i;
                rVar.f273174r = false;
                rVar.f273178v = this.f193411g;
                rVar.f273176t = 1;
                rVar.f273175s = 2;
            }
        }
        w45.u uVar = this.f193416o;
        if (uVar != null) {
            nt0.n8.e().a(106, uVar);
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (com.tencent.mm.sdk.platformtools.x8.U0(this) && !ic.a(this, i16, i17, str, 4) && i16 == 0 && i17 == 0 && n1Var.getType() == 138) {
            r0 r0Var = this.f193415n;
            if (r0Var != null) {
                r0Var.f();
            }
            w45.u uVar = this.f193416o;
            if (uVar != null) {
                uVar.f();
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(dw4.n.class);
    }
}
