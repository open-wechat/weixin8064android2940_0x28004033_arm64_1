package n52;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.pigeon.live_multiplatform.LiveHybridRecentWatchNativeApi;
import di5.l;
import gf5.xk;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import k32.h;
import k32.u0;
import kotlin.jvm.internal.o;
import ph5.n0;
import pp2.f5;

/* loaded from: classes.dex */
public final class e implements FlutterPlugin, LiveHybridRecentWatchNativeApi {

    /* renamed from: d */
    public final Context f308930d;

    public e(Context context, tb2.e eVar) {
        o.g(context, "context");
        this.f308930d = context;
    }

    @Override // com.tencent.pigeon.live_multiplatform.LiveHybridRecentWatchNativeApi
    public void modLivePersonalCenterRecentWatchOptions(long j16, List list, l callback) {
        LinkedList linkedList;
        o.g(callback, "callback");
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(x8.p0((String) it.next(), 0L)));
            }
            linkedList = new LinkedList();
            n0.M0(arrayList, linkedList);
        } else {
            linkedList = new LinkedList();
        }
        ((f5) bv4.n0.c(f5.class)).getClass();
        d dVar = new d(j16, this, callback);
        h hVar = h.f286011e;
        hVar.getClass();
        xk xkVar = new xk();
        xkVar.f246156d = (int) j16;
        boolean[] zArr = xkVar.f246158f;
        zArr[1] = true;
        xkVar.f246157e = linkedList;
        zArr[2] = true;
        m2.j(h.f286012f, "modifyPlayHistorySet op_type:" + xkVar.f246156d, null);
        u0.r(hVar, xkVar, dVar, false, false, null, null, 60, null);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        LiveHybridRecentWatchNativeApi.Companion companion = LiveHybridRecentWatchNativeApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        LiveHybridRecentWatchNativeApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        LiveHybridRecentWatchNativeApi.Companion companion = LiveHybridRecentWatchNativeApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        LiveHybridRecentWatchNativeApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
    }
}
