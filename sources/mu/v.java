package mu;

import bv4.n0;
import com.tencent.mm.feature.brandservice.flutter.magicbrush.jsapi.event.OnBrandServiceEvent;
import com.tencent.mm.feature.brandservice.flutter.magicbrush.jsapi.popup.MbJsApiEventOnPopupWindowDismiss;
import com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterAdExposeInfo;
import com.tencent.mm.flutter.plugin.proto.b0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import lk0.a0;
import nk0.x;
import ou.c0;
import ph5.c1;
import pk0.f0;
import yt.p2;

/* loaded from: classes8.dex */
public abstract class v extends a0 {

    /* renamed from: q */
    public WeakReference f306918q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(lk0.p mbPlugin) {
        super(mbPlugin);
        kotlin.jvm.internal.o.g(mbPlugin, "mbPlugin");
    }

    public static final void q(v vVar, String str, byte[] bArr, di5.l callback) {
        vVar.getClass();
        switch (str.hashCode()) {
            case -1760177256:
                if (str.equals("onFrameSetExpose")) {
                    ((b0) b0.f63954h.parseFrom(bArr)).g();
                    return;
                }
                return;
            case -1371776827:
                if (!str.equals("onScreenShot")) {
                    return;
                }
                break;
            case -1085405331:
                if (str.equals("onPopupWindowDismiss")) {
                    com.tencent.mm.flutter.plugin.proto.m mVar = (com.tencent.mm.flutter.plugin.proto.m) com.tencent.mm.flutter.plugin.proto.m.f64045h.parseFrom(bArr);
                    kotlin.jvm.internal.o.d(mVar);
                    int i16 = mVar.f64047e;
                    m2.j("MicroMsg.MagicSclEcsTLFlutterPluginBase", "onPopupWindowDismiss reason:" + i16, null);
                    MbJsApiEventOnPopupWindowDismiss mbJsApiEventOnPopupWindowDismiss = new MbJsApiEventOnPopupWindowDismiss();
                    lf0.g gVar = new lf0.g();
                    gVar.o(TPReportKeys.PlayerStep.PLAYER_REASON, i16);
                    String string = gVar.toString();
                    kotlin.jvm.internal.o.f(string, "toString(...)");
                    mbJsApiEventOnPopupWindowDismiss.f139166e = string;
                    c0 c0VarN = vVar.n();
                    if (c0VarN != null) {
                        c0VarN.J(mbJsApiEventOnPopupWindowDismiss);
                    }
                    callback.invoke(vVar.i(null));
                    return;
                }
                return;
            case -907680051:
                if (str.equals("scroll")) {
                    com.tencent.mm.flutter.plugin.proto.p from = com.tencent.mm.flutter.plugin.proto.p.parseFrom(bArr);
                    kotlin.jvm.internal.o.d(from);
                    kotlin.jvm.internal.o.g(callback, "callback");
                    m2.j("MicroMsg.MagicSclEcsTLFlutterPluginBase", "handleScroll " + from.getOffsetTop() + ' ' + from.getOffsetHeight(), null);
                    callback.invoke(vVar.i(null));
                    return;
                }
                return;
            case 389178575:
                if (str.equals("onFlutterListCardExpose")) {
                    MagicbrushBrand$MBApiFlutterAdExposeInfo from2 = MagicbrushBrand$MBApiFlutterAdExposeInfo.parseFrom(bArr);
                    kotlin.jvm.internal.o.f(from2, "parseFrom(...)");
                    int cardType = from2.getCardType();
                    String frameSetName = from2.getFrameSetName();
                    int exposeType = from2.getExposeType();
                    long exposeTime = from2.getExposeTime();
                    m2.j("MicroMsg.MagicSclEcsTLFlutterPluginBase", "onFlutterCardExpose cardType:" + cardType + " frameSetName:" + frameSetName + " exposeType:" + exposeType + " exposeTime:" + exposeTime, null);
                    if (cardType == 1) {
                        OnBrandServiceEvent onBrandServiceEvent = new OnBrandServiceEvent();
                        lf0.g gVar2 = new lf0.g();
                        gVar2.h("eventName", "brandServiceAdFlutterExpose");
                        gVar2.h("frameSetName", frameSetName);
                        gVar2.o("exposeType", exposeType);
                        gVar2.p("exposeTimeStamp", exposeTime);
                        String string2 = gVar2.toString();
                        kotlin.jvm.internal.o.f(string2, "toString(...)");
                        onBrandServiceEvent.f139166e = string2;
                        c0 c0VarN2 = vVar.n();
                        if (c0VarN2 != null) {
                            c0VarN2.J(onBrandServiceEvent);
                        }
                    }
                    callback.invoke(vVar.i(null));
                    return;
                }
                return;
            case 704897452:
                if (!str.equals("brandServiceBoxQuit")) {
                    return;
                }
                break;
            default:
                return;
        }
        m2.j("MicroMsg.MagicSclEcsTLFlutterPluginBase", "onBrandServiceEvent eventName:".concat(str), null);
        OnBrandServiceEvent onBrandServiceEvent2 = new OnBrandServiceEvent();
        lf0.g gVar3 = new lf0.g();
        gVar3.h("eventName", str);
        String string3 = gVar3.toString();
        kotlin.jvm.internal.o.f(string3, "toString(...)");
        onBrandServiceEvent2.f139166e = string3;
        c0 c0VarN3 = vVar.n();
        if (c0VarN3 != null) {
            c0VarN3.J(onBrandServiceEvent2);
        }
        callback.invoke(vVar.i(null));
    }

