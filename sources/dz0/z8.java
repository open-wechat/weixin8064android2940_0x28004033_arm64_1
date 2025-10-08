package dz0;

import android.app.Activity;
import com.tencent.pigeon.weapm.FlutterStartUpTransitionReportInfo;
import com.tencent.pigeon.weapm.WeAPMApi;
import io.flutter.Log;
import io.flutter.embedding.engine.EngineDataReportListener;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.embedding.engine.systemchannels.StatChannel;
import io.flutter.plugin.common.BinaryMessenger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes12.dex */
public final class z8 implements WeAPMApi, FlutterPlugin, ActivityAware, EngineDataReportListener {

    /* renamed from: d */
    public final long f217550d;

    /* renamed from: e */
    public final long f217551e;

    /* renamed from: f */
    public FlutterEngine f217552f;

    /* renamed from: g */
    public final List f217553g = new ArrayList();

    /* renamed from: h */
    public Activity f217554h;

    /* renamed from: i */
    public long f217555i;

    /* renamed from: m */
    public long f217556m;

    /* renamed from: n */
    public long f217557n;

    public z8(long j16, long j17) {
        this.f217550d = j16;
        this.f217551e = j17;
    }

    @Override // com.tencent.pigeon.weapm.WeAPMApi
    public long getBindFlutterInstanceMills() {
        return this.f217555i;
    }

    @Override // com.tencent.pigeon.weapm.WeAPMApi
    public void getDartVMMemoryInfo(di5.l callback) {
        StatChannel statChannel;
        kotlin.jvm.internal.o.g(callback, "callback");
        ((ArrayList) this.f217553g).add(callback);
        FlutterEngine flutterEngine = this.f217552f;
        if (flutterEngine == null || (statChannel = flutterEngine.getStatChannel()) == null) {
            return;
        }
        statChannel.reportMemoryUsage();
    }

    @Override // com.tencent.pigeon.weapm.WeAPMApi
    public long getFlutterEngineCreateFinishMills() {
        return this.f217551e;
    }

    @Override // com.tencent.pigeon.weapm.WeAPMApi
    public long getFlutterEngineCreateStartMills() {
        return this.f217550d;
    }

    @Override // com.tencent.pigeon.weapm.WeAPMApi
    public long getNativeFirstPointerDownMills() {
        return 0L;
    }

    @Override // com.tencent.pigeon.weapm.WeAPMApi
    public long getNativeFirstScrollMills() {
        return 0L;
    }

    @Override // com.tencent.pigeon.weapm.WeAPMApi
    public long getPageEnterMills() {
        return this.f217557n;
    }

    @Override // com.tencent.pigeon.weapm.WeAPMApi
    public long getSnapshotRenderMills() {
        return 0L;
    }

    @Override // com.tencent.pigeon.weapm.WeAPMApi
    public FlutterStartUpTransitionReportInfo getTransitionReportInfo() {
        return new FlutterStartUpTransitionReportInfo(this.f217556m, 0L, 0L);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        this.f217554h = p06.getActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        WeAPMApi.Companion companion = WeAPMApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        WeAPMApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        FlutterEngine flutterEngine = binding.getFlutterEngine();
        this.f217552f = flutterEngine;
        if (flutterEngine != null) {
            flutterEngine.addDataReportListener(this);
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        this.f217554h = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.f217554h = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        this.f217552f = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        this.f217554h = p06.getActivity();
    }

    @Override // io.flutter.embedding.engine.EngineDataReportListener
    public void onReportJSON(byte[] bArr) {
        List<di5.l> list = this.f217553g;
        try {
            kotlin.jvm.internal.o.d(bArr);
            Charset UTF_8 = StandardCharsets.UTF_8;
            kotlin.jvm.internal.o.f(UTF_8, "UTF_8");
            String str = new String(bArr, UTF_8);
            Log.d("MicroMsg.FlutterAPMPlugin", "onReportJSON: ".concat(str));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((di5.l) it.next()).invoke(Result.m310boximpl(Result.m311constructorimpl(str)));
            }
        } catch (Exception e16) {
            Log.e("MicroMsg.FlutterAPMPlugin", "parse json sys err:" + e16);
            for (di5.l lVar : list) {
                Result.Companion companion = Result.INSTANCE;
                lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(e16))));
            }
        }
        ((ArrayList) list).clear();
    }
}
