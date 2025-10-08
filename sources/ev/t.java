package ev;

import bv4.n0;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$SampleRate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.i1;
import gv.v0;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import lk0.a0;
import nk0.x;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c1;
import pk0.f0;
import tk0.l0;
import yt.p2;

/* loaded from: classes8.dex */
public abstract class t extends a0 {

    /* renamed from: q */
    public WeakReference f224086q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(lk0.p mbPlugin) {
        super(mbPlugin);
        kotlin.jvm.internal.o.g(mbPlugin, "mbPlugin");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:147:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void q(ev.t r7, java.lang.String r8, byte[] r9, di5.l r10) {
        /*
            Method dump skipped, instructions count: 568
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ev.t.q(ev.t, java.lang.String, byte[], di5.l):void");
    }

    @Override // lk0.a0
    public void a(x frameSet) {
        kotlin.jvm.internal.o.g(frameSet, "frameSet");
        if (frameSet.f312500g <= 0) {
            av.b bVar = (av.b) ((p2) n0.c(p2.class));
            bVar.getClass();
            String frameSetName = frameSet.f312494a;
            kotlin.jvm.internal.o.g(frameSetName, "frameSetName");
            int i16 = ((r4) ((oh5.n) bVar.f9386d).getValue()).getInt(frameSetName, 0);
            if (i16 > 0) {
                frameSet.f312500g = i16;
                m2.j("MicroMsg.MagicSclBrandFlutterPluginBase", "beforeFrameSetBind set cached height: " + frameSet, null);
            }
        }
    }

    @Override // lk0.a0, lk0.j
    public void attachFrameSet(String rootId, String frameSetId, String extra) throws JSONException {
        x xVarN;
        kotlin.jvm.internal.o.g(rootId, "rootId");
        kotlin.jvm.internal.o.g(frameSetId, "frameSetId");
        kotlin.jvm.internal.o.g(extra, "extra");
        v0 v0VarN = n();
        if (v0VarN != null && (xVarN = v0VarN.N(frameSetId)) != null) {
            lf0.g gVar = new lf0.g(extra);
            l0 l0Var = l0.f365117a;
            String sessionId = String.valueOf(i1.f183472b);
            int iOptInt = gVar.optInt("position", -1);
            boolean zOptBoolean = gVar.optBoolean("isRecCard");
            String key = xVarN.f312495b;
            kotlin.jvm.internal.o.g(key, "key");
            String frameSetName = xVarN.f312494a;
            kotlin.jvm.internal.o.g(frameSetName, "frameSetName");
            kotlin.jvm.internal.o.g(sessionId, "sessionId");
            long j16 = ((r4) ((oh5.n) l0.f365120d).getValue()).getLong(frameSetName, -1L);
            boolean zContains = l0.f365121e.contains(frameSetName);
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cardName", key);
            jSONObject.put("sessionId", sessionId);
            jSONObject.put("position", iOptInt);
            jSONObject.put("receiveTime", j16);
            jSONObject.put("exposeTime", jCurrentTimeMillis);
            jSONObject.put("exposeFromReceive", j16 <= 0 ? -1L : jCurrentTimeMillis - j16);
            jSONObject.put("realtime", zContains);
            jSONObject.put("isRecCard", zOptBoolean);
            y33.i iVar = (y33.i) n0.c(y33.i.class);
            String string = jSONObject.toString();
            IMagicBrushMonitor$SampleRate iMagicBrushMonitor$SampleRate = IMagicBrushMonitor$SampleRate.OneThousandth;
            iVar.xb("MagicBrandCardExposeRaw", 1, string, iMagicBrushMonitor$SampleRate.getValue());
            HashSet hashSet = l0.f365119c;
            if (!hashSet.contains(key)) {
                hashSet.add(key);
                ((y33.i) n0.c(y33.i.class)).xb("MagicBrandCardExpose", 1, jSONObject.toString(), iMagicBrushMonitor$SampleRate.getValue());
            }
        }
        super.attachFrameSet(rootId, frameSetId, extra);
    }

    @Override // lk0.a0
    public f0 b(String path, String query) {
        f0 f0VarB;
        HashMap map;
        HashMap map2;
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(query, "query");
        v0 v0VarN = n();
        if (v0VarN == null || (map2 = v0VarN.A) == null || (f0VarB = (f0) map2.get(path)) == null) {
            f0VarB = super.b(path, query);
            v0 v0VarN2 = n();
            if (v0VarN2 != null && (map = v0VarN2.A) != null) {
                map.put(path, f0VarB);
            }
        }
        return f0VarB;
    }

    @Override // lk0.a0
    public Map d() {
        return c1.l(this.f298536p, c1.j(new oh5.l("scroll", new d(this)), new oh5.l("onPopupWindowDismiss", new e(this)), new oh5.l("resume", new f(this)), new oh5.l("pause", new g(this)), new oh5.l("onScreenShot", new h(this)), new oh5.l("onFrameSetExpose", new i(this)), new oh5.l("onFlutterListCardExpose", new j(this)), new oh5.l("brandServiceBoxQuit", new k(this)), new oh5.l("enterFinderHot", new l(this)), new oh5.l("exitFinderHot", new c(this))));
    }

    @Override // lk0.a0
    public void m(x frameSet) {
        kotlin.jvm.internal.o.g(frameSet, "frameSet");
        frameSet.f312502i = new q(frameSet);
    }

    @Override // lk0.a0, io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        v0 v0Var;
        kotlin.jvm.internal.o.g(binding, "binding");
        super.onAttachedToActivity(binding);
        WeakReference weakReference = this.f224086q;
        if (weakReference == null || (v0Var = (v0) weakReference.get()) == null) {
            return;
        }
        v0Var.f256344z = new WeakReference(binding.getActivity());
        v0Var.S();
    }

    @Override // lk0.a0, io.flutter.embedding.engine.plugins.FlutterPlugin
    public synchronized void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        StringBuilder sb6 = new StringBuilder("onAttachedToEngine ");
        v0 v0VarN = n();
        sb6.append(v0VarN != null ? v0VarN.L() : null);
        m2.j("MicroMsg.MagicSclBrandFlutterPluginBase", sb6.toString(), null);
        super.onAttachedToEngine(binding);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        v0 v0Var;
        this.f298535o = null;
        WeakReference weakReference = this.f224086q;
        if (weakReference == null || (v0Var = (v0) weakReference.get()) == null) {
            return;
        }
        v0Var.f256344z = new WeakReference(null);
        v0Var.S();
    }

    @Override // lk0.a0, io.flutter.embedding.engine.plugins.FlutterPlugin
    public synchronized void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        StringBuilder sb6 = new StringBuilder("onDetachedFromEngine ");
        v0 v0VarN = n();
        sb6.append(v0VarN != null ? v0VarN.L() : null);
        m2.j("MicroMsg.MagicSclBrandFlutterPluginBase", sb6.toString(), null);
        super.onDetachedFromEngine(binding);
    }

    @Override // lk0.a0
    /* renamed from: r */
    public v0 n() {
        WeakReference weakReference = this.f224086q;
        if (weakReference != null) {
            return (v0) weakReference.get();
        }
        return null;
    }
}
