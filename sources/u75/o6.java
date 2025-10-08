package u75;

import ad4.b;
import android.app.Activity;
import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.util.SparseArray;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import bv4.n0;
import com.tencent.mapsdk.internal.rv;
import com.tencent.matrix.lifecycle.owners.ProcessUIResumedStateOwner;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.uitl.AccUtil;
import com.tencent.mm.autogen.mmdata.rpt.ILinkVoIPReportLogicStruct;
import com.tencent.mm.plugin.voip.model.g2;
import com.tencent.mm.plugin.voip.ui.VideoActivity;
import com.tencent.mm.plugin.voip.widget.VoipNewForegroundService;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.repairer.config.ilink_voip.RepairerConfigVoIPMPSystemAuthEnable;
import com.tencent.mm.repairer.config.ilink_voip.RepairerConfigVoIPTrafficSavingEnable;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.voipmp.LifeCycledFrameLayout;
import com.tencent.mm.voipmp.VoIPMPFlutterPlugin$screenStateReceiver$1;
import com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature;
import com.tencent.pigeon.voipmp.ILinkVoIPAudioFlutterFeature;
import com.tencent.pigeon.voipmp.ILinkVoIPAudioPlatformFeature;
import com.tencent.pigeon.voipmp.ILinkVoIPDeviceAPI;
import com.tencent.pigeon.voipmp.ILinkVoIPFlutterFeature;
import com.tencent.pigeon.voipmp.ILinkVoIPRenderFlutterFeature;
import com.tencent.pigeon.voipmp.ILinkVoIPRenderPlatformFeature;
import com.tencent.pigeon.voipmp.ShutdownCode;
import com.tencent.pigeon.voipmp.TalkInfo;
import com.tencent.pigeon.voipmp.TalkState;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import de4.g;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.view.TextureRegistry;
import j85.h;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import n80.n;
import nt0.g9;
import org.json.JSONException;
import org.json.JSONObject;
import tq4.lf;
import u75.a6;
import u75.m4;
import u75.o6;
import u75.t2;
import u75.y5;
import yc4.v;
import z75.s;

/* loaded from: classes13.dex */
public final class o6 implements FlutterPlugin, ILInkVoIPPlatformFeature, ActivityAware {
    public final boolean D;
    public final s0 E;
    public final int F;
    public c4 G;
    public final ho4.f H;
    public boolean I;

    /* renamed from: J */
    public z75.s f371090J;
    public final com.tencent.mm.plugin.voip.model.g2 K;
    public kotlinx.coroutines.x0 L;
    public final q5 M;
    public final VoIPMPFlutterPlugin$screenStateReceiver$1 N;
    public ILinkVoIPRenderFlutterFeature P;
    public TextureRegistry Q;

    /* renamed from: d */
    public Activity f371091d;

    /* renamed from: e */
    public WeakReference f371092e;

    /* renamed from: f */
    public ILinkVoIPFlutterFeature f371093f;

    /* renamed from: o */
    public boolean f371099o;

    /* renamed from: q */
    public z75.w f371101q;

    /* renamed from: r */
    public boolean f371102r;

    /* renamed from: s */
    public ho4.j0 f371103s;

    /* renamed from: u */
    public de5.c f371105u;

    /* renamed from: w */
    public boolean f371107w;

    /* renamed from: g */
    public final LinkedList f371094g = new LinkedList();

    /* renamed from: h */
    public final w75.h f371095h = new w75.h();

    /* renamed from: i */
    public final oh5.g f371096i = oh5.h.a(n6.f371066d);

    /* renamed from: m */
    public final x75.j f371097m = new x75.j(x75.i.f421356a);

    /* renamed from: n */
    public final u0 f371098n = new u0();

    /* renamed from: p */
    public WeakReference f371100p = new WeakReference(null);

    /* renamed from: t */
    public de4.g f371104t = de4.g.RINGING_CALLER;

    /* renamed from: v */
    public TalkState f371106v = TalkState.CALLEND;

    /* renamed from: x */
    public final int f371108x = 85;

    /* renamed from: y */
    public final int f371109y = 86;

    /* renamed from: z */
    public final int f371110z = 87;
    public final int A = 91;
    public final int B = 96;
    public final int C = 119;

