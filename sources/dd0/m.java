package dd0;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.LruCache;
import io.flutter.Log;
import io.flutter.view.TextureRegistry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.libpag.PAGFile;
import org.libpag.PAGImage;
import org.libpag.PAGLayer;
import org.libpag.PAGPlayer;
import org.libpag.PAGSolidLayer;
import org.libpag.PAGText;

/* loaded from: classes12.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f210153d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f210154e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f210155f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h0 f210156g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h0 f210157h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.l f210158i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(t tVar, h0 h0Var, h0 h0Var2, h0 h0Var3, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f210154e = tVar;
        this.f210155f = h0Var;
        this.f210156g = h0Var2;
        this.f210157h = h0Var3;
        this.f210158i = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f210154e, this.f210155f, this.f210156g, this.f210157h, this.f210158i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        PAGLayer[] layersByName;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f210153d;
        t tVar = this.f210154e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            q2 q2Var = tVar.f210194w;
            if (q2Var != null) {
                this.f210153d = 1;
                if (((b3) q2Var).S(this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Log.i(tVar.f210175d, tVar + ", flush");
        Iterator it = ((Iterable) this.f210155f.f292782d).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            oh5.l lVar = (oh5.l) it.next();
            PAGFile pAGFile = tVar.f210178g;
            if (pAGFile != null && (layersByName = pAGFile.getLayersByName((String) lVar.f319907d)) != null) {
                for (PAGLayer pAGLayer : layersByName) {
                    if (pAGLayer instanceof PAGSolidLayer) {
                        ((PAGSolidLayer) pAGLayer).setSolidColor(((Number) lVar.f319908e).intValue());
                    }
                }
            }
        }
        for (oh5.l lVar2 : (Iterable) this.f210156g.f292782d) {
            PAGFile pAGFile2 = tVar.f210178g;
            if (pAGFile2 != null) {
                int iIntValue = ((Number) lVar2.f319907d).intValue();
                String filePath = (String) lVar2.f319908e;
                kotlin.jvm.internal.o.g(filePath, "filePath");
                LruCache lruCache = tVar.f210176e;
                Bitmap bitmapDecodeFile = (Bitmap) lruCache.get(filePath);
                if (bitmapDecodeFile == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(filePath);
                    Object obj2 = new Object();
                    Collections.reverse(arrayList);
                    ie0.a.d(obj2, arrayList.toArray(), "com/tencent/mm/flutter/plugin/FlutterPAGViewController", "getBitmap", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;)Landroid/graphics/Bitmap;");
                    bitmapDecodeFile = BitmapFactory.decodeFile((String) arrayList.get(0));
                    ie0.a.e(obj2, bitmapDecodeFile, "com/tencent/mm/flutter/plugin/FlutterPAGViewController", "getBitmap", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;)Landroid/graphics/Bitmap;");
                    if (bitmapDecodeFile != null) {
                        lruCache.put(filePath, bitmapDecodeFile);
                    }
                }
                pAGFile2.replaceImage(iIntValue, PAGImage.FromBitmap(bitmapDecodeFile));
            }
        }
        for (oh5.l lVar3 : (Iterable) this.f210157h.f292782d) {
            PAGFile pAGFile3 = tVar.f210178g;
            if (pAGFile3 != null) {
                pAGFile3.replaceText(((Number) lVar3.f319907d).intValue(), (PAGText) lVar3.f319908e);
            }
        }
        if (!tVar.f210187p.isRunning()) {
            PAGPlayer pAGPlayer = tVar.f210177f;
            if (pAGPlayer != null) {
                pAGPlayer.setProgress(tVar.f210185n);
            }
            PAGPlayer pAGPlayer2 = tVar.f210177f;
            if (pAGPlayer2 != null) {
                pAGPlayer2.flush();
            }
        }
        TextureRegistry.SurfaceTextureEntry surfaceTextureEntry = tVar.f210182k;
        this.f210158i.invoke(new Long(surfaceTextureEntry != null ? surfaceTextureEntry.id() : 0L));
        Log.i(tVar.f210175d, tVar + ", flush end");
        return f0.f319900a;
    }
}
