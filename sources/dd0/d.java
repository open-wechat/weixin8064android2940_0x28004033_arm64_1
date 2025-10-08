package dd0;

import android.animation.ValueAnimator;
import android.content.Context;
import com.tencent.pigeon.flutter_pag.FlutterPAGInfo;
import com.tencent.pigeon.flutter_pag.FlutterPAGText;
import com.tencent.pigeon.flutter_pag.PAGViewApi;
import io.flutter.Log;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.view.TextureRegistry;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;
import org.libpag.PAGText;

/* loaded from: classes12.dex */
public final class d implements FlutterPlugin, PAGViewApi {

    /* renamed from: d, reason: collision with root package name */
    public TextureRegistry f210137d;

    /* renamed from: e, reason: collision with root package name */
    public BinaryMessenger f210138e;

    /* renamed from: f, reason: collision with root package name */
    public Context f210139f;

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f210140g = new HashMap();

    @Override // com.tencent.pigeon.flutter_pag.PAGViewApi
    public void create(FlutterPAGInfo info, di5.l callback) {
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(callback, "callback");
        Context context = this.f210139f;
        kotlin.jvm.internal.o.d(context);
        TextureRegistry textureRegistry = this.f210137d;
        kotlin.jvm.internal.o.d(textureRegistry);
        BinaryMessenger binaryMessenger = this.f210138e;
        kotlin.jvm.internal.o.d(binaryMessenger);
        t tVar = new t(context, textureRegistry, binaryMessenger, info.getPagId());
        this.f210140g.put(Long.valueOf(info.getPagId()), tVar);
        a aVar = new a(callback);
        tVar.f210180i = info;
        tVar.f210191t = info.getPlaySpeed();
        tVar.f210194w = kotlinx.coroutines.l.d(tVar.f210192u, tVar.f210193v, null, new s(tVar, info, aVar, null), 2, null);
    }

    @Override // com.tencent.pigeon.flutter_pag.PAGViewApi
    public void flush(long j16, di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        t tVar = (t) this.f210140g.get(Long.valueOf(j16));
        if (tVar == null) {
            return;
        }
        kotlinx.coroutines.l.d(y0.b(), p1.f293216c, null, new c(tVar, callback, null), 2, null);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        kotlin.jvm.internal.o.g(flutterPluginBinding, "flutterPluginBinding");
        PAGViewApi.Companion companion = PAGViewApi.INSTANCE;
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        PAGViewApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        this.f210138e = flutterPluginBinding.getBinaryMessenger();
        this.f210137d = flutterPluginBinding.getTextureRegistry();
        this.f210139f = flutterPluginBinding.getApplicationContext();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        kotlin.jvm.internal.o.g(flutterPluginBinding, "flutterPluginBinding");
        PAGViewApi.Companion companion = PAGViewApi.INSTANCE;
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        PAGViewApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        this.f210137d = null;
        this.f210138e = null;
        this.f210139f = null;
        HashMap map = this.f210140g;
        Collection collectionValues = map.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((t) it.next()).a();
        }
        map.clear();
    }

    @Override // com.tencent.pigeon.flutter_pag.PAGViewApi
    public void pagViewRelease(long j16) {
        Log.i("MicroMsg.FlutterPAGPlugin", "pagViewRelease pagId:" + j16);
        HashMap map = this.f210140g;
        t tVar = (t) map.get(Long.valueOf(j16));
        if (tVar == null) {
            return;
        }
        tVar.a();
        map.remove(Long.valueOf(j16));
    }

    @Override // com.tencent.pigeon.flutter_pag.PAGViewApi
    public boolean pagViewStartPlay(long j16) {
        Log.i("MicroMsg.FlutterPAGPlugin", "pagViewStartPlay pagId:" + j16);
        t tVar = (t) this.f210140g.get(Long.valueOf(j16));
        if (tVar == null) {
            return false;
        }
        Log.d(tVar.f210175d, "startPlay: ");
        long j17 = tVar.f210186o;
        ValueAnimator valueAnimator = tVar.f210187p;
        valueAnimator.setCurrentPlayTime(j17);
        tVar.f210184m = false;
        valueAnimator.start();
        return true;
    }

    @Override // com.tencent.pigeon.flutter_pag.PAGViewApi
    public boolean pagViewStop(long j16) {
        Log.i("MicroMsg.FlutterPAGPlugin", "pagViewStop pagId:" + j16);
        t tVar = (t) this.f210140g.get(Long.valueOf(j16));
        if (tVar == null) {
            return false;
        }
        Log.d(tVar.f210175d, "stop: ");
        ValueAnimator valueAnimator = tVar.f210187p;
        tVar.f210186o = valueAnimator.getCurrentPlayTime();
        tVar.f210184m = true;
        valueAnimator.cancel();
        return true;
    }

    @Override // com.tencent.pigeon.flutter_pag.PAGViewApi
    public boolean replaceImage(long j16, long j17, String filepath) {
        kotlin.jvm.internal.o.g(filepath, "filepath");
        t tVar = (t) this.f210140g.get(Long.valueOf(j16));
        if (tVar == null) {
            return false;
        }
        int i16 = (int) j17;
        Log.i(tVar.f210175d, tVar + ", replaceImage");
        synchronized (tVar.f210197z) {
            tVar.f210197z.add(new oh5.l(Integer.valueOf(i16), filepath));
        }
        return true;
    }

    @Override // com.tencent.pigeon.flutter_pag.PAGViewApi
    public boolean replaceText(long j16, long j17, FlutterPAGText text) {
        kotlin.jvm.internal.o.g(text, "text");
        t tVar = (t) this.f210140g.get(Long.valueOf(j16));
        if (tVar == null) {
            return false;
        }
        int i16 = (int) j17;
        PAGText pAGText = new PAGText();
        pAGText.text = text.getText();
        Log.i(tVar.f210175d, tVar + ", replaceText");
        synchronized (tVar.A) {
            tVar.A.add(new oh5.l(Integer.valueOf(i16), pAGText));
        }
        return true;
    }

    @Override // com.tencent.pigeon.flutter_pag.PAGViewApi
    public void seek(long j16, long j17) {
        t tVar = (t) this.f210140g.get(Long.valueOf(j16));
        if (tVar == null) {
            return;
        }
        kotlinx.coroutines.l.d(tVar.f210192u, tVar.f210193v, null, new p(tVar, j17, null), 2, null);
    }

    @Override // com.tencent.pigeon.flutter_pag.PAGViewApi
    public boolean setSolidLayerColor(long j16, String name, long j17) {
        kotlin.jvm.internal.o.g(name, "name");
        t tVar = (t) this.f210140g.get(Long.valueOf(j16));
        if (tVar == null) {
            return false;
        }
        int i16 = (int) j17;
        synchronized (tVar.f210196y) {
            tVar.f210196y.add(new oh5.l(name, Integer.valueOf(i16)));
        }
        return true;
    }
}