    @Override // lk0.a0
    public void a(x frameSet) {
        int iR;
        kotlin.jvm.internal.o.g(frameSet, "frameSet");
        if (frameSet.f312500g > 0 || (iR = r(frameSet.f312494a)) <= 0) {
            return;
        }
        frameSet.f312500g = iR;
        m2.j("MicroMsg.MagicSclEcsTLFlutterPluginBase", "beforeFrameSetBind set cached height: " + frameSet, null);
    }

    @Override // lk0.a0, lk0.j
    public void attachFrameSet(String rootId, String frameSetId, String extra) {
        kotlin.jvm.internal.o.g(rootId, "rootId");
        kotlin.jvm.internal.o.g(frameSetId, "frameSetId");
        kotlin.jvm.internal.o.g(extra, "extra");
        super.attachFrameSet(rootId, frameSetId, extra);
    }

    @Override // lk0.a0
    public f0 b(String path, String query) {
        f0 f0VarB;
        HashMap map;
        HashMap map2;
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(query, "query");
        c0 c0VarN = n();
        if (c0VarN == null || (map2 = c0VarN.A) == null || (f0VarB = (f0) map2.get(path)) == null) {
            f0VarB = super.b(path, query);
            c0 c0VarN2 = n();
            if (c0VarN2 != null && (map = c0VarN2.A) != null) {
                map.put(path, f0VarB);
            }
        }
        return f0VarB;
    }

    @Override // lk0.a0
    public Map d() {
        return c1.l(this.f298536p, c1.j(new oh5.l("scroll", new i(this)), new oh5.l("onPopupWindowDismiss", new j(this)), new oh5.l("resume", new k(this)), new oh5.l("pause", new l(this)), new oh5.l("onScreenShot", new m(this)), new oh5.l("onFrameSetExpose", new n(this)), new oh5.l("onFlutterListCardExpose", new o(this)), new oh5.l("brandServiceBoxQuit", new p(this))));
    }

    @Override // lk0.a0
    public void m(x frameSet) {
        kotlin.jvm.internal.o.g(frameSet, "frameSet");
        frameSet.f312502i = new s(frameSet, this);
    }

    @Override // lk0.a0, io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        c0 c0Var;
        kotlin.jvm.internal.o.g(binding, "binding");
        super.onAttachedToActivity(binding);
        WeakReference weakReference = this.f306918q;
        if (weakReference == null || (c0Var = (c0) weakReference.get()) == null) {
            return;
        }
        c0Var.f322373z = new WeakReference(binding.getActivity());
        c0Var.S();
    }

    @Override // lk0.a0, io.flutter.embedding.engine.plugins.FlutterPlugin
    public synchronized void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        StringBuilder sb6 = new StringBuilder("onAttachedToEngine ");
        c0 c0VarN = n();
        sb6.append(c0VarN != null ? c0VarN.L() : null);
        m2.j("MicroMsg.MagicSclEcsTLFlutterPluginBase", sb6.toString(), null);
        super.onAttachedToEngine(binding);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        c0 c0Var;
        this.f298535o = null;
        WeakReference weakReference = this.f306918q;
        if (weakReference == null || (c0Var = (c0) weakReference.get()) == null) {
            return;
        }
        c0Var.f322373z = new WeakReference(null);
        c0Var.S();
    }

    @Override // lk0.a0, io.flutter.embedding.engine.plugins.FlutterPlugin
    public synchronized void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        StringBuilder sb6 = new StringBuilder("onDetachedFromEngine ");
        c0 c0VarN = n();
        sb6.append(c0VarN != null ? c0VarN.L() : null);
        m2.j("MicroMsg.MagicSclEcsTLFlutterPluginBase", sb6.toString(), null);
        super.onDetachedFromEngine(binding);
    }

    public int r(String frameSetName) {
        kotlin.jvm.internal.o.g(frameSetName, "frameSetName");
        av.b bVar = (av.b) ((p2) n0.c(p2.class));
        bVar.getClass();
        return ((r4) ((oh5.n) bVar.f9386d).getValue()).getInt(frameSetName, 0);
    }

    @Override // lk0.a0
    /* renamed from: s */
    public c0 n() {
        WeakReference weakReference = this.f306918q;
        if (weakReference != null) {
            return (c0) weakReference.get();
        }
        return null;
    }

    public void t(String frameSetName, int i16) {
        kotlin.jvm.internal.o.g(frameSetName, "frameSetName");
        av.b bVar = (av.b) ((p2) n0.c(p2.class));
        bVar.getClass();
        oh5.g gVar = bVar.f9386d;
        if (i16 <= 0) {
            ((r4) ((oh5.n) gVar).getValue()).remove(frameSetName);
        } else {
            ((r4) ((oh5.n) gVar).getValue()).putInt(frameSetName, i16);
        }
    }
}
