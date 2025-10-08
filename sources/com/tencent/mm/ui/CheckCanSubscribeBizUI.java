package com.tencent.mm.ui;

import android.content.Intent;
import android.os.Looper;
import android.view.KeyEvent;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GetA8KeyRedirectEvent;
import com.tencent.mm.ui.chatting.ChattingUI;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class CheckCanSubscribeBizUI extends MMActivity implements ht4.x0, com.tencent.mm.modelbase.u0, ht4.o0 {

    /* renamed from: e, reason: collision with root package name */
    public String f185016e;

    /* renamed from: f, reason: collision with root package name */
    public String f185017f;

    /* renamed from: g, reason: collision with root package name */
    public String f185018g;

    /* renamed from: h, reason: collision with root package name */
    public int f185019h;

    /* renamed from: i, reason: collision with root package name */
    public LinkedList f185020i;

    /* renamed from: m, reason: collision with root package name */
    public String f185021m;

    /* renamed from: n, reason: collision with root package name */
    public int f185022n;

    /* renamed from: o, reason: collision with root package name */
    public int f185023o;

    /* renamed from: r, reason: collision with root package name */
    public String f185026r;

    /* renamed from: v, reason: collision with root package name */
    public int f185030v;

    /* renamed from: w, reason: collision with root package name */
    public String f185031w;

    /* renamed from: p, reason: collision with root package name */
    public boolean f185024p = false;

    /* renamed from: q, reason: collision with root package name */
    public boolean f185025q = false;

    /* renamed from: s, reason: collision with root package name */
    public boolean f185027s = false;

    /* renamed from: t, reason: collision with root package name */
    public boolean f185028t = false;

    /* renamed from: u, reason: collision with root package name */
    public boolean f185029u = false;

    /* renamed from: x, reason: collision with root package name */
    public int f185032x = 0;

    public static void K6(CheckCanSubscribeBizUI checkCanSubscribeBizUI) {
        synchronized (checkCanSubscribeBizUI) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CheckCanSubscribeBizUI", "dealSuccess..,canJump = " + checkCanSubscribeBizUI.f185024p, null);
            int i16 = checkCanSubscribeBizUI.f185030v;
            if (i16 == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CheckCanSubscribeBizUI", "dealSuccess  MM_CHECK_CAN_SUBSCRIBE_BIZ_SCENE_WEBVIEW", null);
                Intent intent = new Intent();
                intent.putExtra("rawUrl", checkCanSubscribeBizUI.f185031w);
                oq4.l.j(checkCanSubscribeBizUI, "webview", ".ui.tools.WebViewUI", intent, null);
                checkCanSubscribeBizUI.finish();
                return;
            }
            if (i16 != 0 || checkCanSubscribeBizUI.f185032x != 1) {
                if (checkCanSubscribeBizUI.M6() && checkCanSubscribeBizUI.f185024p) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CheckCanSubscribeBizUI", "dealSuccess  jumpToChattingUI", null);
                    checkCanSubscribeBizUI.N6();
                } else if (checkCanSubscribeBizUI.f185024p) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CheckCanSubscribeBizUI", "dealSuccess  jumpToContactInfoUI", null);
                    checkCanSubscribeBizUI.O6();
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CheckCanSubscribeBizUI", "dealSuccess  not canJump", null);
                }
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CheckCanSubscribeBizUI", "dealSuccess  MM_CHECK_CAN_SUBSCRIBE_BIZ_SCENE_PROFILE  extInfo:" + checkCanSubscribeBizUI.f185018g, null);
            if (checkCanSubscribeBizUI.f185028t) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CheckCanSubscribeBizUI", "has jump ignore this scene", null);
                return;
            }
            checkCanSubscribeBizUI.f185028t = true;
            nt0.n8.e().a(233, checkCanSubscribeBizUI);
            nt0.n8.e().g(new com.tencent.mm.modelsimple.j0(checkCanSubscribeBizUI.f185018g, null, 4, 0, tq4.rf.a(), new byte[0]));
        }
    }

    public final void L6(int i16, int i17, String str) {
        co.a.makeText(this, getString(R.string.f49171k62), 1).show();
        if (this.f185022n == 1) {
            LauncherUI.d7(this);
        }
    }

    public final synchronized boolean M6() {
        boolean z16;
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(this.f185017f, true);
        if (d3VarN == null || ((int) d3VarN.f61774x2) == 0) {
            StringBuilder sb6 = new StringBuilder("contact is null == ");
            sb6.append(d3VarN == null);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CheckCanSubscribeBizUI", sb6.toString(), null);
            z16 = true;
        } else {
            z16 = false;
        }
        if (this.f185029u) {
            if (d3VarN == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CheckCanSubscribeBizUI", "hasConcerned  contact == null  return false", null);
                this.f185024p = false;
                setResult(5);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CheckCanSubscribeBizUI", "showErrToast", null);
                co.a.makeText(this, R.string.hxi, 1).show();
                if (this.f185022n == 1) {
                    LauncherUI.d7(this);
                }
                finish();
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CheckCanSubscribeBizUI", "hasConcerned  isContact :" + d3VarN.u2(), null);
            this.f185024p = true;
            this.f185025q = true;
            if (!d3VarN.u2()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CheckCanSubscribeBizUI", "hasConcerned  return false", null);
                return false;
            }
        } else {
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CheckCanSubscribeBizUI", "hasConcerned  needToAddOrUpdateContact = true  canJump" + this.f185024p, null);
                if (this.f185024p) {
                    setResult(5);
                    finish();
                } else {
                    ((nt0.w6) nt0.x7.a()).a(this.f185017f, "", new y1(this));
                }
                return false;
            }
            if (!d3VarN.u2()) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CheckCanSubscribeBizUI", "is not contact.", null);
                this.f185024p = true;
                return false;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CheckCanSubscribeBizUI", "hasConcerned  return true", null);
        this.f185024p = true;
        this.f185025q = true;
        return true;
    }

    public final void N6() {
        if (this.f185028t) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CheckCanSubscribeBizUI", "jump to ChattingUI", null);
        Intent intentPutExtra = new Intent().putExtra("Chat_User", this.f185017f);
        intentPutExtra.putExtra("finish_direct", true);
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f185017f)) {
            com.tencent.mm.ui.contact.f1.c(intentPutExtra, this.f185017f);
        }
        intentPutExtra.setClass(this, ChattingUI.class);
        if (this.f185027s) {
            return;
        }
        setResult(-1);
        this.f185028t = true;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentPutExtra);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/ui/CheckCanSubscribeBizUI", "jumpToChattingUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/ui/CheckCanSubscribeBizUI", "jumpToChattingUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        finish();
    }

    public final void O6() {
        if (this.f185028t) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CheckCanSubscribeBizUI", "jump to ContactInfoUI", null);
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(this.f185017f, true);
        Intent intent = new Intent();
        intent.putExtra("Contact_Scene", this.f185023o);
        intent.putExtra("Verify_ticket", this.f185026r);
        intent.putExtra("force_get_contact", true);
        intent.putExtra("key_use_new_contact_profile", true);
        if (d3VarN != null) {
            intent.putExtra("Contact_Alias", d3VarN.y0());
            intent.putExtra("Contact_Nick", d3VarN.S0());
            intent.putExtra("Contact_Signature", d3VarN.V);
            intent.putExtra("Contact_RegionCode", d3VarN.f248400l1);
            intent.putExtra("Contact_Sex", d3VarN.I);
            intent.putExtra("Contact_VUser_Info", d3VarN.f248425y0);
            intent.putExtra("Contact_VUser_Info_Flag", d3VarN.l1());
            intent.putExtra("Contact_KWeibo_flag", d3VarN.p1());
            intent.putExtra("Contact_KWeibo", d3VarN.f248422x0);
            intent.putExtra("Contact_KWeiboNick", d3VarN.r1());
        }
        intent.putExtra("Contact_User", this.f185017f);
        if (this.f185027s) {
            return;
        }
        setResult(-1);
        this.f185028t = true;
        oq4.l.j(this, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        finish();
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        if (obj == null || !(obj instanceof String)) {
            return;
        }
        onNotifyChange((String) obj, null);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bmq;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x018a  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r14) {
        /*
            Method dump skipped, instructions count: 448
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.CheckCanSubscribeBizUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        LinkedList linkedList = this.f185020i;
        if (linkedList != null) {
            linkedList.clear();
        }
        if (rg0.j1.a()) {
            nt0.n8.e().s(605, this);
            bu0.x2.Ka().remove(this);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().e(this);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 == 4 && keyEvent.getRepeatCount() == 0) {
            this.f185027s = true;
            if (this.f185028t) {
                return true;
            }
        }
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        new com.tencent.mm.sdk.platformtools.q3().post(new a2(this, str));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var.getType() == 605) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CheckCanSubscribeBizUI", "onSceneEnd, MMFunc_CheckCanSubscribeBiz  do nothing", null);
            return;
        }
        if (n1Var.getType() != 233) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CheckCanSubscribeBizUI", "un support scene type : %d", Integer.valueOf(n1Var.getType()));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CheckCanSubscribeBizUI", "onSceneEnd, MMFunc_GetA8Key", null);
        nt0.n8.e().s(233, this);
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CheckCanSubscribeBizUI", "onSceneEnd, geta8key  errType = %d, errCode = %d", Integer.valueOf(i16), Integer.valueOf(i17));
            L6(i16, i17, str);
            return;
        }
        com.tencent.mm.modelsimple.j0 j0Var = (com.tencent.mm.modelsimple.j0) n1Var;
        int iN = j0Var.N();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CheckCanSubscribeBizUI", "geta8key, action code = %d", Integer.valueOf(iN));
        if (iN != 15) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CheckCanSubscribeBizUI", "onSceneEnd, geta8key  actionCode = " + iN, null);
            L6(i16, i17, str);
            return;
        }
        String strS = j0Var.S();
        GetA8KeyRedirectEvent getA8KeyRedirectEvent = new GetA8KeyRedirectEvent();
        dl.cf cfVar = getA8KeyRedirectEvent.f51721g;
        cfVar.f212489a = iN;
        cfVar.f212490b = strS;
        cfVar.f212491c = new WeakReference(this);
        getA8KeyRedirectEvent.b(Looper.myLooper());
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }
}
