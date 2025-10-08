package com.tencent.mm.ui.chatting;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import com.tencent.mm.autogen.events.OPPOFloatWindowModeChangedEvent;
import com.tencent.mm.plugin.secdata.ui.MMSecDataFragmentActivity;
import com.tencent.mm.ui.chatting.component.qf;
import com.tencent.mm.ui.chatting.component.vk;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.oj;
import com.tencent.wcdb.core.Database;
import dl.am;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

@rg0.a2
/* loaded from: classes7.dex */
public class ChattingUI extends MMSecDataFragmentActivity {

    /* renamed from: p */
    public static final /* synthetic */ int f186630p = 0;

    /* renamed from: i */
    public ChattingUIFragment f186631i;

    /* renamed from: m */
    public final com.tencent.mm.sdk.platformtools.q3 f186632m = new com.tencent.mm.sdk.platformtools.q3();

    /* renamed from: n */
    public String f186633n = "";

    /* renamed from: o */
    public final f4.i f186634o = new y7(this);

    public static int U6(com.tencent.mm.storage.d3 d3Var, nx4.c cVar) {
        if (d3Var == null || cVar == null) {
            return -1;
        }
        String strH1 = d3Var.h1();
        if ("notification_messages".equals(strH1) || "notifymessage".equals(strH1)) {
            return 0;
        }
        boolean zO2 = d3Var.o2();
        com.tencent.mm.ui.chatting.manager.i iVar = cVar.f315255c;
        if (!zO2) {
            if (iVar.a(hx4.r.class) == null || !((hx4.r) iVar.a(hx4.r.class)).t()) {
                return cVar.A() ? nt0.b2.P(strH1) ? 10 : 7 : com.tencent.mm.storage.d3.d4(strH1) ? 9 : 6;
            }
            return 8;
        }
        hx4.g gVar = (hx4.g) iVar.a(hx4.g.class);
        if (gVar == null) {
            return -1;
        }
        com.tencent.mm.ui.chatting.component.biz.a aVar = (com.tencent.mm.ui.chatting.component.biz.a) gVar;
        return aVar.f187075r ? aVar.f187076s ? 2 : 1 : d3Var.p2() ? 4 : 5;
    }

    public static int V6(int i16, nx4.c cVar) {
        if (cVar == null) {
            return 0;
        }
        boolean zN0 = ((vk) ((hx4.e2) cVar.f315255c.a(hx4.e2.class))).n0();
        if (i16 == 1 || i16 == 2 || i16 == 4 || i16 == 5 || i16 == 6 || i16 == 7) {
            return zN0 ? 1 : 2;
        }
        return 0;
    }