    /* JADX WARN: Type inference failed for: r0v27, types: [com.tencent.mm.voipmp.VoIPMPFlutterPlugin$screenStateReceiver$1] */
    public o6() {
        this.D = 1 == ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_starttimecount_flag, 0);
        com.tencent.mm.sdk.platformtools.m2.j("voipmp.systemauth", "VoIPMPSystemAuthNativeServiceAndroid launchOnAccountInitialized ...", null);
        com.tencent.mm.plugin.voipmp.platform.p0.f167284a = z75.l0.f442617a;
        com.tencent.mm.plugin.voipmp.platform.k0.f167280a = z75.m0.f442622a;
        com.tencent.mm.plugin.voipmp.platform.i0 i0Var = s85.i2.f353904a;
        m4 service = d();
        kotlin.jvm.internal.o.g(service, "service");
        s85.i2.f353906c = service;
        t4 t4Var = new t4(this);
        this.E = t4Var;
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_ilink_voipmp_hwdec_lock, 0);
        this.F = iSa;
        c4 c4Var = new c4(a85.s.f1624a, t4Var, z75.u.f442664a.c(), new a85.k(iSa, ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_voip_ilink_usesafequit, 0), ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_voip_ilink_renderhandlerclose, 0)));
        m4 m4VarD = d();
        m4VarD.getClass();
        m4VarD.f371052b = c4Var;
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_voipmp_check_camera_failed_restart_enable, false)) {
            c4Var.f370885g = new s5(this);
        }
        f85.e.f227374a = new t5(this);
        f85.e.f227375b = u5.f371212d;
        this.G = c4Var;
        this.H = new n5(this);
        this.f371090J = new z75.s(c4Var);
        this.K = new com.tencent.mm.plugin.voip.model.g2();
        this.L = kotlinx.coroutines.y0.b();
        js4.d.g();
        this.M = new q5();
        this.N = new BroadcastReceiver() { // from class: com.tencent.mm.voipmp.VoIPMPFlutterPlugin$screenStateReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                o.g(intent, "intent");
                String action = intent.getAction();
                if (action != null) {
                    int iHashCode = action.hashCode();
                    o6 o6Var = this.f200407a;
                    if (iHashCode != -2128145023) {
                        if (iHashCode == -1454123155 && action.equals("android.intent.action.SCREEN_ON")) {
                            o6Var.c(y5.f371272d);
                            return;
                        }
                    } else if (action.equals("android.intent.action.SCREEN_OFF")) {
                        o6Var.c(a6.f370851d);
                        return;
                    }
                }
                m2.j("MicroMsg.VoIPMPFlutterPlugin", "onReceive: " + intent.getAction(), null);
            }
        };
    }

    public final void a(int i16) {
        int iG = v55.c1.f378898a.g(new RepairerConfigVoIPTrafficSavingEnable());
        boolean zNa = false;
        if (iG != -1) {
            if (iG != 1) {
                zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_ilink_voip_traffic_saving_enable, false);
            } else {
                zNa = true;
            }
        }
        if (!zNa) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "Traffic saving is disable", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "Traffic saving is enable, changeFloatingWindowStatus: " + i16, null);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(4);
        byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN).clear();
        byteBufferAllocateDirect.putShort((short) i16);
        com.tencent.mm.plugin.voipmp.platform.f0.f167272b.C(this.C, byteBufferAllocateDirect, byteBufferAllocateDirect.capacity());
    }

    public final void b(boolean z16) {
        if (this.f371091d == null) {
            return;
        }
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ga(this.f371091d, z16 ? new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"} : new String[]{"android.permission.RECORD_AUDIO"}, 19, "", "");
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public void bindSelfMid(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "bindSelfMid: " + j16, null);
        z75.s sVar = this.f371090J;
        int i16 = (int) j16;
        sVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPCameraHelper", "bindMid() called with: mid = " + i16 + ", oldMid = " + sVar.f442649h, null);
        sVar.f442649h = i16;
        if (sVar.f442650i != null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ILinkVoIPCameraHelper", "bindMid: run block", null);
            kotlinx.coroutines.l.d(sVar.f442646e, null, null, new z75.j(sVar, null), 3, null);
        }
    }

    public final void c(di5.l scope) {
        kotlin.jvm.internal.o.g(scope, "scope");
        ILinkVoIPFlutterFeature iLinkVoIPFlutterFeature = this.f371093f;
        LinkedList linkedList = this.f371094g;
        if (iLinkVoIPFlutterFeature == null) {
            linkedList.offer(scope);
            return;
        }
        while (!linkedList.isEmpty()) {
            di5.l lVar = (di5.l) linkedList.poll();
            if (lVar != null) {
                lVar.invoke(iLinkVoIPFlutterFeature);
            }
        }
        scope.invoke(iLinkVoIPFlutterFeature);
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public boolean cameraOn() {
        return this.f371090J.b();
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public boolean canEnterSmallView(boolean z16) {
        if (this.f371107w) {
            return false;
        }
        if (((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            return true;
        }
        this.f371107w = true;
        h70.i iVar = (h70.i) bv4.n0.c(h70.i.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        ((g70.f) iVar).Fa(context, 9, context.getString(R.string.kbt), new q4(this, z16), po4.a.a());
        return false;
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public boolean checkILinkNewInComingSupport(String caller, boolean z16) {
        kotlin.jvm.internal.o.g(caller, "caller");
        t2 t2Var = t2.f371180d;
        z75.u uVar = z75.u.f442664a;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (!uVar.a(context, caller)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ILinkVoIPLauncher", "createNew: freq or balck list blocked", null);
            return false;
        }
        boolean zYa = ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(com.tencent.mm.sdk.platformtools.a3.f181960a);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPLauncher", "floatWindowPermissionCheck: " + zYa, null);
        if (!zYa) {
            return false;
        }
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        ((g70.f) jVar).getClass();
        if (!pp4.u.d(context2, "android.permission.RECORD_AUDIO", true)) {
            return false;
        }
        if (!z16) {
            return true;
        }
        h70.j jVar2 = (h70.j) bv4.n0.c(h70.j.class);
        Context context3 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        ((g70.f) jVar2).getClass();
        return pp4.u.d(context3, "android.permission.CAMERA", true);
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public boolean checkVirtualBackgroundState() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "checkVirtualBackgroundState: enable " + this.f371099o, null);
        return this.f371099o;
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public void closeCamera() {
        z75.s sVar = this.f371090J;
        sVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPCameraHelper", "stopCamera: ", null);
        sVar.f442653o = false;
        rd4.a aVar = sVar.f442648g;
        if (aVar != null) {
            aVar.e();
        }
    }

    public final m4 d() {
        return (m4) this.f371096i.getValue();
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public void dismissFloatCard() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "dismissFloatCard: ", null);
        t2 t2Var = t2.f371180d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPLauncher", "dismissFloatCard: ", null);
        bd4.z0.c(t2.f371183g, false, false, false, 7, null);
    }

    public final void e(BinaryMessenger binaryMessenger, String str, int i16) {
        Charset charsetForName = Charset.forName(rv.f32703b);
        kotlin.jvm.internal.o.d(charsetForName);
        byte[] bytes = "resize".getBytes(charsetForName);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        byte[] bytes2 = str.getBytes(charsetForName);
        kotlin.jvm.internal.o.f(bytes2, "getBytes(...)");
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bytes2.length + 13 + 4);
        byteBufferAllocateDirect.put((byte) 7).put((byte) bytes.length).put(bytes).put((byte) 12).put((byte) 2).put((byte) 7).put((byte) bytes2.length).put(bytes2).put((byte) 3);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        byteBufferAllocateDirect.putInt(i16);
        binaryMessenger.send(BasicMessageChannel.CHANNEL_BUFFERS_CHANNEL, byteBufferAllocateDirect);
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public void endRing(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "endRing: " + z16, null);
        this.K.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipRingtoneLogic", "endRing() called with: speakerOn = " + z16, null);
        Bundle bundle = new Bundle();
        bundle.putString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "end");
        bundle.putInt("streamType", nf1.f.f310832h.g(((jk.g) ((jt.s0) bv4.n0.c(jt.s0.class))).Ca()));
        ((tl3.u) ((tl3.j) bv4.n0.c(tl3.j.class))).ma(tl3.i.ILINK_VOIP, bundle);
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public void exchangeCamera(di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        z75.s sVar = this.f371090J;
        r4 r4Var = new r4(callback);
        sVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPCameraHelper", "exchangeCamera: ", null);
        kotlinx.coroutines.l.d(sVar.f442646e, null, null, new z75.k(sVar, r4Var, null), 3, null);
    }

    public final void f(boolean z16) {
        if (js4.d.b() && js4.d.g()) {
            x75.j jVar = this.f371097m;
            jVar.getClass();
            n85.c.f309425a.i("MicroMsg.ILinkVoIPAudioApiImpl", "switchAudioPlayerMute " + z16, new Object[0]);
            jVar.f389613f = z16;
            k85.c cVar = jVar.f389609b;
            if (cVar != null) {
                ((x75.c) cVar).f421347d = z16;
            }
            this.K.getClass();
            if (js4.d.b() && js4.d.g()) {
                ((tl3.u) ((tl3.j) bv4.n0.c(tl3.j.class))).sa(z16);
            }
        }
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public void getRingtoneInfo(String username, di5.l callback) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(callback, "callback");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "getRingtoneInfo: ".concat(username), null);
        kotlinx.coroutines.l.d(this.L, null, null, new s4(this, username, callback, null), 3, null);
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public void hideInComingFloatCard(boolean z16, long j16) {
        t2 t2Var = t2.f371180d;
        j85.f fVar = t2.f371184h;
        if (fVar != null) {
            fVar.A((int) j16);
        }
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public void hideRingtoneDialog() {
        com.tencent.mm.plugin.voip.model.g2 g2Var = this.K;
        com.tencent.mm.ui.widget.dialog.o3 o3Var = g2Var.f166485e;
        if (o3Var != null) {
            o3Var.z();
        }
        g2Var.f166485e = null;
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public void insertMsg(String toUser, boolean z16, long j16, long j17, long j18, long j19, long j26) {
        String string;
        kotlin.jvm.internal.o.g(toUser, "toUser");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "insertMsg() called with: toUser = " + toUser + ", caller = " + z16 + ", roomType = " + j16 + ", timeInSec = " + j17 + ", inviteId = " + j18 + ", roomId = " + j19 + ", msgType = " + j26, null);
        SparseArray sparseArray = z75.i.f442604a;
        int i16 = (int) j16;
        int i17 = (int) j17;
        z75.h hVar = (z75.h) z75.i.f442604a.get((int) j26);
        if (hVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ILinkVoIPBubbleHelper", "insertMsg: can not get msgInfo for type " + j26, null);
            return;
        }
        if (i16 > 2) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ILinkVoIPBubbleHelper", "insertMsg: unknown room type", null);
            return;
        }
        boolean z17 = i16 == 1;
        i8 i8Var = new i8();
        i8Var.h1(g9.o(toUser));
        i8Var.setType(50);
        i8Var.g1(z17 ? "voip_content_video" : "voip_content_voice");
        i8Var.G1(toUser);
        i8Var.p1(z16 ? 1 : 0);
        i8Var.C1(hVar.f442602d ? 3 : 6);
        if (hVar.f442603e && i17 > 0) {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i17 / 60), Integer.valueOf(i17 % 60)}, 2));
            kotlin.jvm.internal.o.f(str, "format(...)");
            string = context.getString(hVar.f442600b, str);
        } else {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(hVar.f442601c);
        }
        i8Var.r3(string);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPBubbleHelper", "innerInsertMsg: insert msg result " + com.tencent.mm.plugin.voip.model.j0.f166632a.l(new com.tencent.mm.plugin.voip.model.k0(j19, 0L, j18, toUser, z17, z16), i8Var), null);
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public void insertVoipDetailMsg(String caller, String userList, boolean z16, long j16, long j17) {
        kotlin.jvm.internal.o.g(caller, "caller");
        kotlin.jvm.internal.o.g(userList, "userList");
        SparseArray sparseArray = z75.i.f442604a;
        com.tencent.mm.plugin.voip.model.c2.c(caller, userList, z16, j16);
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public void insertVoipRecallTip(String caller, boolean z16, ShutdownCode reason) {
        String string;
        kotlin.jvm.internal.o.g(caller, "caller");
        kotlin.jvm.internal.o.g(reason, "reason");
        int i16 = p4.f371122b[reason.ordinal()];
        if (i16 == 1) {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ka6);
            kotlin.jvm.internal.o.f(string, "getString(...)");
        } else if (i16 == 2) {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ka8);
            kotlin.jvm.internal.o.f(string, "getString(...)");
        } else if (i16 == 3) {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ka7);
            kotlin.jvm.internal.o.f(string, "getString(...)");
        } else if (i16 != 4) {
            string = "";
        } else {
            if (!eo.h.c(34)) {
                return;
            }
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.n2t);
            kotlin.jvm.internal.o.f(string, "getString(...)");
        }
        com.tencent.mm.plugin.voip.model.c2.b(caller, string, z16, 0L, reason.ordinal() + 1);
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public boolean isAccessibleModeOn() {
        return AccUtil.INSTANCE.isTouchExplorationEnable();
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public boolean isScreenInteractive() {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        Object systemService = context.getSystemService("keyguard");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
        Object systemService2 = context.getSystemService("power");
        kotlin.jvm.internal.o.e(systemService2, "null cannot be cast to non-null type android.os.PowerManager");
        PowerManager powerManager = (PowerManager) systemService2;
        boolean zIsKeyguardLocked = ((KeyguardManager) systemService).isKeyguardLocked();
        Activity activity = this.f371091d;
        if (activity != null) {
            activity.hasWindowFocus();
        }
        if (zIsKeyguardLocked) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "isKeyguardLocked in ilink " + this.f371091d, null);
            return false;
        }
        if (powerManager.isInteractive()) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "isInteractive in ilink " + this.f371091d, null);
        return false;
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public boolean isWeVisionPluginSupported() {
        return um0.n.f374270d.f() > ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_virtual_background_gpu_rating, 40) && um0.i.f374260a.d("GL_OES_EGL_image_external_essl3");
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public void launchContactPage(List inTalkingUsers) {
        kotlin.jvm.internal.o.g(inTalkingUsers, "inTalkingUsers");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "before add member is " + inTalkingUsers, null);
        Activity activity = this.f371091d;
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ((FragmentActivity) activity).getActivityResultRegistry().e("MicroMsg.VoIPMPFlutterPlugin", new r85.a(), new w4(inTalkingUsers, this)).a(inTalkingUsers, null);
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public void launchFloatCardOrPage(long j16, boolean z16, long j17, long j18, String toUser) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(toUser, "toUser");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "launchFloatCardOrPage() called with: videoCall = " + z16 + ", roomKey = " + j17 + ", roomId = " + j18 + ", toUser = " + toUser + ",isMultitalk= false", null);
        if (z16) {
            bindSelfMid(j16);
        }
        j85.h hVar = j85.h.f278564a;
        hVar.c();
        ((kb0.m) ((n80.n) bv4.n0.c(n80.n.class))).ma(String.valueOf(j18), j16 == 0 ? 1 : 2, z16 ? 1 : 2, 2);
        t2 t2Var = t2.f371180d;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        int i16 = (int) j16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPLauncher", "launchFloatCardOrPage() called with: context = " + context + ", videoCall = " + z16 + ", roomKey = " + j17 + ", roomId = " + j18 + ", toUser = " + toUser, null);
        t2.f371189p = z16;
        t2.f371190q = false;
        t2.f371192s = i16 == 0;
        t2.f371193t = toUser;
        if (hVar.a()) {
            com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.ILinkVoIPLauncher", "launchNotify", new Object[0]);
            t2Var.cg(context, toUser, z16, false, new f2(context, toUser, z16));
            ((kb0.m) ((n80.n) bv4.n0.c(n80.n.class))).sa(String.valueOf(j18), 3, 2);
            return;
        }
        if (!t2Var.r(context) || !t2Var.o(context, z16)) {
            t2.u(t2Var, context, false, false, false, 14, null);
            return;
        }
        ((kb0.m) ((n80.n) bv4.n0.c(n80.n.class))).sa(String.valueOf(j18), 2, 2);
        int i17 = (int) j18;
        j85.e eVar = t2.f371183g;
        eVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPFloatCardManager", "showCallingCard() called with: context = " + context + ", selfMid = " + i16 + ", videoCall = " + z16 + ", roomKey = " + j17 + ", roomId = " + i17 + ", toUser = " + toUser + ", quickShow = false, cardType = 1", null);
        eVar.f14636x = false;
        eVar.f14662r = 1;
        eVar.f14638z = z16;
        eVar.E = i16;
        eVar.x(context, new Intent(), j17, i17, eVar.f14638z, toUser, false, 1);
        t2Var.w(toUser, z16, i16 == 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00c1  */
    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void launchInComingFloatCard(long r19, boolean r21, long r22, java.lang.String r24, java.util.List r25) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u75.o6.launchInComingFloatCard(long, boolean, long, java.lang.String, java.util.List):void");
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public void launchMTFloatCardOrPage(long j16, boolean z16, long j17, long j18, String toUser, List participant) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(toUser, "toUser");
        kotlin.jvm.internal.o.g(participant, "participant");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "launchMTFloatCardOrPage() called with: videoCall = " + z16 + ", roomKey = " + j17 + ", roomId = " + j18 + ", toUser = " + toUser + ",isMultitalk= true", null);
        j85.h hVar = j85.h.f278564a;
        hVar.c();
        if (z16) {
            bindSelfMid(j16);
        }
        t2 t2Var = t2.f371180d;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        int i16 = (int) j16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPLauncher", "launchMTFloatCardOrPage() called with: context = " + context + ", videoCall = " + z16 + ", roomKey = " + j17 + ", roomId = " + j18 + ", toUser = " + toUser, null);
        t2.f371189p = z16;
        t2.f371190q = true;
        t2.f371192s = i16 == 0;
        t2.f371193t = toUser;
        if (hVar.a()) {
            com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.ILinkVoIPLauncher", "launchNotify", new Object[0]);
            t2Var.cg(context, toUser, z16, true, new f2(context, toUser, z16));
            return;
        }
        if (!t2Var.r(context) || !t2Var.o(context, z16)) {
            t2.u(t2Var, context, false, true, false, 10, null);
            return;
        }
        int i17 = (int) j18;
        j85.e eVar = t2.f371183g;
        eVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPFloatCardManager", "showMTCallingCard() called with: context = " + context + ", selfMid = " + i16 + ", videoCall = " + z16 + ", roomKey = " + j17 + ", roomId = " + i17 + ", toUser = " + toUser + ", quickShow = true, cardType = 1", null);
        eVar.f14636x = false;
        eVar.f14662r = 1;
        eVar.f14638z = false;
        eVar.E = i16;
        eVar.A = true;
        t2.f371190q = true;
        eVar.H = participant;
        eVar.x(context, new Intent(), j17, i17, false, toUser, true, 1);
        t2Var.w(toUser, z16, i16 == 0);
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public void launchNewPage(boolean z16) {
        j85.h.f278564a.c();
        t2 t2Var = t2.f371180d;
        j85.f fVar = t2.f371184h;
        if (!(fVar != null ? fVar.y() : false)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VoIPMPFlutterPlugin", "no allow to launch new page", null);
            return;
        }
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        t2.u(t2Var, context, false, z16, true, 2, null);
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public void launchPage(boolean z16) {
        j85.h.f278564a.c();
        t2 t2Var = t2.f371180d;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        t2.u(t2Var, context, false, z16, false, 10, null);
        if (z16) {
            return;
        }
        a(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void launchService(java.lang.String r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u75.o6.launchService(java.lang.String, boolean):void");
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public void launchSmallWindow(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "launchSmallWindow: videoCall " + z16, null);
        t2 t2Var = t2.f371180d;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        t2Var.v(context, z16);
        if (z16) {
            a(1);
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        Object obj;
        androidx.lifecycle.o lifecycle;
        kotlin.jvm.internal.o.g(binding, "binding");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "onAttachedToActivity: " + binding.getActivity(), null);
        this.f371091d = binding.getActivity();
        Activity activity = this.f371091d;
        if (activity instanceof VideoActivity) {
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.voip.ui.VideoActivity");
            obj = (VideoActivity) activity;
        } else {
            WeakReference weakReference = this.f371092e;
            obj = weakReference != null ? (Activity) weakReference.get() : null;
        }
        this.f371092e = new WeakReference(obj);
        this.f371098n.f371202a = binding.getActivity();
        binding.getActivity().getWindow().addFlags(6815872);
        binding.getActivity().setRequestedOrientation(7);
        Window window = binding.getActivity().getWindow();
        if (Build.VERSION.SDK_INT >= 30) {
            g4.i2.a(window, false);
        } else {
            g4.h2.a(window, false);
        }
        ComponentCallbacks2 componentCallbacks2 = this.f371091d;
        androidx.lifecycle.y yVar = componentCallbacks2 instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) componentCallbacks2 : null;
        if (yVar != null && (lifecycle = yVar.getLifecycle()) != null) {
            lifecycle.a(new androidx.lifecycle.x() { // from class: com.tencent.mm.voipmp.VoIPMPFlutterPlugin$onAttachedToActivity$1

                /* renamed from: d, reason: collision with root package name */
                public boolean f200405d;

                @l0(m.ON_CREATE)
                public final void onCreate() {
                    this.f200405d = true;
                    ((kb0.m) ((n) n0.c(n.class))).sa(String.valueOf(v.fa().m()), 2, 1);
                }

                @l0(m.ON_DESTROY)
                public final void onDestroy() {
                    this.f200405d = false;
                }

                @l0(m.ON_PAUSE)
                public final void onPause() {
                    b.f2556a.F1();
                }

                @l0(m.ON_RESUME)
                public final void onResume() {
                    Activity activity2;
                    g gVar;
                    m2.j("MicroMsg.VoIPMPFlutterPlugin", "onResume", null);
                    h.f278564a.c();
                    boolean z16 = true;
                    h.f278566c = true;
                    s sVar = this.f200406e.f371090J;
                    m2.j("MicroMsg.ILinkVoIPCameraHelper", "markActivityResume: needDelayOpen " + sVar.f442653o, null);
                    if (sVar.f442653o) {
                        m2.s("MicroMsg.ILinkVoIPCameraHelper", "markActivityResume: delay open cam", null);
                        sVar.c(true);
                        sVar.f442653o = false;
                    }
                    t2 t2Var = t2.f371180d;
                    if (t2.f371186m != null) {
                        o6 o6Var = this.f200406e;
                        Activity activity3 = o6Var.f371091d;
                        if (activity3 != null) {
                            t2.u(t2Var, activity3, false, false, false, 14, null);
                            o6Var.a(0);
                        }
                    } else if (this.f200405d && (activity2 = this.f200406e.f371091d) != null) {
                        t2.u(t2Var, activity2, false, false, false, 12, null);
                    }
                    t2Var.q();
                    o6 o6Var2 = this.f200406e;
                    g2 g2Var = o6Var2.K;
                    if (g2Var.f166484d || (gVar = o6Var2.f371104t) == g.CALLING_CALLEE || gVar == g.CALLING_CALLER) {
                        return;
                    }
                    String username = t2.f371193t;
                    boolean z17 = t2.f371189p;
                    boolean z18 = t2.f371192s;
                    long j16 = h.f278568e;
                    m4 m4VarD = o6Var2.d();
                    boolean z19 = t2.f371189p;
                    boolean z26 = t2.f371192s;
                    int i16 = m4VarD.f371053c;
                    boolean z27 = i16 != -1 ? i16 == 1 : !(!z19 && z26);
                    o.g(username, "username");
                    m2.o("MicroMsg.VoipRingtoneLogic", "startRing() called with: username = ".concat(username), new Object[0]);
                    String str = g2Var.f166481a;
                    if (str != null && str.length() != 0) {
                        z16 = false;
                    }
                    if (z16) {
                        g2Var.f166481a = username;
                        g2Var.f166482b = z17;
                        g2Var.f166483c = z18;
                    }
                    g2Var.b(g2Var.f166481a, g2Var.f166482b, g2Var.f166483c, j16, z27);
                }
            });
        }
        if (v55.c1.f378898a.g(new RepairerConfigVoIPMPSystemAuthEnable()) != 1) {
            if (!((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_voipmp_systemauth_enable, false)) {
                Activity activity2 = binding.getActivity();
                kotlin.jvm.internal.o.f(activity2, "getActivity(...)");
                binding.addRequestPermissionsResultListener(new c5(activity2));
                b(t2.f371189p);
                return;
            }
        }
        com.tencent.mm.plugin.voipmp.platform.e.f167270b.a(de4.x.VoIPMPSystemAuthRequestTypeMicrophone, new k5(t2.f371189p, binding, this));
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "onAttachedToEngine: ", null);
        BinaryMessenger binaryMessenger = p06.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        e(binaryMessenger, "dev.flutter.pigeon.ILinkVoIPFlutterFeature.receiveNotify", 20);
        e(binaryMessenger, "dev.flutter.pigeon.ILinkVoIPFlutterFeature.createNew", 20);
        ILInkVoIPPlatformFeature.Companion companion = ILInkVoIPPlatformFeature.INSTANCE;
        BinaryMessenger binaryMessenger2 = p06.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger2, "getBinaryMessenger(...)");
        ILInkVoIPPlatformFeature.Companion.setUp$default(companion, binaryMessenger2, this, null, 4, null);
        this.Q = p06.getTextureRegistry();
        ILinkVoIPDeviceAPI.Companion companion2 = ILinkVoIPDeviceAPI.INSTANCE;
        BinaryMessenger binaryMessenger3 = p06.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger3, "getBinaryMessenger(...)");
        ILinkVoIPDeviceAPI.Companion.setUp$default(companion2, binaryMessenger3, this.f371098n, null, 4, null);
        BinaryMessenger binaryMessenger4 = p06.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger4, "getBinaryMessenger(...)");
        this.P = new ILinkVoIPRenderFlutterFeature(binaryMessenger4, null, 2, null);
        x75.j jVar = this.f371097m;
        ILinkVoIPAudioPlatformFeature.Companion companion3 = ILinkVoIPAudioPlatformFeature.INSTANCE;
        BinaryMessenger binaryMessenger5 = p06.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger5, "getBinaryMessenger(...)");
        ILinkVoIPAudioPlatformFeature.Companion.setUp$default(companion3, binaryMessenger5, jVar, null, 4, null);
        BinaryMessenger binaryMessenger6 = p06.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger6, "getBinaryMessenger(...)");
        ILinkVoIPAudioFlutterFeature iLinkVoIPAudioFlutterFeature = new ILinkVoIPAudioFlutterFeature(binaryMessenger6, null, 2, null);
        jVar.getClass();
        n85.c.f309425a.i("MicroMsg.ILinkVoIPAudioApiImpl", "bindFlutterFeature", new Object[0]);
        jVar.f389611d = iLinkVoIPAudioFlutterFeature;
        w75.h hVar = this.f371095h;
        ILinkVoIPRenderPlatformFeature.Companion companion4 = ILinkVoIPRenderPlatformFeature.INSTANCE;
        BinaryMessenger binaryMessenger7 = p06.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger7, "getBinaryMessenger(...)");
        ILinkVoIPRenderPlatformFeature.Companion.setUp$default(companion4, binaryMessenger7, hVar, null, 4, null);
        BinaryMessenger binaryMessenger8 = p06.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger8, "getBinaryMessenger(...)");
        ILinkVoIPRenderFlutterFeature iLinkVoIPRenderFlutterFeature = new ILinkVoIPRenderFlutterFeature(binaryMessenger8, null, 2, null);
        hVar.getClass();
        n85.c.f309425a.i("MicroMsg.ILinkVoIPRenderApiImpl", "bindFlutterFeature " + iLinkVoIPRenderFlutterFeature, new Object[0]);
        ILinkVoIPRenderFlutterFeature iLinkVoIPRenderFlutterFeature2 = this.P;
        kotlin.jvm.internal.o.d(iLinkVoIPRenderFlutterFeature2);
        TextureRegistry textureRegistry = p06.getTextureRegistry();
        kotlin.jvm.internal.o.f(textureRegistry, "getTextureRegistry(...)");
        hVar.a(new r0(iLinkVoIPRenderFlutterFeature2, textureRegistry, this.G));
        x75.k kVar = d().f371054d;
        kVar.getClass();
        ((jk.g) ((jt.s0) bv4.n0.c(jt.s0.class))).aa(kVar.f421358a);
        m4 m4VarD = d();
        m4VarD.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMP.CoreV1", "In networkRequestViaCellular", null);
        if (eo.h.c(21)) {
            Object systemService = com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("connectivity");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            NetworkRequest.Builder builder = new NetworkRequest.Builder();
            builder.addTransportType(0);
            builder.addCapability(12);
            NetworkRequest networkRequestBuild = builder.build();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMP.CoreV1", "NetworkRequest toString: " + networkRequestBuild + " hashCode: " + networkRequestBuild.hashCode(), null);
            try {
                connectivityManager.requestNetwork(networkRequestBuild, new l4(m4VarD));
            } catch (Exception unused) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMP.CoreV1", "missing the appropriate permissions", null);
            }
        }
        BinaryMessenger binaryMessenger9 = p06.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger9, "getBinaryMessenger(...)");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "engineInitOK: " + binaryMessenger9, null);
        if (this.f371093f == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "engineInitOK: real init", null);
            ILinkVoIPFlutterFeature iLinkVoIPFlutterFeature = new ILinkVoIPFlutterFeature(binaryMessenger9, null, 2, null);
            while (true) {
                LinkedList linkedList = this.f371094g;
                if (!(!linkedList.isEmpty())) {
                    break;
                }
                di5.l lVar = (di5.l) linkedList.poll();
                if (lVar != null) {
                    lVar.invoke(iLinkVoIPFlutterFeature);
                }
            }
            this.f371093f = iLinkVoIPFlutterFeature;
            this.f371090J.a(iLinkVoIPFlutterFeature);
        }
        rg0.j1.n().a(this.M);
        ha0.e eVar = (ha0.e) bv4.n0.c(ha0.e.class);
        m5 m5Var = new m5(this);
        ((hv4.k) eVar).getClass();
        hv4.k.f265361p = m5Var;
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public void onClickRingtoneButton(String username, boolean z16) {
        kotlin.jvm.internal.o.g(username, "username");
        this.K.a(this.f371091d, username, new o5(z16));
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "onDetachedFromActivity: ", null);
        this.f371091d = null;
        this.f371098n.f371202a = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "onDetachedFromActivityForConfigChanges: ", null);
        this.f371091d = null;
        this.f371098n.f371202a = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p06) throws IOException {
        kotlin.jvm.internal.o.g(p06, "p0");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "onDetachedFromEngine: ", null);
        this.f371098n.f371203b.a();
        x75.k kVar = d().f371054d;
        kVar.f421359b.a();
        bv4.m mVarC = bv4.n0.c(jt.s0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        jt.s0.kg((jt.s0) mVarC, 0, null, 2, null);
        ((jk.g) ((jt.s0) bv4.n0.c(jt.s0.class))).cb(kVar.f421358a);
        ((jk.g) ((jt.s0) bv4.n0.c(jt.s0.class))).release();
        rg0.j1.n().d(this.M);
        this.f371090J.a(null);
        com.tencent.mm.plugin.voip.model.g2 g2Var = this.K;
        com.tencent.mm.ui.widget.dialog.o3 o3Var = g2Var.f166485e;
        if (o3Var != null) {
            o3Var.z();
        }
        g2Var.f166485e = null;
        if (g2Var.f166481a.length() > 0) {
            tl3.b0.f365481a.h(g2Var.f166483c, g2Var.f166481a, g2Var.f166486f, false);
        }
        this.f371093f = null;
        this.G.e();
        d().w0();
        this.I = true;
        kotlinx.coroutines.y0.e(this.L, null, 1, null);
        this.L = kotlinx.coroutines.y0.b();
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        Object obj = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "onReattachedToActivityForConfigChanges: " + p06.getActivity(), null);
        this.f371091d = p06.getActivity();
        Activity activity = this.f371091d;
        if (activity instanceof VideoActivity) {
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.voip.ui.VideoActivity");
            obj = (VideoActivity) activity;
        } else {
            WeakReference weakReference = this.f371092e;
            if (weakReference != null) {
                obj = (Activity) weakReference.get();
            }
        }
        this.f371092e = new WeakReference(obj);
        this.f371098n.f371202a = p06.getActivity();
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public void onRoomReady() {
        r5 r5Var = r5.f371155d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPHelper", "sendDeviceInfoMsg: ", null);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        byteBufferAllocate.order(byteOrder).putInt(lf.f366626g);
        de4.c cVar = new de4.c();
        cVar.f210635d = 8;
        boolean[] zArr = cVar.f210637f;
        zArr[1] = true;
        cVar.f210636e = com.tencent.mm.protobuf.g.b(byteBufferAllocate.array());
        zArr[2] = true;
        z75.u.g(r5Var, cVar);
        String strM = vn.w0.m();
        de4.c cVar2 = new de4.c();
        cVar2.f210635d = 9;
        boolean[] zArr2 = cVar2.f210637f;
        zArr2[1] = true;
        byte[] bytes = strM.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        cVar2.f210636e = com.tencent.mm.protobuf.g.b(bytes);
        zArr2[2] = true;
        z75.u.g(r5Var, cVar2);
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
        byteBufferAllocate2.order(byteOrder).putInt(1);
        de4.c cVar3 = new de4.c();
        cVar3.f210635d = 29;
        boolean[] zArr3 = cVar3.f210637f;
        zArr3[1] = true;
        cVar3.f210636e = com.tencent.mm.protobuf.g.b(byteBufferAllocate2.array());
        zArr3[2] = true;
        z75.u.g(r5Var, cVar3);
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public void pauseCamera(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "pauseCamera() called with: pause = " + z16, null);
        if (!cameraOn() && !z16) {
            t2 t2Var = t2.f371180d;
            b(t2.f371189p);
            z75.s.e(this.f371090J, false, 1, null);
        }
        c4 c4Var = this.G;
        c4Var.getClass();
        n85.c.f309425a.i("MicroMsg.MVR.ILinkVoIPRenderLogic", "pauseCam: new value " + z16, new Object[0]);
        c4Var.f370890l = z16;
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public void pauseRing() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "pauseRing: ", null);
        StringBuilder sb6 = new StringBuilder("pauseRing: ringing ");
        com.tencent.mm.plugin.voip.model.g2 g2Var = this.K;
        sb6.append(g2Var.f166484d);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipRingtoneLogic", sb6.toString(), null);
        if (g2Var.f166484d) {
            ((tl3.u) ((tl3.j) bv4.n0.c(tl3.j.class))).ga();
        }
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public void releaseVideoResource() throws IOException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "release render res", null);
        closeCamera();
        d().f371052b = null;
        this.G.e();
        this.I = true;
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public void resumeRing() {
        fm3.v vVarDa;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "resumeRing: ", null);
        StringBuilder sb6 = new StringBuilder("resumeRing: ringing ");
        com.tencent.mm.plugin.voip.model.g2 g2Var = this.K;
        sb6.append(g2Var.f166484d);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipRingtoneLogic", sb6.toString(), null);
        if (g2Var.f166484d && (vVarDa = ((tl3.u) ((tl3.j) bv4.n0.c(tl3.j.class))).da()) != null) {
            vVarDa.d(cm3.b.f25259g);
        }
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public void setVirtualBackground(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "setVirtualBackground() called with: vbon = " + z16, null);
        this.f371099o = z16;
        o85.b bVar = (o85.b) this.f371100p.get();
        if (bVar != null) {
            bVar.e(this.f371099o);
        }
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public void showFinishCallFloatCard(String callerUsername) {
        kotlin.jvm.internal.o.g(callerUsername, "callerUsername");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "showFinishCallFloatCard() called with: callerUsername = ".concat(callerUsername), null);
        t2 t2Var = t2.f371180d;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (t2Var.r(context)) {
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new b6(callerUsername, null), 3, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VoIPMPFlutterPlugin", "showFinishCallFloatCard: no float card permission", null);
        }
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public void showNotFriend(boolean z16) {
        int i16 = z16 ? R.string.lfi : R.string.lhu;
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(com.tencent.mm.sdk.platformtools.a3.f181960a);
        r1Var.g(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(i16));
        r1Var.n(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.lo7));
        r1Var.r();
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public void showTalkingUnSafe(String str) {
        if (str == null) {
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(com.tencent.mm.sdk.platformtools.a3.f181960a);
            r1Var.g(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.lo8));
            r1Var.n(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.lo7));
            r1Var.r();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "unsafe talking, need verification ".concat(str), null);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("showShare", false);
        intent.putExtra("show_bottom", false);
        intent.putExtra("needRedirect", false);
        intent.putExtra("neverGetA8Key", true);
        intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
        intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
        oq4.l.j(com.tencent.mm.sdk.platformtools.a3.f181960a, "webview", ".ui.tools.WebViewUI", intent, null);
        tw4.f.g(com.tencent.mm.sdk.platformtools.a3.f181960a);
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public void shutdownEngine() throws IllegalAccessException, IllegalArgumentException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "shutdownEngine: ", null);
        t2 t2Var = t2.f371180d;
        if (t2.f371194u) {
            ((z75.d0) bv4.n0.c(z75.d0.class)).getClass();
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_flutter_ilink_forbid_destroy_while_init_android, false)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPLauncher", "destroyAllEngine:failed while current is init ", null);
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPLauncher", "destroyAllEngine: ", null);
        t2Var.q();
        j85.f fVar = t2.f371184h;
        if (fVar != null) {
            fVar.A((int) 0);
        }
        o6 o6Var = t2.f371185i;
        if (o6Var != null) {
            o6Var.stopRing();
        }
        o6 o6Var2 = t2.f371185i;
        if (o6Var2 != null) {
            o6Var2.endRing(true);
        }
        kotlinx.coroutines.l.d(t2.f371188o, null, null, new w1(t2.f371181e, t2Var, null), 3, null);
        t2.f371181e = null;
        t2.f371185i = null;
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public void startCamera() {
        z75.s.e(this.f371090J, false, 1, null);
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public void startRender() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "start render ", null);
        c4 c4Var = new c4(a85.s.f1624a, this.E, z75.u.f442664a.c(), new a85.k(this.F, 0, 0, 6, null));
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_voipmp_check_camera_failed_restart_enable, false)) {
            c4Var.f370885g = new c6(this);
        }
        m4 m4VarD = d();
        m4VarD.getClass();
        m4VarD.f371052b = c4Var;
        di5.a aVar = f85.e.f227374a;
        f85.e.f227374a = new d6(this);
        f85.e.f227375b = e6.f370938d;
        this.G = c4Var;
        ILinkVoIPRenderFlutterFeature iLinkVoIPRenderFlutterFeature = this.P;
        kotlin.jvm.internal.o.d(iLinkVoIPRenderFlutterFeature);
        TextureRegistry textureRegistry = this.Q;
        kotlin.jvm.internal.o.d(textureRegistry);
        this.f371095h.a(new r0(iLinkVoIPRenderFlutterFeature, textureRegistry, this.G));
        z75.s sVar = new z75.s(this.G);
        this.f371090J = sVar;
        sVar.a(this.f371093f);
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public void startRing(String username, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(username, "username");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "startRing() called with: username = " + username + ", videoCall = " + z16 + ", outCall = " + z17, null);
        if (d().y0() && !z17) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "use bluetooth quick connect, block ring", null);
            return;
        }
        if (!nd4.b0.f310388e) {
            com.tencent.mm.plugin.voip.model.g2 g2Var = this.K;
            long j16 = j85.h.f278568e;
            int i16 = d().f371053c;
            g2Var.b(username, z16, z17, j16, i16 != -1 ? i16 == 1 : !(!z16 && z17));
            return;
        }
        com.tencent.mm.plugin.voip.model.g2 g2Var2 = this.K;
        g2Var2.getClass();
        g2Var2.f166481a = username;
        g2Var2.f166482b = z16;
        g2Var2.f166483c = z17;
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public void stopRing() throws IllegalAccessException, IllegalArgumentException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "stopRing: ", null);
        fd4.e.f227951a.a();
        com.tencent.mm.plugin.voip.model.g2 g2Var = this.K;
        g2Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipRingtoneLogic", "stopRing", null);
        if (g2Var.f166484d && g2Var.f166483c) {
            ul3.a aVarAa = ((tl3.u) ((tl3.j) bv4.n0.c(tl3.j.class))).aa();
            String str = g2Var.f166481a;
            String str2 = aVarAa.f374038e;
            String str3 = (str2 == null || kotlin.jvm.internal.o.b(str2, "0")) ? aVarAa.f374037d : aVarAa.f374038e;
            kotlin.jvm.internal.o.d(str3);
            tl3.b0.g(str, str3);
        }
        Bundle bundle = new Bundle();
        bundle.putString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "close");
        ((tl3.u) ((tl3.j) bv4.n0.c(tl3.j.class))).ma(tl3.i.ILINK_VOIP, bundle);
        g2Var.f166484d = false;
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public void updateMultitalkMode(long j16) throws Resources.NotFoundException {
        t2 t2Var = t2.f371180d;
        int i16 = (int) j16;
        t2.f371190q = i16 == 2;
        if (i16 == 2) {
            if (ad4.b.f2556a.B1()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPLauncher", "updateMultitalkhSmallWindow", null);
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                kotlinx.coroutines.l.d(t2.f371188o, null, null, new s2(new LifeCycledFrameLayout(context, null, 2, null), null), 3, null);
            }
            if (t2.f371189p || !this.I) {
                z75.s sVar = this.f371090J;
                sVar.getClass();
                if (!ProcessUIResumedStateOwner.INSTANCE.isForeground()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPCameraHelper", "startCamera: not in foreground, delay open cam", null);
                    sVar.f442653o = true;
                    return;
                } else {
                    if (sVar.b()) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ILinkVoIPCameraHelper", "current camera on and exchange resolution", null);
                        kotlinx.coroutines.l.d(sVar.f442646e, null, null, new z75.p(sVar, null), 3, null);
                        return;
                    }
                    return;
                }
            }
            c4 c4Var = new c4(a85.s.f1624a, this.E, z75.u.f442664a.c(), new a85.k(this.F, 0, 0, 6, null));
            m4 m4VarD = d();
            m4VarD.getClass();
            m4VarD.f371052b = c4Var;
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_voipmp_check_camera_failed_restart_enable, false)) {
                c4Var.f370885g = new h6(this);
            }
            f85.e.f227374a = new i6(this);
            f85.e.f227375b = j6.f371025d;
            this.G = c4Var;
            w75.h hVar = this.f371095h;
            ILinkVoIPRenderFlutterFeature iLinkVoIPRenderFlutterFeature = this.P;
            kotlin.jvm.internal.o.d(iLinkVoIPRenderFlutterFeature);
            TextureRegistry textureRegistry = this.Q;
            kotlin.jvm.internal.o.d(textureRegistry);
            hVar.a(new r0(iLinkVoIPRenderFlutterFeature, textureRegistry, this.G));
            z75.s sVar2 = new z75.s(this.G);
            this.f371090J = sVar2;
            sVar2.a(this.f371093f);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "update mode to 1v1", null);
        }
        LifeCycledFrameLayout lifeCycledFrameLayout = t2.f371186m;
        if (!(lifeCycledFrameLayout != null) || lifeCycledFrameLayout == null) {
            return;
        }
        ad4.c cVar = ad4.b.f2556a;
        cVar.i2(lifeCycledFrameLayout);
        cVar.g2(i16 > 0 ? 4 : 8, i16 == 2, lifeCycledFrameLayout, 2L);
    }

    @Override // com.tencent.pigeon.voipmp.ILInkVoIPPlatformFeature
    public void updateTalkingState(TalkInfo talkInfo) throws JSONException, IOException {
        Activity activity;
        Activity activity2;
        Object objM311constructorimpl;
        kotlin.jvm.internal.o.g(talkInfo, "talkInfo");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "updateTalkingState: " + talkInfo.getTalkState(), null);
        int i16 = p4.f371121a[talkInfo.getTalkState().ordinal()];
        if (i16 == 1) {
            this.f371104t = de4.g.RINGING_CALLER;
            this.f371106v = TalkState.INVITING;
            z75.c.f442578a.a(talkInfo.getRoomType() == 0, talkInfo.getTalker(), new k6(this));
            ho4.j0 j0Var = this.f371103s;
            if (j0Var != null) {
                ((ho4.k0) bv4.n0.c(ho4.k0.class)).nh(j0Var);
            }
            ho4.j0 j0VarIg = ((ho4.k0) bv4.n0.c(ho4.k0.class)).ig(ho4.q.f263808c, this.H);
            this.f371103s = j0VarIg;
            if (j0VarIg != null && ((io4.e) j0VarIg).f271784c) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "requestAudioFocus: gain focus", null);
                f(false);
                return;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "requestAudioFocus: not gain focus", null);
                f(true);
                return;
            }
        }
        if (i16 == 2) {
            this.f371104t = de4.g.RINGING_CALLEE;
            this.f371106v = TalkState.INVITED;
            z75.c.f442578a.a(talkInfo.getRoomType() == 0 && !t2.f371190q, talkInfo.getTalker(), new l6(this));
            ho4.j0 j0Var2 = this.f371103s;
            if (j0Var2 != null) {
                ((ho4.k0) bv4.n0.c(ho4.k0.class)).nh(j0Var2);
            }
            ho4.j0 j0VarIg2 = ((ho4.k0) bv4.n0.c(ho4.k0.class)).ig(ho4.q.f263808c, this.H);
            this.f371103s = j0VarIg2;
            if (j0VarIg2 != null && ((io4.e) j0VarIg2).f271784c) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "requestAudioFocus: gain focus", null);
                f(false);
                return;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "requestAudioFocus: not gain focus", null);
                f(true);
                return;
            }
        }
        de4.g gVar = de4.g.CALLING_CALLER;
        if (i16 == 3) {
            this.f371104t = gVar;
            this.f371106v = TalkState.TALKING;
            t2 t2Var = t2.f371180d;
            t2.f371189p = talkInfo.getRoomType() == 0;
            if (talkInfo.getRoomType() != 0 && !t2.f371190q) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VoIPMPFlutterPlugin", "updateTalkingState: audio room, release render res", null);
                releaseVideoResource();
                this.I = true;
            }
            j85.h.f278564a.c();
            x8.L1(com.tencent.mm.sdk.platformtools.a3.f181960a, true);
            z75.w wVar = this.f371101q;
            if (wVar != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPReportHelper", "release: ", null);
                ((nd4.i) wVar.f442673c.getValue()).d();
            }
            z75.w wVar2 = new z75.w(talkInfo.getRoomId(), (int) talkInfo.getRoomType());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPReportHelper", "startMonitor: ", null);
            ((nd4.i) wVar2.f442673c.getValue()).c();
            wVar2.f442675e = System.currentTimeMillis();
            z75.s sVar = this.f371090J;
            sVar.getClass();
            sVar.f442654p = wVar2;
            this.f371101q = wVar2;
            if (!this.D || ((s95.o) bv4.n0.c(s95.o.class)).E8()) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "startTimeCount", null);
            de5.c cVar = this.f371105u;
            if (cVar != null) {
                cVar.cancel(false);
            }
            nd4.d.b();
            this.f371105u = ((rd5.t0) rd5.t0.f344539d).d(new g6(this), 1000L, 3000L);
            return;
        }
        if (i16 != 4) {
            return;
        }
        this.f371104t = gVar;
        this.f371106v = TalkState.CALLEND;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "unregisterScreenBroadcastReceiver: ", null);
        if (this.f371102r) {
            this.f371102r = false;
            com.tencent.mm.sdk.platformtools.a3.f181960a.unregisterReceiver(this.N);
        }
        j85.h hVar = j85.h.f278564a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPNotificationHelper", "cancelNotify: ", null);
        ((com.tencent.mm.booter.notification.x) ed3.g.f220516a).f(41);
        j85.h.f278569f.dead();
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.ILinkVoIPNotificationHelper", "unbindService: isBindVoIPForegroundService " + j85.h.f278565b, new Object[0]);
        if (eo.h.c(26)) {
            j85.h.f278567d = null;
            j85.h.f278566c = false;
            try {
                Result.Companion companion = Result.INSTANCE;
                com.tencent.mm.sdk.platformtools.a3.f181960a.stopService(new Intent(com.tencent.mm.sdk.platformtools.a3.f181960a, (Class<?>) VoipNewForegroundService.class));
                objM311constructorimpl = Result.m311constructorimpl(Boolean.FALSE);
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
            if (thM314exceptionOrNullimpl != null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ILinkVoIPNotificationHelper", "unbindService: unbind error ", thM314exceptionOrNullimpl);
                objM311constructorimpl = Boolean.TRUE;
            }
            j85.h.f278565b = ((Boolean) objM311constructorimpl).booleanValue();
        }
        releaseVideoResource();
        t2.f371180d.p(true);
        if (talkInfo.getOtherParams().equals("undefined")) {
            j85.f fVar = t2.f371184h;
            if (fVar != null) {
                fVar.A((int) 0);
            }
            WeakReference weakReference = this.f371092e;
            if ((weakReference == null || (activity2 = (Activity) weakReference.get()) == null || activity2.isFinishing()) ? false : true) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "videoActivity has not finished, do finish!", null);
                WeakReference weakReference2 = this.f371092e;
                if (weakReference2 != null && (activity = (Activity) weakReference2.get()) != null) {
                    activity.finish();
                }
            }
            h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
            WeakReference weakReference3 = this.f371092e;
            if (!((g70.f) jVar).ya(weakReference3 != null ? (Activity) weakReference3.get() : null)) {
                kotlinx.coroutines.l.d(this.L, null, null, new m6(null), 3, null);
            }
            this.f371092e = null;
        }
        z75.w wVar3 = this.f371101q;
        if (wVar3 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPReportHelper", "report: ", null);
            nd4.e eVarB = ((nd4.i) wVar3.f442673c.getValue()).b();
            ILinkVoIPReportLogicStruct iLinkVoIPReportLogicStruct = wVar3.f442674d;
            iLinkVoIPReportLogicStruct.f55625j = wVar3.f442671a;
            iLinkVoIPReportLogicStruct.f55619d = (int) ((System.currentTimeMillis() - wVar3.f442675e) / 1000);
            iLinkVoIPReportLogicStruct.f55620e = wVar3.f442672b;
            iLinkVoIPReportLogicStruct.f55624i = iLinkVoIPReportLogicStruct.b("batteryUsage", eVarB.f310405d, true);
            iLinkVoIPReportLogicStruct.f55623h = iLinkVoIPReportLogicStruct.b("memoryLoadInfo", eVarB.f310406e, true);
            iLinkVoIPReportLogicStruct.f55622g = iLinkVoIPReportLogicStruct.b("cpuLoadInfo", eVarB.f310407f, true);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("batteryTemp", eVarB.f310402a);
            jSONObject.put("phoneTemp", eVarB.f310404c);
            jSONObject.put("cpuTemp", eVarB.f310403b);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            iLinkVoIPReportLogicStruct.f55621f = iLinkVoIPReportLogicStruct.b("batteryTemperate", wk5.i0.r(string, ",", ";", false), true);
            iLinkVoIPReportLogicStruct.k();
        }
        this.f371101q = null;
        z75.c.f442578a.b();
        ho4.j0 j0Var3 = this.f371103s;
        if (j0Var3 != null) {
            ((ho4.k0) bv4.n0.c(ho4.k0.class)).nh(j0Var3);
        }
        this.f371103s = null;
        ((kb0.m) ((n80.n) bv4.n0.c(n80.n.class))).ya(String.valueOf(talkInfo.getRoomId()));
        if (this.D) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "stopTimeCount", null);
            de5.c cVar2 = this.f371105u;
            if (cVar2 != null) {
                cVar2.cancel(false);
                this.f371105u = null;
            }
            nd4.c cVar3 = nd4.d.f310398a;
            if (cVar3 != null) {
                com.tencent.mm.sdk.platformtools.a3.f181960a.unregisterReceiver(cVar3);
            }
            nd4.d.f310398a = null;
        }
    }
}
