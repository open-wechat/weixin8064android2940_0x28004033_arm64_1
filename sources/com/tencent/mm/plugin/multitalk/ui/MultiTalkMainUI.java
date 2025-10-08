package com.tencent.mm.plugin.multitalk.ui;

import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.IBinder;
import android.os.PowerManager;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.autogen.events.FavoriteOperationEvent;
import com.tencent.mm.autogen.events.MultiTalkActionEvent;
import com.tencent.mm.plugin.appbrand.backgroundrunning.b1;
import com.tencent.mm.plugin.appbrand.backgroundrunning.x0;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.multitalk.ilinkservice.i4;
import com.tencent.mm.plugin.multitalk.ilinkservice.s2;
import com.tencent.mm.plugin.multitalk.ilinkservice.u4;
import com.tencent.mm.plugin.multitalk.model.a2;
import com.tencent.mm.plugin.multitalk.model.e3;
import com.tencent.mm.plugin.multitalk.model.k2;
import com.tencent.mm.plugin.multitalk.model.l2;
import com.tencent.mm.plugin.multitalk.model.n2;
import com.tencent.mm.plugin.multitalk.model.o2;
import com.tencent.mm.plugin.multitalk.model.r3;
import com.tencent.mm.plugin.multitalk.model.u0;
import com.tencent.mm.plugin.multitalk.model.v0;
import com.tencent.mm.plugin.multitalk.ui.widget.MultiTalkControlIconLayout;
import com.tencent.mm.plugin.multitalk.ui.widget.MultitalkFrameView;
import com.tencent.mm.plugin.multitalk.ui.widget.avatar_view.MultiTalkAvatarLayout;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.voip.model.v2protocal;
import com.tencent.mm.repairer.config.ilink_voip.RepairConfigVoIPMPSimulateCellularNetwork;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.ba;
import dl.d4;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import ji1.h0;
import jt.s0;
import k83.a1;
import k83.a5;
import k83.c5;
import k83.e4;
import k83.g3;
import k83.m1;
import k83.n3;
import k83.n4;
import k83.o3;
import k83.o4;
import nt0.w1;
import org.json.JSONException;
import rd5.t0;
import tw4.e1;
import tw4.u7;
import v55.c1;
import vt.i0;
import wq4.bm0;
import wq4.tl0;
import wq4.zk0;
import wt.e0;

@tw4.a(3)
@p55.d(0)
/* loaded from: classes13.dex */
public class MultiTalkMainUI extends MMActivity implements com.tencent.mm.plugin.multitalk.model.z, ServiceConnection, f50.j {
    public static final /* synthetic */ int E = 0;
    public v63.d D;

    /* renamed from: e */
    public m1 f141421e;

    /* renamed from: f */
    public a5 f141422f;

    /* renamed from: g */
    public o3 f141423g;

    /* renamed from: h */
    public g3 f141424h;

    /* renamed from: i */
    public boolean f141425i;

    /* renamed from: o */
    public q3 f141428o;

    /* renamed from: p */
    public ScreenActionReceiver f141429p;

    /* renamed from: q */
    public ad4.d f141430q;

    /* renamed from: v */
    public b0 f141435v;

    /* renamed from: m */
    public boolean f141426m = true;

    /* renamed from: n */
    public boolean f141427n = false;

    /* renamed from: r */
    public boolean f141431r = false;

    /* renamed from: s */
    public final boolean f141432s = r83.j.h();

    /* renamed from: t */
    public final ViewTreeObserver.OnGlobalLayoutListener f141433t = new k(this);

    /* renamed from: u */
    public boolean f141434u = false;

    /* renamed from: w */
    public final Runnable f141436w = new l(this);

    /* renamed from: x */
    public boolean f141437x = false;

    /* renamed from: y */
    public boolean f141438y = false;

    /* renamed from: z */
    public boolean f141439z = false;
    public int A = 0;
    public final BroadcastReceiver B = new p(this);
    public final q3 C = new j(this);

