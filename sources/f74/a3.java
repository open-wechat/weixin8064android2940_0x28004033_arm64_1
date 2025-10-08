package f74;

import com.tencent.pigeon.ting.TingMVTextureApi;
import com.tencent.pigeon.ting.TingMVTextureUpdateListenerApi;
import com.tencent.pigeon.ting.TingTextureInfo;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.view.TextureRegistry;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class a3 implements TingMVTextureApi, FlutterPlugin {

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f226591d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f226592e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f226593f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public TextureRegistry f226594g;

    /* renamed from: h, reason: collision with root package name */
    public TingMVTextureUpdateListenerApi f226595h;

    @Override // com.tencent.pigeon.ting.TingMVTextureApi
    public void dispose(String taskId, String listendId) {
        kotlin.jvm.internal.o.g(taskId, "taskId");
        kotlin.jvm.internal.o.g(listendId, "listendId");
        String str = taskId + '_' + listendId;
        v4.e("dispose task:" + taskId + ", listenId:" + listendId, "FlutterTingMVTexturePlugin");
        HashMap map = this.f226593f;
        di5.l lVar = (di5.l) map.get(str);
        a84.b bVarC1 = o74.r.f317237d.c1(taskId);
        if (bVarC1 != null && kotlin.jvm.internal.o.b(bVarC1.c(), lVar)) {
            v4.e("dispose, set onPrepared null, equal onPrepared " + kotlin.jvm.internal.o.b(bVarC1.c(), lVar), "FlutterTingMVTexturePlugin");
            bVarC1.a(null);
            bVarC1.setSurface(null);
        }
        TextureRegistry.SurfaceTextureEntry surfaceTextureEntry = (TextureRegistry.SurfaceTextureEntry) this.f226591d.remove(str);
        if (surfaceTextureEntry != null) {
            surfaceTextureEntry.release();
        }
        this.f226592e.remove(str);
        map.remove(str);
    }

    @Override // com.tencent.pigeon.ting.TingMVTextureApi
    public TingTextureInfo getTexture(String taskId, String listendId) {
        kotlin.jvm.internal.o.g(taskId, "taskId");
        kotlin.jvm.internal.o.g(listendId, "listendId");
        String str = taskId + '_' + listendId;
        v4.g("getTexture plugin:" + hashCode() + ", task:" + taskId + ", listenId:" + listendId + ", hashcode:" + hashCode(), "FlutterTingMVTexturePlugin");
        HashMap map = this.f226592e;
        TingTextureInfo tingTextureInfo = map.containsKey(str) ? (TingTextureInfo) map.get(str) : null;
        if (tingTextureInfo != null) {
            v4.e("existed TextureInfo id:" + tingTextureInfo.getTextureId() + ", width:" + tingTextureInfo.getTextureWidth() + ", height:" + tingTextureInfo.getTextureHeight(), "FlutterTingMVTexturePlugin");
        }
        a84.b bVarC1 = o74.r.f317237d.c1(taskId);
        if (bVarC1 != null) {
            v4.e("setOnPrepared " + bVarC1, "FlutterTingMVTexturePlugin");
            bVarC1.a(new y2(this, taskId, listendId, new z2(this, str)));
        }
        return tingTextureInfo;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        kotlin.jvm.internal.o.g(flutterPluginBinding, "flutterPluginBinding");
        v4.g("onAttachedToEngine", "FlutterTingMVTexturePlugin");
        TingMVTextureApi.Companion companion = TingMVTextureApi.INSTANCE;
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        TingMVTextureApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        this.f226594g = flutterPluginBinding.getTextureRegistry();
        BinaryMessenger binaryMessenger2 = flutterPluginBinding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger2, "getBinaryMessenger(...)");
        this.f226595h = new TingMVTextureUpdateListenerApi(binaryMessenger2, null, 2, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006f  */
    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDetachedFromEngine(io.flutter.embedding.engine.plugins.FlutterPlugin.FlutterPluginBinding r9) {
        /*
            r8 = this;
            java.lang.String r0 = "flutterPluginBinding"
            kotlin.jvm.internal.o.g(r9, r0)
            java.lang.String r0 = "onDetachedFromEngine"
            java.lang.String r1 = "FlutterTingMVTexturePlugin"
            f74.v4.e(r0, r1)
            com.tencent.pigeon.ting.TingMVTextureApi$Companion r2 = com.tencent.pigeon.ting.TingMVTextureApi.INSTANCE
            io.flutter.plugin.common.BinaryMessenger r3 = r9.getBinaryMessenger()
            java.lang.String r9 = "getBinaryMessenger(...)"
            kotlin.jvm.internal.o.f(r3, r9)
            r4 = 0
            r5 = 0
            r6 = 4
            r7 = 0
            com.tencent.pigeon.ting.TingMVTextureApi.Companion.setUp$default(r2, r3, r4, r5, r6, r7)
            java.util.HashMap r9 = r8.f226591d
            java.util.Set r9 = r9.entrySet()
            java.util.Iterator r9 = r9.iterator()
        L29:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L3f
            java.lang.Object r0 = r9.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getValue()
            io.flutter.view.TextureRegistry$SurfaceTextureEntry r0 = (io.flutter.view.TextureRegistry.SurfaceTextureEntry) r0
            r0.release()
            goto L29
        L3f:
            java.util.HashMap r9 = r8.f226592e
            r9.clear()
            o74.r r9 = o74.r.f317237d
            r9.getClass()
            java.lang.Class<vj.q8> r0 = vj.q8.class
            bv4.m r0 = bv4.n0.c(r0)
            vj.q8 r0 = (vj.q8) r0
            pa0.z2 r0 = (pa0.z2) r0
            boolean r0 = r0.Ba()
            r1 = 0
            if (r0 == 0) goto L71
            z74.s r9 = r9.r0()
            z74.b0 r9 = r9.f442539c
            if (r9 == 0) goto L67
            a84.c r9 = r9.o0()
            goto L68
        L67:
            r9 = r1
        L68:
            boolean r0 = r9 instanceof a84.b
            if (r0 == 0) goto L6f
            a84.b r9 = (a84.b) r9
            goto L85
        L6f:
            r9 = r1
            goto L85
        L71:
            z74.i1 r9 = r9.G0()
            z74.b0 r9 = r9.f442471d
            if (r9 == 0) goto L7e
            a84.c r9 = r9.o0()
            goto L7f
        L7e:
            r9 = r1
        L7f:
            boolean r0 = r9 instanceof a84.b
            if (r0 == 0) goto L6f
            a84.b r9 = (a84.b) r9
        L85:
            java.util.HashMap r0 = r8.f226593f
            if (r9 == 0) goto Lbb
            di5.l r2 = r9.c()
            java.util.Collection r3 = r0.values()
            java.lang.String r4 = "<get-values>(...)"
            kotlin.jvm.internal.o.f(r3, r4)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L9c:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto Lb0
            java.lang.Object r4 = r3.next()
            r5 = r4
            di5.l r5 = (di5.l) r5
            boolean r5 = kotlin.jvm.internal.o.b(r2, r5)
            if (r5 == 0) goto L9c
            goto Lb1
        Lb0:
            r4 = r1
        Lb1:
            di5.l r4 = (di5.l) r4
            if (r4 == 0) goto Lbb
            r9.a(r1)
            r9.setSurface(r1)
        Lbb:
            r0.clear()
            r8.f226595h = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f74.a3.onDetachedFromEngine(io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding):void");
    }
}
