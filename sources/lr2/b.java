package lr2;

import ah0.v;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.Surface;
import b74.r;
import bv4.n0;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.pigeon.flutter_thumb_player.FlutterTPPlayFeedbackInfo;
import com.tencent.pigeon.flutter_thumb_player.TPFlutterApi;
import com.tencent.pigeon.flutter_thumb_player.TPPlayerContext;
import com.tencent.pigeon.flutter_thumb_player.TPPlayerInitParams;
import com.tencent.pigeon.flutter_thumb_player.TPPlayerPreloadParams;
import com.tencent.pigeon.flutter_thumb_player.TPPlayerRange;
import com.tencent.pigeon.flutter_thumb_player.TPPlayerRenderEffect;
import com.tencent.pigeon.flutter_thumb_player.TPPlayerScaleTypeParams;
import com.tencent.pigeon.flutter_thumb_player.TPPlayerSeekParams;
import com.tencent.pigeon.flutter_thumb_player.TPPlayerSetLoopParams;
import com.tencent.pigeon.flutter_thumb_player.TPPlayerSetMediaInfoParams;
import com.tencent.pigeon.flutter_thumb_player.TPPlayerSetMediaProtoParams;
import com.tencent.pigeon.flutter_thumb_player.TPPlayerSetMuteParams;
import com.tencent.pigeon.flutter_thumb_player.TPPlayerSetPlayRangeParams;
import com.tencent.pigeon.flutter_thumb_player.TPPlayerSetStreamTypeParams;
import com.tencent.pigeon.flutter_thumb_player.TPPlayerUpdateSizeParams;
import com.tencent.pigeon.flutter_thumb_player.TPVideoSizeRet;
import ho4.i0;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.view.TextureRegistry;
import ir2.e;
import ir2.f;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import jr2.a0;
import jr2.c0;
import jr2.d;
import jr2.e0;
import jr2.g;
import jr2.h0;
import jr2.j0;
import jr2.k0;
import jr2.n;
import jr2.r0;
import jr2.s;
import jr2.u;
import jr2.x;
import kotlin.jvm.internal.o;
import o65.p;
import oh5.l;
import pp2.d6;
import ra5.y;
import y64.c;
import y64.f0;

/* loaded from: classes12.dex */
public final class b implements TPFlutterApi, FlutterPlugin, g, ActivityAware, e, f {

    /* renamed from: d */
    public TextureRegistry f299332d;

    /* renamed from: e */
    public final HashMap f299333e = new HashMap();

    /* renamed from: f */
    public final hi5.e f299334f;

    /* renamed from: g */
    public EventChannel f299335g;

    /* renamed from: h */
    public EventChannel.EventSink f299336h;

    /* renamed from: i */
    public r f299337i;

    /* renamed from: m */
    public i0 f299338m;

    /* renamed from: n */
    public WeakReference f299339n;

    public b() {
        boolean z16 = x8.f182599a;
        this.f299334f = hi5.f.a(SystemClock.elapsedRealtime());
    }

    @Override // ir2.f
    public void A(String str, long j16, long j17, long j18) {
        f fVar;
        WeakReference weakReference = this.f299339n;
        if (weakReference == null || (fVar = (f) weakReference.get()) == null) {
            return;
        }
        fVar.A(str, j16, j17, j18);
    }