    /* loaded from: classes10.dex */
    public class ScreenActionReceiver extends BroadcastReceiver {
        public ScreenActionReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action == null || !action.equals("android.intent.action.SCREEN_OFF")) {
                return;
            }
            m2.j("MicroMsg.MT.MultiTalkMainUI", "receive action screen off", null);
            q3 q3Var = MultiTalkMainUI.this.C;
            q3Var.removeCallbacksAndMessages(null);
            q3Var.sendEmptyMessage(0);
        }
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void B5(String imgPath) {
        o3 o3Var = this.f141423g;
        if (o3Var != null) {
            o3Var.getClass();
            kotlin.jvm.internal.o.g(imgPath, "imgPath");
            Intent intent = new Intent();
            intent.setClassName(o3Var.f287540a, "com.tencent.mm.ui.transmit.MsgRetransmitUI");
            intent.putExtra("Retr_File_Name", imgPath);
            intent.putExtra("Retr_Msg_Type", 0);
            intent.putExtra("Retr_Compress_Type", 1);
            MultiTalkMainUI multiTalkMainUI = o3Var.f287540a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(multiTalkMainUI, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkScreenProjectUILogic", "doSendTOFriend", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            multiTalkMainUI.startActivity((Intent) arrayList.get(0));
            ie0.a.f(multiTalkMainUI, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkScreenProjectUILogic", "doSendTOFriend", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void C() {
        m2.j("MicroMsg.MT.MultiTalkMainUI", "onEnterMultiTalk", null);
        O6();
        e3.ga().J();
        this.f141421e.a();
        if (this.f141432s) {
            this.f141424h.n();
        } else {
            this.f141422f.i(e3.sa().f141370t);
            this.f141422f.j();
        }
    }

    public ViewGroup K6() {
        return (ViewGroup) findViewById(R.id.m7w);
    }

    public void L6() {
        if (this.f141438y || e3.sa().f141370t == null) {
            return;
        }
        this.f141438y = true;
        Intent intent = new Intent();
        intent.putExtra("kintent_talker", e3.sa().f141370t.f67484f);
        intent.putExtra("key_media_type", 2);
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 3);
        oq4.l.v(this, "com.tencent.mm.pluginsdk.ui.tools.FileSelectorUI", intent, 3);
    }

    public boolean M6() {
        o3 o3Var = this.f141423g;
        if (o3Var != null) {
            return o3Var.d();
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void N0() {
        setRequestedOrientation(1);
        m2.j("MicroMsg.ScreenProjectReportHelper", "markClickStopProject", null);
        g0.INSTANCE.B(1538L, 5L, 1L);
        e3.sa().f141358m = false;
        e3.sa().f141359n = false;
        getIntent().removeExtra("enterMainUIScreenProjectOnline");
        getIntent().removeExtra("enterMainUIScreenProjectParams");
        this.f141423g.b();
        e3.sa().Z(1, false);
        if (this.f141432s) {
            this.f141424h.n();
            return;
        }
        this.f141422f.m();
        a5 a5Var = this.f141422f;
        if (a5Var.L) {
            a5Var.H.setVisibility(0);
        }
        View view = this.f141422f.f287290e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "showMiniUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "showMiniUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f141422f.getClass();
        v0 v0VarSa = e3.sa();
        v0VarSa.getClass();
        HashSet hashSet = new HashSet();
        Iterator it = v0VarSa.f141364q.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!w1.s().equals(str)) {
                hashSet.add(str);
            }
        }
        v0VarSa.f141364q.clear();
        v0VarSa.f141364q = hashSet;
        com.tencent.mm.plugin.multitalk.model.z zVar = v0VarSa.C;
        if (zVar != null) {
            zVar.t5();
        }
        this.f141422f.i(e3.sa().f141370t);
        a5 a5Var2 = this.f141422f;
        View view2 = a5Var2.f287299q;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "showGradientView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "showGradientView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = a5Var2.f287295m;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "showGradientView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "showGradientView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f141422f.j();
        if (!e3.sa().y() || this.f141428o == null) {
            return;
        }
        a5 a5Var3 = this.f141422f;
        FrameLayout frameLayout = a5Var3.Q;
        a5Var3.f287292g.k(a5Var3.f287291f, frameLayout, a5Var3.f287289d, a5Var3);
        e3.sa().getClass();
        ((r3) e3.sa().r()).a(true);
    }

    public void N6(int i16) throws ClassNotFoundException {
        Intent intent = new Intent();
        intent.setClassName(this, "com.tencent.mm.plugin.setting.ui.setting.SettingsAboutCamera");
        intent.putExtra("activity_caller_params", 1);
        startActivityForResult(intent, 1);
        this.f141439z = true;
        this.A = i16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void O6() {
        /*
            Method dump skipped, instructions count: 341
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitalk.ui.MultiTalkMainUI.O6():void");
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void Z(boolean z16) {
        if (!e3.sa().y() || this.f141432s) {
            return;
        }
        a5 a5Var = this.f141422f;
        a5Var.getClass();
        ((t0) t0.f344539d).B(new n4(a5Var, z16));
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void b(int i16) {
        m2.j("MicroMsg.MT.MultiTalkMainUI", "onError " + i16, null);
        if (i16 == -1700) {
            if (this.f141432s) {
                this.f141435v.B3(Boolean.FALSE);
                return;
            }
            a5 a5Var = this.f141422f;
            a5Var.getClass();
            m2.j("MicroMsg.MT.MultiTalkTalkingUILogic", "onSwitchVideoDisabled", null);
            a5Var.f287307y.setChecked(false);
            a5Var.v(false);
            e3.sa().Z(1, e3.sa().f141358m);
            u0.a(6);
            i4.INSTANCE.F();
            e3.Ca().getClass();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:199:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0080 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    @Override // com.tencent.mm.plugin.multitalk.model.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b4() {
        /*
            Method dump skipped, instructions count: 590
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitalk.ui.MultiTalkMainUI.b4():void");
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void d5(e4 e4Var, e4 e4Var2) {
        if (e4Var2 != e4.Talking) {
            if (e4Var2 == e4.Starting && this.f141432s) {
                boolean zT = w4.t(a3.f181960a);
                if (c1.f378898a.g(new RepairConfigVoIPMPSimulateCellularNetwork()) == 1) {
                    zT = true;
                }
                if (zT) {
                    Toast toastC = u7.c(a3.f181960a, a3.f181964e.getString(R.string.o12));
                    toastC.setDuration(3000);
                    toastC.show();
                    return;
                }
                return;
            }
            return;
        }
        if (!this.f141432s) {
            a5 a5Var = this.f141422f;
            if (a5Var.V > 0) {
                a5Var.V = System.currentTimeMillis();
                return;
            }
            return;
        }
        if (!nf1.f.sa()) {
            nf1.f.ma();
        }
        b0 b0Var = this.f141435v;
        b0Var.getClass();
        e3.ga().f342963o.getClass();
        int i16 = ((jk.g) ((s0) n0.c(s0.class))).fa().f284104a;
        m2.j("MicroMsg.MT.MultiTalkUIViewModel", "updateIconState: cameraEnable true, audioType " + i16, null);
        b0Var.f141464x.postValue(Boolean.TRUE);
        b0Var.f141449f.postValue(Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void f() {
        a5 a5Var = this.f141422f;
        if (a5Var != null) {
            if (this.f141432s) {
                this.f141424h.p(5);
            } else {
                a5Var.q(5);
            }
        }
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void f0(boolean z16) {
        if (!e3.sa().y() || this.f141432s) {
            return;
        }
        a5 a5Var = this.f141422f;
        a5Var.getClass();
        m2.j("MicroMsg.MT.MultiTalkTalkingUILogic", "onSpeakerStateChange: %s", Boolean.valueOf(z16));
        ((t0) t0.f344539d).B(new o4(a5Var, z16));
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public boolean f4() {
        if (this.f141432s) {
            return Boolean.TRUE.equals(this.f141435v.f141454n.getValue());
        }
        if (this.f141422f != null) {
            return e3.aa().c();
        }
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        g3 g3Var;
        super.finish();
        a5 a5Var = this.f141422f;
        if (a5Var != null) {
            a5Var.X = false;
        }
        if (this.f141432s && (g3Var = this.f141424h) != null) {
            a1 a1VarE = g3Var.e();
            a1VarE.getClass();
            m2.j("MicroMsg.MT.ControlPanelLogic", "disableClick", null);
            a1VarE.f287279u = false;
        }
        v63.d dVar = this.D;
        if (dVar != null) {
            dVar.disable();
            this.D.f379358g = null;
            this.D = null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return !this.f141423g.d() ? 1 : 4;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c3c;
    }

    public void j2(List devices) {
        b0 b0Var = this.f141435v;
        b0Var.getClass();
        kotlin.jvm.internal.o.g(devices, "devices");
        m2.j("MicroMsg.MT.MultiTalkUIViewModel", "onExternalDeviceChanged: " + devices, null);
        b0Var.f141451h.postValue(devices);
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void k2() {
        if (!M6()) {
            m2.j("MicroMsg.MT.MultiTalkMainUI", "onMiniMultiTalk", null);
            MultiTalkActionEvent multiTalkActionEvent = new MultiTalkActionEvent();
            multiTalkActionEvent.f51849g.f212324a = 0;
            multiTalkActionEvent.e();
            if (this.f141432s) {
                this.f141424h.c();
            } else {
                this.f141422f.k(true, false);
            }
            if (e3.sa().f141368s == e4.Inviting) {
                e3.sa().X();
            }
            finish();
        }
        e3.sa().C = null;
        e3.aa().f141314h = null;
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void k3(boolean z16) {
        if (e3.sa().y()) {
            if (!this.f141432s) {
                MultiTalkControlIconLayout multiTalkControlIconLayout = this.f141422f.A;
                if (multiTalkControlIconLayout != null) {
                    multiTalkControlIconLayout.setEnabled(z16);
                    multiTalkControlIconLayout.setIconEnabled(z16);
                    return;
                }
                return;
            }
            b0 b0Var = this.f141435v;
            b0Var.getClass();
            m2.j("MicroMsg.MT.MultiTalkUIViewModel", "setHandsFreeEnable: " + z16, null);
            b0Var.f141463w.postValue(Boolean.valueOf(z16));
        }
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void k4() {
        m2.j("MicroMsg.MT.MultiTalkMainUI", "onVideoGroupMemberChange, SubCoreMultiTalk.getMultiTalkManager().getCurrentVideoUserSet().size(): " + e3.sa().f141364q.size(), null);
        if (e3.sa().y()) {
            HashSet hashSet = e3.sa().f141364q;
            if (hashSet.size() <= 0) {
                v0 v0VarSa = e3.sa();
                v0VarSa.getClass();
                m2.j("MicroMsg.MT.MultiTalkManager", "try to stopNetworkDataSource", null);
                if (v0VarSa.n() != null) {
                    a2 a2VarN = v0VarSa.n();
                    a2VarN.getClass();
                    m2.o("MicroMsg.MTR.MultiTalkRenderLogic", "stopDecodeVideo", new Object[0]);
                    u73.n nVar = a2VarN.f141075b;
                    if (nVar != null) {
                        m2.j("MicroMsg.MTR.MultiTalkEngineOp", "stopDecodeVideo", null);
                        i4.INSTANCE.P(null);
                        nVar.f370777c = false;
                    }
                }
            } else if (hashSet.size() == 1 && hashSet.contains(w1.s())) {
                e3.sa().W();
            } else {
                e3.sa().T();
            }
            if (M6() || this.f141432s) {
                return;
            }
            a5 a5Var = this.f141422f;
            if (a5Var.f287292g.j()) {
                return;
            }
            HashSet hashSet2 = new HashSet(e3.sa().f141364q);
            int i16 = e3.sa().f141355h;
            if (i16 == 1 || i16 == 3) {
                a5Var.l(hashSet2);
            }
            int size = hashSet2.size();
            g0 g0Var = g0.INSTANCE;
            g0Var.idkeyStat(220L, 19L, 1L, false);
            g0Var.idkeyStat(220L, 20L, size, false);
        }
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void m3() {
        m2.j("MicroMsg.MT.MultiTalkMainUI", "onExitMultiTalk", null);
        this.f141431r = true;
        r73.f fVar = e3.sa().f141350J;
        if (fVar != null) {
            fVar.H(false, 1);
        }
        MultiTalkActionEvent multiTalkActionEvent = new MultiTalkActionEvent();
        multiTalkActionEvent.f51849g.f212324a = 0;
        multiTalkActionEvent.e();
        this.f141428o.post(new n(this));
        o3 o3Var = this.f141423g;
        if (o3Var != null) {
            o3Var.b();
        }
        e3.ga().K(null, true);
        e3.sa().C = null;
        e3.aa().f141314h = null;
        e3.sa().X();
        r73.f fVar2 = e3.sa().f141350J;
        if (fVar2 != null) {
            fVar2.F();
        }
        v0 v0VarSa = e3.sa();
        r73.f fVar3 = v0VarSa.f141350J;
        if (fVar3 != null) {
            fVar3.Q();
        }
        ((ArrayDeque) v0VarSa.K.f141243a).clear();
        e3.aa().f();
        e3.ga().Q();
        finish();
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void n1(n2 n2Var, n2 n2Var2) {
        if (n2Var2 == n2._4G) {
            e3.Fa().a(this);
            return;
        }
        if (n2Var2 != n2._3GOr_2G) {
            if (n2Var2 == n2.None) {
                wv0.i.b(this, R.string.wu, null);
            }
        } else {
            l2 l2VarFa = e3.Fa();
            if (l2VarFa.f141235a) {
                return;
            }
            l2VarFa.f141235a = true;
            wv0.i.b(this, R.string.h2k, null);
        }
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void o() {
        a5 a5Var = this.f141422f;
        if (a5Var != null) {
            if (this.f141432s) {
                this.f141424h.o(5);
            } else {
                a5Var.p(5);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        a5 a5Var;
        boolean z16;
        int i18;
        m2.j("MicroMsg.MT.MultiTalkMainUI", "onActivityResult " + i16 + " resultCode " + i17, null);
        super.onActivityResult(i16, i17, intent);
        this.f141437x = false;
        this.f141438y = false;
        if (i17 == -1 && i16 == 1) {
            String stringExtra = intent.getStringExtra("Select_Contact");
            m2.j("MicroMsg.MT.MultiTalkMainUI", "add member " + stringExtra, null);
            ArrayList arrayListP1 = x8.P1(stringExtra.split(","));
            if (arrayListP1 == null) {
                return;
            }
            v0 v0VarSa = e3.sa();
            if (v0VarSa.x()) {
                if (x8.K0(v0VarSa.f141370t.f67482d)) {
                    String str = v0VarSa.f141370t.f67483e;
                }
                m2.j("MicroMsg.MT.MultiTalkManager", "addMemberList: %s, wifigateway:%s, groupid:%s", o2.b(v0VarSa.f141370t), v2protocal.y(), v0VarSa.f141370t.f67484f);
                i4 i4Var = i4.INSTANCE;
                i4Var.Z = new u4() { // from class: com.tencent.mm.plugin.multitalk.model.v0$$b
                    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.u4
                    public final void a(int i19, String str2) {
                        e3.sa().N(this);
                    }
                };
                LinkedList linkedList = new LinkedList();
                ArrayList arrayListA = i4Var.f140822f.a();
                Iterator it = arrayListP1.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    Iterator it5 = arrayListA.iterator();
                    while (it5.hasNext()) {
                        com.tencent.mm.plugin.multitalk.ilinkservice.w wVar = (com.tencent.mm.plugin.multitalk.ilinkservice.w) it5.next();
                        if (str2.equals(wVar.f141041c) && ((i18 = wVar.f141043e) == 1 || i18 == 2 || i18 == 3)) {
                            z16 = true;
                            break;
                        }
                    }
                    z16 = false;
                    if (!z16) {
                        linkedList.add(str2);
                    }
                }
                if (linkedList.size() != 0) {
                    i4Var.H(new s2(i4Var, linkedList));
                }
            }
        }
        if (i16 == 1 && (a5Var = this.f141422f) != null && this.f141439z) {
            this.f141439z = false;
            int i19 = this.A;
            boolean z17 = this.f141432s;
            if (i19 == 1) {
                if (z17) {
                    this.f141424h.o(5);
                    return;
                } else {
                    a5Var.p(5);
                    return;
                }
            }
            if (i19 == 2) {
                if (z17) {
                    this.f141424h.p(5);
                } else {
                    a5Var.q(5);
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        ViewGroup viewGroupK6;
        super.onConfigurationChanged(configuration);
        if (M6()) {
            this.f141423g.e();
            return;
        }
        getWindow().clearFlags(1024);
        getWindow().addFlags(134217728);
        if (!this.f141432s) {
            a5 a5Var = this.f141422f;
            a5Var.getClass();
            if (e3.sa().z()) {
                RecyclerView recyclerView = a5Var.f287291f;
                recyclerView.requestLayout();
                if (recyclerView.getAdapter() != null) {
                    recyclerView.getAdapter().notifyDataSetChanged();
                }
                a5Var.f287293h.requestLayout();
                return;
            }
            return;
        }
        g3 g3Var = this.f141424h;
        g3Var.getClass();
        m2.j("MicroMsg.MT.MultiTalkNewTalkingUILogic", "refreshLayout: ", null);
        MultiTalkMainUI multiTalkMainUI = g3Var.f287392a;
        if (multiTalkMainUI != null && (viewGroupK6 = multiTalkMainUI.K6()) != null) {
            viewGroupK6.requestLayout();
        }
        a1 a1VarE = g3Var.e();
        a1VarE.getClass();
        m2.j("MicroMsg.MT.ControlPanelLogic", "refreshLayout: ", null);
        a1VarE.d().requestLayout();
        a1VarE.c().requestLayout();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f141435v = (b0) d05.z.f207384a.a(this).a(b0.class);
        ((eb0.a) ((fb0.e) n0.c(fb0.e.class))).getClass();
        ((com.tencent.mm.booter.notification.x) ed3.g.f220516a).f(41);
        e3.ga().K(this, false);
        e3.sa().L();
        getWindow().getDecorView().setSystemUiVisibility(1792);
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().setStatusBarColor(0);
        getWindow().setNavigationBarColor(0);
        int intExtra = getIntent().getIntExtra("enterMainUiSource", 0);
        if (intExtra == 1 || intExtra == 2) {
            overridePendingTransition(R.anim.d1, R.anim.p);
        } else {
            overridePendingTransition(R.anim.ef, R.anim.eg);
        }
        hideTitleView();
        getWindow().addFlags(6815872);
        getWindow().addFlags(67108864);
        e3.sa().d(false);
        if (!e3.sa().x()) {
            finish();
            if (intExtra == 2) {
                getIntent().getStringExtra("enterMainUiWxGroupId");
                return;
            }
            return;
        }
        e3.ga().K(this, false);
        this.f141421e = new m1(this);
        this.f141422f = new a5(this);
        this.f141423g = new o3(this);
        this.f141424h = new g3(this);
        com.tencent.mm.plugin.multitalk.model.m2 m2Var = e3.sa().K;
        e4 e4Var = e4.Init;
        while (true) {
            e4 e4Var2 = (e4) ((ArrayDeque) m2Var.f141243a).poll();
            if (e4Var2 == null) {
                break;
            }
            d5(e4Var, e4Var2);
            e4Var = e4Var2;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        registerReceiver(this.B, intentFilter);
        this.f141427n = true;
        this.f141428o = new q3();
        ((g70.f) ((h70.j) n0.c(h70.j.class))).getClass();
        if (!pp4.u.a(this, "android.permission.RECORD_AUDIO", 82, "", "")) {
            m2.j("MicroMsg.MT.MultiTalkMainUI", "has not audio record permission!", null);
        }
        if (eo.h.c(26)) {
            m2.j("MicroMsg.MT.MultiTalkMainUI", "initScreenObserver", null);
            this.f141429p = new ScreenActionReceiver();
            IntentFilter intentFilter2 = new IntentFilter();
            intentFilter2.addAction("android.intent.action.SCREEN_OFF");
            intentFilter2.addAction("android.intent.action.SCREEN_ON");
            a3.f181960a.registerReceiver(this.f141429p, intentFilter2);
        }
        ad4.d dVar = new ad4.d(new wh1.t(this));
        this.f141430q = dVar;
        dVar.x(9, "VOIPFloatBall");
        v63.d dVar2 = new v63.d(this);
        this.D = dVar2;
        dVar2.enable();
        this.D.f379358g = this;
        this.f141434u = false;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        g3 g3Var;
        if (this.f141432s && (g3Var = this.f141424h) != null) {
            g3Var.getClass();
            m2.j("MicroMsg.MT.MultiTalkNewTalkingUILogic", "onDestroy", null);
            MultiTalkAvatarLayout multiTalkAvatarLayoutD = g3Var.d();
            multiTalkAvatarLayoutD.getClass();
            m2.j("MicroMsg.MT.MultiTalkAvatarLayout", "close", null);
            Iterator it = multiTalkAvatarLayoutD.f141554d.entrySet().iterator();
            while (it.hasNext()) {
                ((l83.p) ((Map.Entry) it.next()).getValue()).f296654b.c();
            }
        }
        if (this.f141437x || this.f141438y || this.f141439z) {
            e3.sa().C(false);
        }
        if (this.f141427n) {
            unregisterReceiver(this.B);
        }
        o3 o3Var = this.f141423g;
        if (o3Var != null) {
            boolean z16 = e3.sa().f141367r1;
            m83.p pVar = o3Var.f287541b;
            if (pVar != null) {
                pVar.t(z16);
            }
            m83.i iVar = o3Var.f287542c;
            if (iVar != null) {
                iVar.t(z16);
            }
        }
        e3.ga().K(null, false);
        q3 q3Var = this.C;
        q3Var.removeCallbacksAndMessages(null);
        q3Var.sendEmptyMessage(1);
        if (eo.h.c(26)) {
            m2.j("MicroMsg.MT.MultiTalkMainUI", "unInitScreenObserver", null);
            ScreenActionReceiver screenActionReceiver = this.f141429p;
            if (screenActionReceiver != null) {
                try {
                    a3.f181960a.unregisterReceiver(screenActionReceiver);
                } catch (Exception e16) {
                    m2.j("MicroMsg.MT.MultiTalkMainUI", "unregisterBatteryChange err:%s", e16.getMessage());
                }
                this.f141429p = null;
            }
        }
        K6().getViewTreeObserver().removeOnGlobalLayoutListener(this.f141433t);
        super.onDestroy();
        ad4.d dVar = this.f141430q;
        if (dVar != null) {
            dVar.r2();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        boolean z16 = false;
        if (keyEvent.getKeyCode() == 4) {
            if (M6()) {
                o3 o3Var = this.f141423g;
                m83.p pVar = o3Var.f287541b;
                if (pVar != null) {
                    pVar.o();
                }
                m83.i iVar = o3Var.f287542c;
                if (iVar != null) {
                    iVar.o();
                }
            } else {
                a5 a5Var = this.f141422f;
                com.tencent.mm.plugin.multitalk.model.j jVar = a5Var.f287292g;
                if (jVar != null && jVar.j()) {
                    a5Var.m();
                    a5Var.H.e();
                    jVar.f();
                    z16 = true;
                }
                if (!z16) {
                    e1.j(this, R.string.h1r, R.string.h0y, R.string.ib, R.string.sg, new m(this), null);
                }
            }
            return true;
        }
        e4 e4Var = e3.sa().f141368s;
        if (e4Var == e4.Inviting) {
            if (i16 == 25 || i16 == 24) {
                e3.sa().X();
                this.f141426m = false;
                return true;
            }
        } else if (e4Var == e4.Creating || e4Var == e4.Starting) {
            int iFa = ((tl3.u) ((tl3.j) n0.c(tl3.j.class))).fa();
            if (i16 == 25) {
                bv4.m mVarC = n0.c(nf1.f.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                mf1.h jVar2 = ((nf1.f) mVarC).f310834e;
                if (jVar2 == null) {
                    jVar2 = new mf1.j();
                    bv4.m mVarC2 = n0.c(nf1.f.class);
                    kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                    ((nf1.f) mVarC2).f310834e = jVar2;
                    bv4.m mVarC3 = n0.c(nf1.f.class);
                    kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                    ((nf1.f) mVarC3).f310836g[0] = "music";
                }
                sn.a.a(jVar2.c(), iFa, -1, 5);
                return true;
            }
            if (i16 == 24) {
                bv4.m mVarC4 = n0.c(nf1.f.class);
                kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
                mf1.h jVar3 = ((nf1.f) mVarC4).f310834e;
                if (jVar3 == null) {
                    jVar3 = new mf1.j();
                    bv4.m mVarC5 = n0.c(nf1.f.class);
                    kotlin.jvm.internal.o.f(mVarC5, "getService(...)");
                    ((nf1.f) mVarC5).f310834e = jVar3;
                    bv4.m mVarC6 = n0.c(nf1.f.class);
                    kotlin.jvm.internal.o.f(mVarC6, "getService(...)");
                    ((nf1.f) mVarC6).f310836g[0] = "music";
                }
                sn.a.a(jVar3.c(), iFa, 1, 5);
                return true;
            }
        } else {
            if (i16 == 25) {
                if (e3.sa().f141350J != null) {
                    ((jk.g) ((s0) n0.c(s0.class))).sb();
                }
                return true;
            }
            if (i16 == 24) {
                if (e3.sa().f141350J != null) {
                    ((jk.g) ((s0) n0.c(s0.class))).vb();
                }
                return true;
            }
        }
        return super.onKeyDown(i16, keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0059  */
    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onNewIntent(android.content.Intent r12) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitalk.ui.MultiTalkMainUI.onNewIntent(android.content.Intent):void");
    }

    @Override // f50.j
    public void onOrientationChange(int i16) {
        if (!M6()) {
            this.f141422f.b(i16);
            return;
        }
        o3 o3Var = this.f141423g;
        o3Var.getClass();
        n3 n3Var = o3.f287539e;
        if (n3Var.a(this) != o3Var.f287543d) {
            o3Var.e();
            if (n3Var.a(this) == 90 || n3Var.a(this) == 270) {
                u0.f141342h++;
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        ad4.d dVar;
        e3.sa().W();
        super.onPause();
        KeyguardManager keyguardManager = (KeyguardManager) a3.f181960a.getSystemService("keyguard");
        PowerManager powerManager = (PowerManager) a3.f181960a.getSystemService("power");
        boolean z16 = (hasWindowFocus() || !keyguardManager.inKeyguardRestrictedInputMode()) && powerManager.isScreenOn();
        this.f141425i = z16;
        m2.j("MicroMsg.MT.MultiTalkMainUI", "onPause, screenOn: %b", Boolean.valueOf(z16));
        if (e3.sa().y() && !this.f141432s) {
            this.f141422f.getClass();
        }
        if (this.f141438y || this.f141437x || this.f141439z || M6()) {
            if (M6() && (dVar = this.f141430q) != null && !this.f141439z) {
                ((i0) ((e0) n0.c(e0.class))).da().T(true);
                BallInfo ballInfo = dVar.f87720d;
                ballInfo.M.f87677m = 4;
                zh1.x xVar = dVar.f87724h;
                if (xVar != null) {
                    xVar.i(ballInfo);
                }
            }
            h0.a(true, true, true);
        } else {
            ad4.d dVar2 = this.f141430q;
            if (dVar2 != null) {
                dVar2.F1();
                h0.b();
            }
        }
        if (M6()) {
            ad4.c cVar = ad4.b.f2556a;
            cVar.getClass();
            m2.j("MicroMsg.VoipFloatBallHelper", "updateHideWhenAppBackground %b", Boolean.TRUE);
            BallInfo ballInfo2 = cVar.f87720d;
            if (ballInfo2 != null) {
                ballInfo2.P = true;
                cVar.G0();
                return;
            }
            return;
        }
        ad4.c cVar2 = ad4.b.f2556a;
        cVar2.getClass();
        m2.j("MicroMsg.VoipFloatBallHelper", "updateHideWhenAppBackground %b", Boolean.FALSE);
        BallInfo ballInfo3 = cVar2.f87720d;
        if (ballInfo3 != null) {
            ballInfo3.P = false;
            cVar2.G0();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (strArr == null || strArr.length == 0 || iArr == null || iArr.length == 0) {
            m2.e("MicroMsg.MT.MultiTalkMainUI", "[multitalk]onRequestPermissionsResult %d data is invalid", Integer.valueOf(i16));
            return;
        }
        int i17 = iArr[0];
        Thread.currentThread().getId();
        if (i16 == 22) {
            if (iArr[0] == 0) {
                return;
            }
            e1.B(this, getString(R.string.hh8), getString(R.string.hht), getString(R.string.g6z), getString(R.string.sg), false, new s(this), new i(this));
        } else if (i16 == 82 && iArr[0] != 0) {
            e1.B(this, getString(R.string.hhn), getString(R.string.hht), getString(R.string.g6z), getString(R.string.sg), false, new q(this), new r(this));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() throws JSONException {
        m2.j("MicroMsg.MT.MultiTalkMainUI", "onResume", null);
        super.onResume();
        this.f141431r = false;
        e3.sa().f141367r1 = false;
        e3.sa().C = this;
        e3.aa().f141314h = this;
        e3.ga().J();
        K6().getViewTreeObserver().addOnGlobalLayoutListener(this.f141433t);
        k2 k2VarO = e3.sa().o();
        ArrayList arrayList = k2VarO.f141228c;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                k2VarO.d((String) it.next());
            }
        }
        O6();
        ad4.d dVar = this.f141430q;
        if (dVar != null && !this.f141439z) {
            dVar.s2();
            h0.a(true, false, true);
        }
        x0 x0Var = (x0) n0.c(x0.class);
        if (x0Var != null) {
            b1 b1Var = (b1) x0Var;
            b1Var.da();
            b1Var.aa();
        }
        zh1.x xVarDa = ((i0) ((e0) n0.c(e0.class))).da();
        if (xVarDa != null) {
            BallInfo ballInfo = new BallInfo(6, "MusicFloatBall", null);
            ballInfo.f87636f = 2;
            xVarDa.P(ballInfo);
        }
        if (e3.sa().y()) {
            this.f141428o.postDelayed(this.f141436w, 2000L);
        }
        boolean zM6 = M6();
        boolean z16 = this.f141432s;
        if (zM6) {
            e3.sa().a0(101);
            e3.sa().f141358m = true;
            e3.sa().f141359n = false;
        } else {
            boolean booleanExtra = getIntent().getBooleanExtra("enterMainUIScreenProjectOnline", false);
            Bundle bundleExtra = getIntent().getBundleExtra("enterMainUIScreenProjectParams");
            if (booleanExtra && bundleExtra != null) {
                this.f141423g.c(2);
                o3 o3Var = this.f141423g;
                o3Var.getClass();
                e3.sa().f141360o = bundleExtra;
                m83.p pVar = o3Var.f287541b;
                if (pVar != null) {
                    pVar.x(bundleExtra, -1);
                }
                if (!this.f141423g.d()) {
                    this.f141421e.a();
                    if (z16) {
                        this.f141424h.n();
                        return;
                    } else {
                        this.f141422f.i(e3.sa().f141370t);
                        this.f141422f.j();
                        return;
                    }
                }
                if (z16) {
                    this.f141424h.b();
                    this.f141424h.c();
                } else {
                    this.f141422f.c();
                    this.f141421e.a();
                    this.f141422f.H.setVisibility(4);
                    this.f141422f.f(true);
                    this.f141422f.e();
                    this.f141422f.h();
                }
                this.f141438y = false;
                setRequestedOrientation(4);
                return;
            }
        }
        int iOrdinal = e3.sa().f141368s.ordinal();
        if (iOrdinal == 1) {
            this.f141422f.e();
            if (z16) {
                this.f141424h.c();
            }
            this.f141421e.b(e3.sa().f141370t);
            if (w4.q(this)) {
                e3.Fa().a(this);
            } else if (w4.o(this) || w4.p(this)) {
                l2 l2VarFa = e3.Fa();
                if (!l2VarFa.f141235a) {
                    l2VarFa.f141235a = true;
                    wv0.i.b(this, R.string.h2k, null);
                }
            }
            if (this.f141426m) {
                e3.sa().U(false);
            }
        } else if (iOrdinal == 2 || iOrdinal == 3) {
            this.f141421e.a();
            if (z16) {
                this.f141424h.n();
            } else {
                this.f141422f.i(e3.sa().f141370t);
            }
            if (w4.q(this)) {
                e3.Fa().a(this);
            } else if (w4.o(this) || w4.p(this)) {
                l2 l2VarFa2 = e3.Fa();
                if (!l2VarFa2.f141235a) {
                    l2VarFa2.f141235a = true;
                    wv0.i.b(this, R.string.h2k, null);
                }
            }
            e3.sa().U(true);
        } else if (iOrdinal == 4) {
            if (this.f141423g.d()) {
                this.f141421e.a();
                if (z16) {
                    this.f141424h.c();
                } else {
                    this.f141422f.f(true);
                    this.f141422f.e();
                }
            } else {
                this.f141421e.a();
                if (z16) {
                    this.f141424h.n();
                } else {
                    this.f141422f.i(e3.sa().f141370t);
                    this.f141422f.j();
                }
            }
        }
        e3.sa().I();
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        if (M6() && this.f141425i) {
            e3.sa().a0(102);
            e3.sa().f141358m = false;
            e3.sa().f141359n = true;
            e3.sa().Z(1, true);
        }
        if (!this.f141437x && !this.f141438y && !this.f141439z && this.f141425i && !this.f141431r && !this.f141434u) {
            e3.sa().C(false);
        }
        super.onStop();
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void s0(int i16, int i17) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        MultitalkFrameView multitalkFrameView;
        if (e3.sa().y()) {
            if (!this.f141432s) {
                a5 a5Var = this.f141422f;
                boolean zG = o2.g(i17);
                MultiTalkControlIconLayout multiTalkControlIconLayout = a5Var.f287307y;
                com.tencent.mm.plugin.multitalk.model.j jVar = a5Var.f287292g;
                if (!zG) {
                    if (o2.g(i16)) {
                        multiTalkControlIconLayout.setChecked(false);
                        jVar.l(w1.s(), 0);
                        View view = a5Var.f287305w;
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(8);
                        Collections.reverse(arrayList);
                        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "onVideoStateChange", "(II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(view, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "onVideoStateChange", "(II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    a5Var.v(false);
                } else if (o2.g(i17) && !o2.g(i16)) {
                    multiTalkControlIconLayout.setChecked(true);
                    jVar.l(w1.s(), 1);
                    View view2 = a5Var.f287305w;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "onVideoStateChange", "(II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "onVideoStateChange", "(II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    a5Var.x();
                }
                HashSet hashSet = new HashSet(e3.sa().f141364q);
                if (i17 == 1 || i17 == 3) {
                    if (i17 == 1 || i17 == 3) {
                        if (!(i16 == 1 || i16 == 3)) {
                            a5Var.l(hashSet);
                        }
                    }
                } else {
                    if (i16 == 1 || i16 == 3) {
                        jVar.getClass();
                        k83.d dVar = jVar.f141207i;
                        if (dVar != null && (copyOnWriteArrayList = dVar.f287332e) != null) {
                            Iterator it = copyOnWriteArrayList.iterator();
                            while (it.hasNext()) {
                                String usrName = ((s73.c) it.next()).f353541a.f67488d;
                                kotlin.jvm.internal.o.f(usrName, "usrName");
                                k83.j jVarG = jVar.g(usrName);
                                if (jVarG != null && (multitalkFrameView = jVarG.f287450d) != null) {
                                    if (!((multitalkFrameView.getF141535m() == null || kotlin.jvm.internal.o.b(w1.s(), multitalkFrameView.getF141535m())) ? false : true)) {
                                        multitalkFrameView = null;
                                    }
                                    if (multitalkFrameView != null) {
                                        if (hashSet.contains(multitalkFrameView.getF141535m())) {
                                            if (multitalkFrameView.status == c5.f287326d) {
                                                jVar.l(multitalkFrameView.getF141535m(), 1);
                                            }
                                        } else {
                                            jVar.l(multitalkFrameView.getF141535m(), 0);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            O6();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(q73.d.class);
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void t2(String path) {
        o3 o3Var = this.f141423g;
        if (o3Var != null) {
            o3Var.getClass();
            kotlin.jvm.internal.o.g(path, "path");
            DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
            boolean zK0 = x8.K0(path);
            d4 d4Var = doFavoriteEvent.f51437g;
            if (zK0) {
                m2.s("MicroMsg.MultiTalkScreenProjectUILogic", "fill favorite event fail, event is null or image path is empty", null);
                d4Var.f212568l = R.string.cac;
            } else {
                m2.j("MicroMsg.MultiTalkScreenProjectUILogic", "do fill event info(fav simple image), path %s sourceType %d", path, 2);
                tl0 tl0Var = new tl0();
                bm0 bm0Var = new bm0();
                zk0 zk0Var = new zk0();
                zk0Var.k0(2);
                zk0Var.V = path;
                StringBuilder sb6 = new StringBuilder();
                sb6.append(zk0Var);
                sb6.append('2');
                sb6.append(System.currentTimeMillis());
                byte[] bytes = sb6.toString().getBytes(wk5.c.f393260a);
                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                zk0Var.h0(rj.k.g(bytes));
                FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
                ba baVar = favoriteOperationEvent.f51591g;
                baVar.f212390a = 27;
                baVar.f212395f = zk0Var;
                favoriteOperationEvent.e();
                String str = favoriteOperationEvent.f51592h.f212475d;
                com.tencent.mm.sdk.platformtools.x.u(path, 150, 150, Bitmap.CompressFormat.JPEG, 90, str, true);
                zk0Var.W = str;
                bm0Var.e(w1.s());
                bm0Var.j(w1.s());
                bm0Var.g(2);
                bm0Var.c(System.currentTimeMillis());
                tl0Var.o(bm0Var);
                tl0Var.f410838f.add(zk0Var);
                d4Var.f212560d = zk0Var.f416077d;
                d4Var.f212557a = tl0Var;
                d4Var.f212559c = 2;
            }
            d4Var.f212565i = o3Var.f287540a;
            d4Var.f212569m = 6;
            doFavoriteEvent.e();
        }
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void t5() {
        O6();
        int iOrdinal = e3.sa().f141368s.ordinal();
        if (iOrdinal == 1) {
            e3.sa().b();
            this.f141421e.b(e3.sa().f141370t);
        } else if (iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4) {
            e3.sa().b();
            if (this.f141432s) {
                return;
            }
            this.f141422f.i(e3.sa().f141370t);
        }
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void w4() {
        m2.e("MicroMsg.MT.MultiTalkMainUI", "onCameraError", null);
        com.tencent.mm.ui.widget.dialog.g0 g0VarB = wv0.i.b(this, R.string.kcm, new o(this));
        if (!g0VarB.isShowing()) {
            g0VarB.show();
        }
        e3.sa().Z(1, e3.sa().f141358m);
    }
}
