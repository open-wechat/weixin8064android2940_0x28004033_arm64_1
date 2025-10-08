package com.tencent.mm.plugin.ipcall.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.IPCallNewXmlInfoChangeEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;

/* loaded from: classes10.dex */
public class IPCallAddressUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: e */
    public ListView f134067e;

    /* renamed from: g */
    public View f134069g;

    /* renamed from: f */
    public m0 f134068f = null;

    /* renamed from: h */
    public int f134070h = 0;

    /* renamed from: i */
    public boolean f134071i = false;

    /* renamed from: m */
    public boolean f134072m = true;

    /* renamed from: n */
    public boolean f134073n = false;

    /* renamed from: o */
    public final IListener f134074o = new IListener<IPCallNewXmlInfoChangeEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.ipcall.ui.IPCallAddressUI.1
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 682820784;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            m0 m0Var = IPCallAddressUI.this.f134068f;
            if (m0Var == null) {
                return true;
            }
            com.tencent.mm.sdk.platformtools.x3.h(new i0(m0Var));
            return true;
        }
    };

    /* renamed from: p */
    public final Runnable f134075p = new o0(this);

    /* renamed from: com.tencent.mm.plugin.ipcall.ui.IPCallAddressUI$1 */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 extends IListener<IPCallNewXmlInfoChangeEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 682820784;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            m0 m0Var = IPCallAddressUI.this.f134068f;
            if (m0Var == null) {
                return true;
            }
            com.tencent.mm.sdk.platformtools.x3.h(new i0(m0Var));
            return true;
        }
    }

    public final void K6() {
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        boolean zA = pp4.u.a(this, "android.permission.READ_CONTACTS", 48, null, null);
        Boolean boolValueOf = Boolean.valueOf(zA);
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallAddressUI", "summerper checkPermission checkContacts[%b],stack[%s]", boolValueOf, new com.tencent.mm.sdk.platformtools.c4());
        if (zA) {
            ot4.d.b(this.f134075p, "IPCallAddressUI_LoadSystemAddressBook");
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.blk;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f134070h == 1) {
            ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.r(new Intent(), this);
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onBusinessPermissionDenied(String str) {
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tencent.mm.storage.r2 r2VarQ = n8.b().q();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERFINO_IPCALL_HAS_ACTIVITY_BOOLEAN;
        Boolean bool = Boolean.FALSE;
        if (((Boolean) r2VarQ.m(y2Var, bool)).booleanValue()) {
            n8.b().q().x(y2Var, bool);
            Intent intent = new Intent();
            intent.setClass(getContext(), IPCallAcitivityUI.class);
            AppCompatActivity context = getContext();
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallAddressUI", "onCreate", "(Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/ipcall/ui/IPCallAddressUI", "onCreate", "(Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            overridePendingTransition(R.anim.ea, R.anim.e6);
            this.f134072m = false;
        }
        setBackBtn(new n0(this));
        if (this.f134072m) {
            this.f134073n = true;
            K6();
        }
        com.tencent.mm.storage.r2 r2VarQ2 = n8.b().q();
        com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.USERINFO_IPCALL_FIRST_IN_BOOLEAN;
        Boolean bool2 = Boolean.TRUE;
        this.f134071i = ((Boolean) r2VarQ2.m(y2Var2, bool2)).booleanValue();
        setMMTitle(R.string.g3s);
        this.f134067e = (ListView) findViewById(R.id.mc);
        View viewFindViewById = findViewById(R.id.n3);
        this.f134069g = viewFindViewById;
        ListView listView = this.f134067e;
        m0 m0Var = new m0(this, listView, viewFindViewById);
        this.f134068f = m0Var;
        m0Var.f134455b = new j3(this);
        ViewGroup viewGroup = (ViewGroup) View.inflate(this, R.layout.blw, null);
        listView.addHeaderView(viewGroup, null, false);
        listView.setAdapter((ListAdapter) m0Var.f134455b);
        m0Var.f134459f = (TextView) viewGroup.findViewById(R.id.d9);
        m0Var.f134460g = (TextView) viewGroup.findViewById(R.id.dq);
        m0Var.f134461h = (LinearLayout) viewGroup.findViewById(R.id.d1);
        m0Var.f134462i = (TextView) viewGroup.findViewById(R.id.d2);
        m0Var.f134463j = (ImageView) viewGroup.findViewById(R.id.oss);
        viewGroup.findViewById(R.id.ds).setOnClickListener(new d0(m0Var));
        viewGroup.findViewById(R.id.cfm).setOnClickListener(new e0(m0Var));
        viewGroup.findViewById(R.id.cyv).setOnClickListener(new f0(m0Var));
        listView.setOnItemClickListener(new g0(m0Var));
        listView.setOnItemLongClickListener(new h0(m0Var));
        if (((Boolean) n8.b().q().m(y2Var2, bool2)).booleanValue()) {
            com.tencent.mm.plugin.ipcall.model.k.a().d(true);
            n8.b().q().x(y2Var2, bool);
        } else {
            com.tencent.mm.plugin.ipcall.model.k.a().d(false);
        }
        if (m0Var.f134455b.getCount() > 0) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallAddressController", "onCreate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/ipcall/ui/IPCallAddressController", "onCreate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallAddressController", "onCreate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/ipcall/ui/IPCallAddressController", "onCreate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        com.tencent.mm.sdk.platformtools.x3.h(new j0(m0Var));
        com.tencent.mm.sdk.platformtools.x3.h(new i0(m0Var));
        m0Var.f134458e = true;
        n8.e().a(CdnLogic.kAppTypeFestivalImage, this);
        this.f134074o.alive();
        this.f134070h = getIntent().getIntExtra("IPCallAddressUI_KFrom", 0);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(257L, 0L, 1L, true);
    }

    @Override // com.tencent.mm.ui.MMActivity, androidx.activity.ComponentActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m0 m0Var = this.f134068f;
        if (m0Var != null) {
            ListView listView = m0Var.f134454a;
            listView.setOnItemClickListener(null);
            listView.setOnItemLongClickListener(null);
            j3 j3Var = m0Var.f134455b;
            j3Var.getClass();
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            com.tencent.mm.modelavatar.b1.da().n(j3Var);
        }
        n8.e().s(CdnLogic.kAppTypeFestivalImage, this);
        this.f134074o.dead();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallAddressUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallAddressUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 == 48 && iArr[0] != 0 && this.f134071i) {
            this.f134071i = false;
            tw4.e1.B(this, getString(R.string.hhf), getString(R.string.hht), getString(R.string.g6z), getString(R.string.aq7), false, new p0(this), new q0(this));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m0 m0Var = this.f134068f;
        if (m0Var != null) {
            j3 j3Var = m0Var.f134455b;
            if (j3Var != null && !m0Var.f134458e) {
                j3Var.notifyDataSetChanged();
                if (m0Var.f134455b.getCount() > 0) {
                    View view = m0Var.f134456c;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallAddressController", "onResume", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/ipcall/ui/IPCallAddressController", "onResume", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                } else {
                    View view2 = m0Var.f134456c;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallAddressController", "onResume", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/ipcall/ui/IPCallAddressController", "onResume", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            m0Var.f134458e = false;
        }
        supportInvalidateOptionsMenu();
        if (az2.b.f10459b == null) {
            az2.b.f10459b = new az2.b();
        }
        az2.b.f10459b.a(true);
        if (this.f134073n) {
            return;
        }
        this.f134073n = true;
        K6();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        m0 m0Var;
        if ((n1Var instanceof yy2.g) && i16 == 0 && i17 == 0 && (m0Var = this.f134068f) != null) {
            com.tencent.mm.sdk.platformtools.x3.h(new j0(m0Var));
        }
    }
}