    public ChattingUIFragment T6() {
        return new ChattingUIFragment(true);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        ChattingUIFragment chattingUIFragment = this.f186631i;
        if (chattingUIFragment == null || !chattingUIFragment.onKeyDown(keyEvent.getKeyCode(), keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        ChattingUIFragment chattingUIFragment = this.f186631i;
        if (chattingUIFragment != null && ((qf) ((hx4.g1) chattingUIFragment.f186525f.f315255c.a(hx4.g1.class))).f188012e && !((qf) ((hx4.g1) this.f186631i.f186525f.f315255c.a(hx4.g1.class))).f188013f) {
            int iI0 = ((qf) ((hx4.g1) this.f186631i.f186525f.f315255c.a(hx4.g1.class))).i0();
            getIntent().putExtra("select_record_msg_num", iI0);
            CopyOnWriteArraySet copyOnWriteArraySet = ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f186631i.f186525f.f315255c.a(hx4.w.class))).U;
            ArrayList<String> arrayList = new ArrayList<>();
            if (copyOnWriteArraySet != null) {
                Iterator it = copyOnWriteArraySet.iterator();
                long j16 = Database.DictDefaultMatchValue;
                while (it.hasNext()) {
                    g73.a aVar = (g73.a) it.next();
                    arrayList.add(aVar.f236580a + "");
                    long j17 = aVar.f236580a;
                    if (j17 < j16) {
                        j16 = j17;
                    }
                }
                getIntent().putStringArrayListExtra("key_selected_record_msg_list", arrayList);
                getIntent().putExtra("select_record_min_msg_id", j16);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI", "select record msg %s", Integer.valueOf(iI0));
            setResult(-1, getIntent());
        }
        super.finish();
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        HashSet hashSet = new HashSet();
        Set<Class<? extends UIComponent>> setImportUIComponents = super.importUIComponents();
        if (setImportUIComponents != null) {
            hashSet.addAll(setImportUIComponents);
        }
        hashSet.add(dw4.a0.class);
        hashSet.add(dw4.m.class);
        hashSet.add(dw4.u.class);
        hashSet.add(o80.b.class);
        return hashSet;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean isCallSuperOnSaveInstanceState() {
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_media_opt_saveinstance, true) && (oj.Q() || oj.A());
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        this.f186631i.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.ui.vas.launcher.VASLauncher, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        y7 y7Var = (y7) this.f186634o;
        if (y7Var.get() != null) {
            ((ia) y7Var.get()).S3();
        }
        if (eo.e0.e() || qt4.e.a() || eo.e0.f()) {
            OPPOFloatWindowModeChangedEvent oPPOFloatWindowModeChangedEvent = new OPPOFloatWindowModeChangedEvent();
            boolean zContains = configuration.toString().contains("mWindowingMode=100");
            am amVar = oPPOFloatWindowModeChangedEvent.f51901g;
            amVar.f212326a = zContains;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI", "onConfigurationChanged: OPPO isInMultiWindowMode:%s ", Boolean.valueOf(amVar.f212326a));
            oPPOFloatWindowModeChangedEvent.e();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0050  */
    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r11) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.ChattingUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        f4.i iVar = this.f186634o;
        if (((y7) iVar).get() != null) {
            ((ia) ((y7) iVar).get()).P3();
        }
    }

    @Override // com.tencent.mm.ui.vas.launcher.VASLauncher, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        return super.onKeyUp(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (oj.y()) {
            ((com.tencent.mm.booter.notification.x) nt0.n8.f()).f60621m = false;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI", "chatting onRequestPermissionsResult", null);
        this.f186631i.onRequestPermissionsResult(i16, strArr, iArr);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ((hr.a) ((ir.e) bv4.n0.c(ir.e.class))).getClass();
        if (com.tencent.mm.plugin.ai.data.business.tools_mp.a.f70284d.a()) {
            ((nc0.d0) ((oc0.u) bv4.n0.c(oc0.u.class))).da();
        }
        if (oj.y()) {
            ((com.tencent.mm.booter.notification.x) nt0.n8.f()).f60621m = true;
        }
        int iU6 = U6(((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(this.f186633n, true), this.f186631i.f186525f);
        if (iU6 == 6) {
            kq1.a aVar = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.ChattingUI_Single);
            aVar.sd(this, qq1.a.SingleChat);
            aVar.Rd(this, "ChattingUI_Single");
            return;
        }
        if (iU6 == 7) {
            kq1.a aVar2 = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.ChattingUI_Group);
            aVar2.sd(this, qq1.a.GroupChat);
            aVar2.Rd(this, "ChattingUI_Group");
            return;
        }
        if (iU6 == 9) {
            kq1.a aVar3 = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.ChattingUI_EnterpriseSingle);
            aVar3.sd(this, qq1.a.EnterpriseSingle);
            aVar3.Rd(this, "ChattingUI_EnterpriseSingle");
            return;
        }
        if (iU6 == 10) {
            kq1.a aVar4 = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.ChattingUI_EnterpriseGroup);
            aVar4.sd(this, qq1.a.EnterpriseGroup);
            aVar4.Rd(this, "ChattingUI_EnterpriseGroup");
            return;
        }
        if (iU6 == 4 || iU6 == 5) {
            kq1.a aVar5 = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.ChattingUI_Service);
            aVar5.sd(this, qq1.a.ServiceChat);
            aVar5.Rd(this, "ChattingUI_Service");
            return;
        }
        if (iU6 == 0) {
            kq1.a aVar6 = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.ChattingUI_NotifyMessages);
            aVar6.sd(this, qq1.a.ServiceNotification);
            aVar6.Rd(this, "ChattingUI_NotifyMessages");
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, android.app.Activity
    public void setRequestedOrientation(int i16) {
        f4.i iVar = this.f186634o;
        if (((y7) iVar).get() != null) {
            i16 = ((ia) ((y7) iVar).get()).T3(i16);
        }
        super.setRequestedOrientation(i16);
    }

    @Override // com.tencent.mm.ui.vas.launcher.VASLauncher, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int i16, Bundle bundle) {
        if (intent != null && intent.getComponent() != null) {
            com.tencent.mm.ui.tools.wb.f197498a.a(intent.getComponent().getClassName());
        }
        super.startActivityForResult(intent, i16, bundle);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean supportNavigationSwipeBack() {
        if (((y7) this.f186634o).get() != null) {
            return false;
        }
        return super.supportNavigationSwipeBack();
    }
}