    public final k0 a(long j16) {
        k0 k0Var = (k0) this.f299333e.get(Long.valueOf(j16));
        if (k0Var != null) {
            return k0Var;
        }
        m2.s("MicroMsg.FlutterThumbPlayerPlugin", "getPlayer playerId:" + j16 + " player is null", null);
        return null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        o.g(binding, "binding");
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        o.g(flutterPluginBinding, "flutterPluginBinding");
        TPFlutterApi.Companion companion = TPFlutterApi.INSTANCE;
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        TPFlutterApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        this.f299332d = flutterPluginBinding.getTextureRegistry();
        EventChannel eventChannel = new EventChannel(flutterPluginBinding.getBinaryMessenger(), "tp_player/event");
        this.f299335g = eventChannel;
        eventChannel.setStreamHandler(new a(this));
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        o.g(flutterPluginBinding, "flutterPluginBinding");
        TPFlutterApi.Companion companion = TPFlutterApi.INSTANCE;
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        TPFlutterApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        EventChannel eventChannel = this.f299335g;
        if (eventChannel != null) {
            eventChannel.setStreamHandler(null);
        }
        HashMap map = this.f299333e;
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            ((k0) ((Map.Entry) it.next()).getValue()).e();
        }
        map.clear();
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        o.g(binding, "binding");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0142  */
    @Override // com.tencent.pigeon.flutter_thumb_player.TPFlutterApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean tpAddEffect(com.tencent.pigeon.flutter_thumb_player.TPPlayerRenderEffect r14) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lr2.b.tpAddEffect(com.tencent.pigeon.flutter_thumb_player.TPPlayerRenderEffect):boolean");
    }

    @Override // com.tencent.pigeon.flutter_thumb_player.TPFlutterApi
    public boolean tpClearEffect(long j16) {
        k0 k0Var = (k0) this.f299333e.get(Long.valueOf(j16));
        if (k0Var == null) {
            return false;
        }
        k0Var.f283174m.f316957b.f();
        k0Var.f283180s.clear();
        return true;
    }

    @Override // com.tencent.pigeon.flutter_thumb_player.TPFlutterApi
    public FlutterTPPlayFeedbackInfo tpGetFeedbackInfo(long j16) {
        FlutterTPPlayFeedbackInfo flutterTPPlayFeedbackInfoP;
        k0 k0Var = (k0) this.f299333e.get(Long.valueOf(j16));
        if (k0Var == null) {
            return null;
        }
        StringBuilder sb6 = new StringBuilder("getFeedbackInfo ");
        r0 r0Var = k0Var.f283175n;
        sb6.append((r0Var == null || (flutterTPPlayFeedbackInfoP = r0Var.p()) == null) ? null : flutterTPPlayFeedbackInfoP.toString());
        m2.j(k0Var.f283171g, sb6.toString(), null);
        r0 r0Var2 = k0Var.f283175n;
        if (r0Var2 != null) {
            return r0Var2.p();
        }
        return null;
    }

    @Override // com.tencent.pigeon.flutter_thumb_player.TPFlutterApi
    public TPPlayerContext tpGetPlayerContext(long j16) {
        return null;
    }

    @Override // com.tencent.pigeon.flutter_thumb_player.TPFlutterApi
    public long tpGetPlayerState(long j16) {
        k0 k0Var = (k0) this.f299333e.get(Long.valueOf(j16));
        if (k0Var == null) {
            return 0L;
        }
        return k0Var.f283175n != null ? r2.v(r2.f432462e) : 0;
    }

    @Override // com.tencent.pigeon.flutter_thumb_player.TPFlutterApi
    public TPVideoSizeRet tpGetVideoSize(long j16) {
        r0 r0Var;
        k0 k0Var = (k0) this.f299333e.get(Long.valueOf(j16));
        l lVar = null;
        if (k0Var != null && (r0Var = k0Var.f283175n) != null) {
            c cVar = r0Var.f432460c;
            Integer numValueOf = Integer.valueOf(cVar != null ? ((f0) cVar).getVideoWidth() : 0);
            c cVar2 = r0Var.f432460c;
            lVar = new l(numValueOf, Integer.valueOf(cVar2 != null ? ((f0) cVar2).getVideoHeight() : 0));
        }
        return new TPVideoSizeRet(Long.valueOf(lVar != null ? ((Number) lVar.f319907d).intValue() : 0), Long.valueOf(lVar != null ? ((Number) lVar.f319908e).intValue() : 0));
    }

    @Override // com.tencent.pigeon.flutter_thumb_player.TPFlutterApi
    public boolean tpPlaySetScaleType(TPPlayerScaleTypeParams arg) {
        o.g(arg, "arg");
        k0 k0Var = (k0) this.f299333e.get(Long.valueOf(arg.getPlayerId()));
        if (k0Var == null) {
            return false;
        }
        int scaleType = (int) arg.getScaleType();
        p pVar = k0Var.f283174m;
        pVar.f316945y = scaleType;
        r65.b.c(pVar.f316940t, "setScaleType:" + scaleType, new Object[0]);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x007a A[Catch: all -> 0x009b, TryCatch #0 {all -> 0x009b, blocks: (B:56:0x0051, B:58:0x0059, B:60:0x005d, B:63:0x0063, B:66:0x006c, B:68:0x0074, B:71:0x0095, B:70:0x007a), top: B:79:0x0051 }] */
    @Override // com.tencent.pigeon.flutter_thumb_player.TPFlutterApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long tpPlayerCreate(long r9, java.util.Map r11) {
        /*
            r8 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "tpPlayerCreate mediaType:"
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r9 = " reporter:"
            r0.append(r9)
            b74.r r9 = r8.f299337i
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            java.lang.String r10 = "MicroMsg.FlutterThumbPlayerPlugin"
            r0 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r10, r9, r0)
            io.flutter.view.TextureRegistry r9 = r8.f299332d
            r1 = 0
            if (r9 != 0) goto L26
            return r1
        L26:
            hi5.e r3 = r8.f299334f
            long r4 = r3.f()
        L2c:
            java.util.HashMap r6 = r8.f299333e
            java.lang.Long r7 = java.lang.Long.valueOf(r4)
            boolean r7 = r6.containsKey(r7)
            if (r7 == 0) goto L3d
            long r4 = r3.f()
            goto L2c
        L3d:
            io.flutter.view.TextureRegistry$SurfaceTextureEntry r9 = r9.createSurfaceTexture()
            if (r9 != 0) goto L44
            return r1
        L44:
            jr2.k0 r1 = new jr2.k0
            r1.<init>(r9, r8, r8)
            b74.r r9 = r8.f299337i
            r1.f283182u = r9
            if (r9 == 0) goto La1
            if (r11 == 0) goto L68
            java.lang.String r2 = "commentScene"
            java.lang.Object r2 = r11.get(r2)     // Catch: java.lang.Throwable -> L9b
            if (r2 == 0) goto L68
            boolean r3 = r2 instanceof java.lang.Integer     // Catch: java.lang.Throwable -> L9b
            if (r3 == 0) goto L60
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch: java.lang.Throwable -> L9b
            goto L61
        L60:
            r2 = r0
        L61:
            if (r2 == 0) goto L68
            int r2 = r2.intValue()     // Catch: java.lang.Throwable -> L9b
            goto L6a
        L68:
            r2 = -162(0xffffffffffffff5e, float:NaN)
        L6a:
            if (r11 == 0) goto L7a
            java.lang.String r3 = "contextID"
            java.lang.Object r11 = r11.get(r3)     // Catch: java.lang.Throwable -> L9b
            if (r11 == 0) goto L7a
            java.lang.String r11 = r11.toString()     // Catch: java.lang.Throwable -> L9b
            if (r11 != 0) goto L95
        L7a:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9b
            r11.<init>()     // Catch: java.lang.Throwable -> L9b
            java.lang.String r3 = "flutter@"
            r11.append(r3)     // Catch: java.lang.Throwable -> L9b
            r11.append(r4)     // Catch: java.lang.Throwable -> L9b
            r3 = 64
            r11.append(r3)     // Catch: java.lang.Throwable -> L9b
            b74.r r3 = r1.f283182u     // Catch: java.lang.Throwable -> L9b
            r11.append(r3)     // Catch: java.lang.Throwable -> L9b
            java.lang.String r11 = r11.toString()     // Catch: java.lang.Throwable -> L9b
        L95:
            fn2.m0 r9 = (fn2.m0) r9     // Catch: java.lang.Throwable -> L9b
            r9.J(r2, r11)     // Catch: java.lang.Throwable -> L9b
            goto La1
        L9b:
            java.lang.String r9 = "tpPlayerCreate error."
            com.tencent.mm.sdk.platformtools.m2.j(r10, r9, r0)
        La1:
            ho4.i0 r9 = r8.f299338m
            if (r9 == 0) goto Lc2
            ho4.i0 r0 = new ho4.i0
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = r9.f263800a
            r10.append(r11)
            r11 = 95
            r10.append(r11)
            r10.append(r4)
            java.lang.String r10 = r10.toString()
            int r9 = r9.f263801b
            r0.<init>(r10, r9)
        Lc2:
            r1.f283183v = r0
            java.lang.Long r9 = java.lang.Long.valueOf(r4)
            r6.put(r9, r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: lr2.b.tpPlayerCreate(long, java.util.Map):long");
    }

    @Override // com.tencent.pigeon.flutter_thumb_player.TPFlutterApi
    public TPPlayerRange tpPlayerGetPlayRange(long j16) {
        k0 k0Var = (k0) this.f299333e.get(Long.valueOf(j16));
        if (k0Var == null) {
            return new TPPlayerRange(-1L, -1L);
        }
        r0 r0Var = k0Var.f283175n;
        return new TPPlayerRange(r0Var != null ? r0Var.D : -1L, r0Var != null ? r0Var.E : -1L);
    }

    @Override // com.tencent.pigeon.flutter_thumb_player.TPFlutterApi
    public long tpPlayerInit(TPPlayerInitParams arg) {
        o.g(arg, "arg");
        m2.j("MicroMsg.FlutterThumbPlayerPlugin", "tpPlayerInit playerId:" + arg.getPlayerId() + ", width:" + arg.getWidth() + ", height:" + arg.getHeight(), null);
        long playerId = arg.getPlayerId();
        long width = arg.getWidth();
        long height = arg.getHeight();
        k0 k0Var = (k0) this.f299333e.get(Long.valueOf(playerId));
        if (k0Var == null) {
            return 0L;
        }
        int i16 = (int) width;
        int i17 = (int) height;
        m2.j(k0Var.f283171g, "init: [" + i16 + ',' + i17 + ']', null);
        SurfaceTexture surfaceTexture = k0Var.f283172h;
        surfaceTexture.setDefaultBufferSize(i16, i17);
        p pVar = k0Var.f283174m;
        pVar.getClass();
        pVar.f316962g = new Surface(surfaceTexture);
        pVar.i(i16, i17);
        pVar.d();
        pVar.m(k0Var);
        return k0Var.f283173i;
    }

    @Override // com.tencent.pigeon.flutter_thumb_player.TPFlutterApi
    public boolean tpPlayerPause(long j16, boolean z16) {
        m2.j("MicroMsg.FlutterThumbPlayerPlugin", "tpPause playerId:" + j16, null);
        k0 k0Var = (k0) this.f299333e.get(Long.valueOf(j16));
        if (k0Var == null) {
            return false;
        }
        m2.j(k0Var.f283171g, "pause", null);
        k0Var.f283179r = false;
        r0 r0Var = k0Var.f283175n;
        if (r0Var != null) {
            y64.b.h(r0Var, false, z16, 1, null);
        }
        return true;
    }

    @Override // com.tencent.pigeon.flutter_thumb_player.TPFlutterApi
    public boolean tpPlayerPlay(long j16) {
        jr2.e eVar;
        m2.j("MicroMsg.FlutterThumbPlayerPlugin", "tpPlayerPlay playerId:" + j16, null);
        k0 k0Var = (k0) this.f299333e.get(Long.valueOf(j16));
        if (k0Var == null) {
            return false;
        }
        m2.j(k0Var.f283171g, "start", null);
        k0Var.f283179r = true;
        if (!k0Var.f283177p && (eVar = k0Var.f283176o) != null) {
            v.V(new d(eVar));
        }
        r0 r0Var = k0Var.f283175n;
        if (r0Var != null) {
            r0Var.O();
        }
        return true;
    }

    @Override // com.tencent.pigeon.flutter_thumb_player.TPFlutterApi
    public boolean tpPlayerPrepare(long j16) {
        m2.j("MicroMsg.FlutterThumbPlayerPlugin", "tpPlayerPrepare playerId:" + j16, null);
        k0 k0Var = (k0) this.f299333e.get(Long.valueOf(j16));
        if (k0Var == null) {
            return false;
        }
        m2.j(k0Var.f283171g, "prepare", null);
        r0 r0Var = k0Var.f283175n;
        if (r0Var != null) {
            y64.b.e(r0Var, null, 1, null);
        }
        return true;
    }

    @Override // com.tencent.pigeon.flutter_thumb_player.TPFlutterApi
    public boolean tpPlayerSeek(TPPlayerSeekParams arg) {
        o.g(arg, "arg");
        long playerId = arg.getPlayerId();
        long timeMs = arg.getTimeMs();
        k0 k0Var = (k0) this.f299333e.get(Long.valueOf(playerId));
        if (k0Var == null) {
            return false;
        }
        int i16 = (int) timeMs;
        m2.j(k0Var.f283171g, "seek:" + i16, null);
        r0 r0Var = k0Var.f283175n;
        if (r0Var == null) {
            return true;
        }
        y64.b.g(r0Var, i16, true, null, 4, null);
        return true;
    }

    @Override // com.tencent.pigeon.flutter_thumb_player.TPFlutterApi
    public boolean tpPlayerSetLoop(TPPlayerSetLoopParams arg) {
        o.g(arg, "arg");
        k0 k0Var = (k0) this.f299333e.get(Long.valueOf(arg.getPlayerId()));
        if (k0Var == null) {
            return false;
        }
        boolean loop = arg.getLoop();
        r0 r0Var = k0Var.f283175n;
        if (r0Var == null) {
            return true;
        }
        r0Var.A(loop);
        return true;
    }

    @Override // com.tencent.pigeon.flutter_thumb_player.TPFlutterApi
    public boolean tpPlayerSetMediaInfo(TPPlayerSetMediaInfoParams arg) {
        o.g(arg, "arg");
        k0 k0Var = (k0) this.f299333e.get(Long.valueOf(arg.getPlayerId()));
        if (k0Var == null) {
            return false;
        }
        String mediaId = arg.getMediaId();
        String path = arg.getPath();
        String url = arg.getUrl();
        long videoWidth = arg.getVideoWidth();
        long videoHeight = arg.getVideoHeight();
        boolean zIsLocal = arg.isLocal();
        r64.a aVar = new r64.a(mediaId, path, url, (int) videoWidth, (int) videoHeight);
        aVar.f342867c = arg.getUrlToken();
        aVar.f342868d = arg.getDecodeKey();
        aVar.f342869e = zIsLocal;
        aVar.f342865a = 2;
        aVar.f342866b = arg.getFileFormat();
        aVar.f342871g = arg.getVideoDuration();
        aVar.f342874j = arg.getThumbPath();
        aVar.f342872h = arg.getThumbUrl();
        aVar.f342873i = arg.getThumbUrlToken();
        aVar.f342882r = arg.getFileFormat();
        int i16 = k0.C;
        m2.j(k0Var.f283171g, "setMediaInfo:" + aVar, null);
        k0Var.d();
        r0 r0Var = k0Var.f283175n;
        if (r0Var != null) {
            r0Var.G(new n(k0Var));
        }
        r0 r0Var2 = k0Var.f283175n;
        if (r0Var2 != null) {
            r0Var2.B(aVar);
        }
        r0 r0Var3 = k0Var.f283175n;
        if (r0Var3 != null) {
            r0Var3.f432468k = true;
        }
        Surface surface = k0Var.f283178q;
        if (surface != null && r0Var3 != null) {
            r0Var3.J(surface, k0Var.f283179r);
        }
        return true;
    }

    @Override // com.tencent.pigeon.flutter_thumb_player.TPFlutterApi
    public boolean tpPlayerSetMediaProto(TPPlayerSetMediaProtoParams params) {
        o.g(params, "params");
        m2.j("MicroMsg.FlutterThumbPlayerPlugin", "tpPlayerSetMediaProto playerId:" + params.getPlayerId(), null);
        k0 k0Var = (k0) this.f299333e.get(Long.valueOf(params.getPlayerId()));
        if (k0Var == null) {
            return false;
        }
        kr2.a mediaType = kr2.a.values()[(int) params.getMediaType()];
        byte[] mediaProto = params.getMediaProto();
        o.g(mediaType, "mediaType");
        o.g(mediaProto, "mediaProto");
        String str = k0Var.f283171g;
        m2.j(str, "setMediaProto", null);
        k0Var.d();
        i0 i0Var = k0Var.f283183v;
        if (i0Var != null && !k0Var.f283177p) {
            k0Var.f283176o = new jr2.e(new WeakReference(k0Var), i0Var);
        }
        r0 r0Var = k0Var.f283175n;
        if (r0Var != null) {
            r0Var.G(new jr2.o(k0Var));
        }
        r0 r0Var2 = k0Var.f283175n;
        if (r0Var2 != null) {
            r0Var2.F(new jr2.p(k0Var));
        }
        r0 r0Var3 = k0Var.f283175n;
        if (r0Var3 != null) {
            r0Var3.f283214f0 = mediaType;
        }
        if (r0Var3 != null) {
            r0Var3.f283215g0 = mediaProto;
        }
        if (r0Var3 != null) {
            r0Var3.f432468k = true;
        }
        Surface surface = k0Var.f283178q;
        if (surface != null && r0Var3 != null) {
            r0Var3.J(surface, k0Var.f283179r);
        }
        if (params.getStartPlayPosition() > 0) {
            int startPlayPosition = (int) params.getStartPlayPosition();
            m2.j(str, "setPlayStartSeek:" + startPlayPosition, null);
            r0 r0Var4 = k0Var.f283175n;
            if (r0Var4 != null) {
                r0Var4.Q = startPlayPosition;
            }
        }
        return true;
    }

    @Override // com.tencent.pigeon.flutter_thumb_player.TPFlutterApi
    public boolean tpPlayerSetMute(TPPlayerSetMuteParams arg) {
        o.g(arg, "arg");
        m2.j("MicroMsg.FlutterThumbPlayerPlugin", "tpPlayerSetMute mute:" + arg.getMute(), null);
        k0 k0Var = (k0) this.f299333e.get(Long.valueOf(arg.getPlayerId()));
        if (k0Var == null) {
            return false;
        }
        k0Var.f(arg.getMute(), false);
        return true;
    }

    @Override // com.tencent.pigeon.flutter_thumb_player.TPFlutterApi
    public boolean tpPlayerSetPlayRange(TPPlayerSetPlayRangeParams arg) {
        o.g(arg, "arg");
        k0 k0Var = (k0) this.f299333e.get(Long.valueOf(arg.getPlayerId()));
        if (k0Var == null) {
            return false;
        }
        long startTimeMs = arg.getStartTimeMs();
        long endTimeMs = arg.getEndTimeMs();
        m2.j(k0Var.f283171g, "setPlayRange:[" + startTimeMs + ", " + endTimeMs + ']', null);
        r0 r0Var = k0Var.f283175n;
        if (r0Var == null) {
            return true;
        }
        r0Var.H(startTimeMs, endTimeMs);
        return true;
    }

    @Override // com.tencent.pigeon.flutter_thumb_player.TPFlutterApi
    public boolean tpPlayerSetStreamType(TPPlayerSetStreamTypeParams arg) {
        o.g(arg, "arg");
        m2.j("MicroMsg.FlutterThumbPlayerPlugin", "tpPlayerSetStreamType streamType:" + arg.getStreamType(), null);
        k0 k0Var = (k0) this.f299333e.get(Long.valueOf(arg.getPlayerId()));
        if (k0Var == null) {
            return false;
        }
        int streamType = (int) arg.getStreamType();
        r0 r0Var = k0Var.f283175n;
        if (r0Var == null) {
            return true;
        }
        r0Var.G = streamType;
        return true;
    }

    @Override // com.tencent.pigeon.flutter_thumb_player.TPFlutterApi
    public void tpPreload(TPPlayerPreloadParams params) {
        o.g(params, "params");
        FinderObject finderObject = new FinderObject();
        byte[] mediaProto = params.getMediaProto();
        if (mediaProto == null) {
            finderObject = null;
        } else {
            try {
                finderObject.parseFrom(mediaProto);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        if (finderObject == null) {
            m2.j("MicroMsg.FlutterThumbPlayerPlugin", "null finder object", null);
            return;
        }
        ((com.tencent.mm.plugin.finder.service.m2) ((d6) n0.c(d6.class))).da(finderObject, (int) params.getCommentScene(), 0);
    }

    @Override // com.tencent.pigeon.flutter_thumb_player.TPFlutterApi
    public boolean tpRelease(long j16) {
        m2.j("MicroMsg.FlutterThumbPlayerPlugin", "tpRelease playerId:" + j16, null);
        HashMap map = this.f299333e;
        k0 k0Var = (k0) map.get(Long.valueOf(j16));
        if (k0Var == null) {
            return false;
        }
        k0Var.e();
        map.remove(Long.valueOf(j16));
        return true;
    }

    @Override // com.tencent.pigeon.flutter_thumb_player.TPFlutterApi
    public boolean tpRemoveEffect(TPPlayerRenderEffect arg) {
        o.g(arg, "arg");
        k0 k0Var = (k0) this.f299333e.get(Long.valueOf(arg.getPlayerId()));
        if (k0Var == null) {
            return false;
        }
        y yVar = (y) k0Var.f283180s.get(Long.valueOf(arg.getEffectId()));
        if (yVar == null) {
            return false;
        }
        k0Var.f283174m.f316957b.o(yVar);
        return true;
    }

    @Override // com.tencent.pigeon.flutter_thumb_player.TPFlutterApi
    public boolean tpSetOnFirstFrameRenderedListener(long j16) {
        k0 k0Var = (k0) this.f299333e.get(Long.valueOf(j16));
        if (k0Var == null) {
            return false;
        }
        k0Var.f283186y = new x(j16, k0Var);
        r0 r0Var = k0Var.f283175n;
        if (r0Var == null) {
            return true;
        }
        r0Var.E(new jr2.y(k0Var));
        return true;
    }

    @Override // com.tencent.pigeon.flutter_thumb_player.TPFlutterApi
    public boolean tpSetOnPlayerHideBufferingListener(long j16) {
        k0 k0Var = (k0) this.f299333e.get(Long.valueOf(j16));
        if (k0Var == null) {
            return false;
        }
        k0Var.A = new jr2.r(k0Var, j16);
        r0 r0Var = k0Var.f283175n;
        if (r0Var == null) {
            return true;
        }
        r0Var.f432480w = new s(k0Var);
        return true;
    }

    @Override // com.tencent.pigeon.flutter_thumb_player.TPFlutterApi
    public boolean tpSetOnPlayerShowBufferingListener(long j16) {
        k0 k0Var = (k0) this.f299333e.get(Long.valueOf(j16));
        if (k0Var == null) {
            return false;
        }
        k0Var.f283187z = new u(k0Var, j16);
        r0 r0Var = k0Var.f283175n;
        if (r0Var == null) {
            return true;
        }
        r0Var.f432479v = new jr2.v(k0Var);
        return true;
    }

    @Override // com.tencent.pigeon.flutter_thumb_player.TPFlutterApi
    public boolean tpSetOnPlayerStateChangeListener(long j16) {
        k0 k0Var = (k0) this.f299333e.get(Long.valueOf(j16));
        if (k0Var == null) {
            return false;
        }
        k0Var.B = new e0(k0Var, j16);
        r0 r0Var = k0Var.f283175n;
        if (r0Var == null) {
            return true;
        }
        r0Var.L = new jr2.f0(k0Var);
        return true;
    }

    @Override // com.tencent.pigeon.flutter_thumb_player.TPFlutterApi
    public boolean tpSetOnPreparedListener(long j16) {
        k0 k0Var = (k0) this.f299333e.get(Long.valueOf(j16));
        if (k0Var == null) {
            return false;
        }
        k0Var.f283181t = new a0(j16, k0Var);
        return true;
    }

    @Override // com.tencent.pigeon.flutter_thumb_player.TPFlutterApi
    public boolean tpSetPlayCompletedListener(long j16) {
        k0 k0Var = (k0) this.f299333e.get(Long.valueOf(j16));
        if (k0Var == null) {
            return false;
        }
        k0Var.f283184w = new h0(j16, k0Var);
        return false;
    }

    @Override // com.tencent.pigeon.flutter_thumb_player.TPFlutterApi
    public boolean tpSetPlaySpeed(long j16, double d16) {
        k0 k0Var = (k0) this.f299333e.get(Long.valueOf(j16));
        if (k0Var == null) {
            return false;
        }
        r0 r0Var = k0Var.f283175n;
        if (r0Var == null) {
            return true;
        }
        float f16 = (float) d16;
        r0Var.f432470m = f16;
        c cVar = r0Var.f432460c;
        if (cVar == null) {
            return true;
        }
        cVar.setPlaySpeedRatio(f16);
        return true;
    }

    @Override // com.tencent.pigeon.flutter_thumb_player.TPFlutterApi
    public boolean tpSetProgressListener(long j16) {
        k0 k0Var = (k0) this.f299333e.get(Long.valueOf(j16));
        if (k0Var == null) {
            return false;
        }
        r0 r0Var = k0Var.f283175n;
        if (r0Var != null) {
            r0Var.I(new j0(j16, k0Var), 400L);
        }
        k0Var.f283185x = new c0(j16, k0Var);
        return true;
    }

    @Override // com.tencent.pigeon.flutter_thumb_player.TPFlutterApi
    public boolean tpStop(long j16) {
        m2.j("MicroMsg.FlutterThumbPlayerPlugin", "tpStop playerId:" + j16, null);
        k0 k0Var = (k0) this.f299333e.get(Long.valueOf(j16));
        if (k0Var == null) {
            return false;
        }
        m2.j(k0Var.f283171g, "stop", null);
        k0Var.f283179r = false;
        r0 r0Var = k0Var.f283175n;
        if (r0Var != null) {
            r0Var.stop();
        }
        jr2.e eVar = k0Var.f283176o;
        if (eVar == null) {
            return true;
        }
        v.V(new jr2.b(eVar));
        return true;
    }

    @Override // com.tencent.pigeon.flutter_thumb_player.TPFlutterApi
    public boolean tpUpdateDisplaySize(TPPlayerUpdateSizeParams arg) {
        o.g(arg, "arg");
        m2.j("MicroMsg.FlutterThumbPlayerPlugin", "tpUpdateDisplaySize playerId:" + arg.getPlayerId() + ", width:" + arg.getWidth() + ", height:" + arg.getHeight(), null);
        k0 k0Var = (k0) this.f299333e.get(Long.valueOf(arg.getPlayerId()));
        if (k0Var == null) {
            return false;
        }
        int width = (int) arg.getWidth();
        int height = (int) arg.getHeight();
        m2.j(k0Var.f283171g, "updateRenderSize: [" + width + ',' + height + ']', null);
        k0Var.f283174m.i(width, height);
        return true;
    }

    @Override // com.tencent.pigeon.flutter_thumb_player.TPFlutterApi
    public boolean tpUpdateEffect(TPPlayerRenderEffect arg) {
        o.g(arg, "arg");
        k0 k0Var = (k0) this.f299333e.get(Long.valueOf(arg.getPlayerId()));
        if (k0Var == null) {
            return false;
        }
        return true;
    }
}
