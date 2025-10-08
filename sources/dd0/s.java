package dd0;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.tencent.pigeon.flutter_pag.FlutterPAGInfo;
import io.flutter.Log;
import io.flutter.view.TextureRegistry;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.libpag.PAGFile;
import org.libpag.PAGPlayer;
import org.libpag.PAGSurface;

/* loaded from: classes12.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f210168d;

    /* renamed from: e */
    public final /* synthetic */ t f210169e;

    /* renamed from: f */
    public final /* synthetic */ FlutterPAGInfo f210170f;

    /* renamed from: g */
    public final /* synthetic */ di5.l f210171g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar, FlutterPAGInfo flutterPAGInfo, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f210169e = tVar;
        this.f210170f = flutterPAGInfo;
        this.f210171g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f210169e, this.f210170f, this.f210171g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        PAGPlayer pAGPlayer;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f210168d;
        t tVar = this.f210169e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            tVar.f210181j = new SurfaceTexture(0);
            FlutterPAGInfo flutterPAGInfo = this.f210170f;
            int repeatCount = (int) flutterPAGInfo.getRepeatCount();
            ValueAnimator valueAnimator = tVar.f210187p;
            valueAnimator.setRepeatCount(repeatCount);
            double width = flutterPAGInfo.getWidth();
            double height = flutterPAGInfo.getHeight();
            tVar.f210189r = (int) width;
            tVar.f210190s = (int) height;
            String pagPath = flutterPAGInfo.getFilepath();
            boolean zIsFromAsset = flutterPAGInfo.isFromAsset();
            kotlin.jvm.internal.o.g(pagPath, "pagPath");
            tVar.f210178g = null;
            if (zIsFromAsset) {
                tVar.f210178g = PAGFile.Load(tVar.f210172a.getAssets(), pagPath);
            } else {
                tVar.f210178g = PAGFile.Load(pagPath);
            }
            PAGFile pAGFile = tVar.f210178g;
            tVar.f210188q = pAGFile != null ? pAGFile.duration() : 0L;
            SurfaceTexture surfaceTexture = tVar.f210181j;
            if (surfaceTexture != null) {
                surfaceTexture.setDefaultBufferSize(tVar.f210189r, tVar.f210190s);
            }
            PAGSurface pAGSurface = tVar.f210179h;
            if (pAGSurface != null) {
                pAGSurface.freeCache();
            }
            PAGSurface pAGSurface2 = tVar.f210179h;
            if (pAGSurface2 != null) {
                pAGSurface2.release();
            }
            tVar.f210179h = null;
            tVar.f210177f = new PAGPlayer();
            tVar.f210179h = PAGSurface.FromSurfaceTexture(tVar.f210181j, null);
            PAGPlayer pAGPlayer2 = tVar.f210177f;
            if (pAGPlayer2 != null) {
                pAGPlayer2.setComposition(tVar.f210178g);
            }
            PAGPlayer pAGPlayer3 = tVar.f210177f;
            if (pAGPlayer3 != null) {
                pAGPlayer3.setSurface(tVar.f210179h);
            }
            FlutterPAGInfo flutterPAGInfo2 = tVar.f210180i;
            Double dValueOf = flutterPAGInfo2 != null ? Double.valueOf(flutterPAGInfo2.getMaxFrameRate()) : null;
            if (dValueOf != null && dValueOf.doubleValue() > 0.0d && (pAGPlayer = tVar.f210177f) != null) {
                pAGPlayer.setMaxFrameRate((float) dValueOf.doubleValue());
            }
            valueAnimator.setDuration((long) ((tVar.f210188q / 1000) / tVar.f210191t));
            Log.i(tVar.f210175d, "reset width:" + tVar.f210189r + ", height:" + tVar.f210190s + ", duration:" + tVar.f210188q);
            SurfaceTexture surfaceTexture2 = tVar.f210181j;
            kotlin.jvm.internal.o.d(surfaceTexture2);
            Surface surface = new Surface(surfaceTexture2);
            Canvas canvasLockHardwareCanvas = surface.lockHardwareCanvas();
            canvasLockHardwareCanvas.drawARGB(0, 0, 0, 0);
            surface.unlockCanvasAndPost(canvasLockHardwareCanvas);
            surface.release();
            x0 x0Var = tVar.f210192u;
            o0 o0Var = p1.f293214a;
            q2 q2VarD = kotlinx.coroutines.l.d(x0Var, b0.f293133a, null, new r(tVar, flutterPAGInfo, null), 2, null);
            this.f210168d = 1;
            if (((b3) q2VarD).S(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        TextureRegistry.SurfaceTextureEntry surfaceTextureEntry = tVar.f210182k;
        this.f210171g.invoke(new Long(surfaceTextureEntry != null ? surfaceTextureEntry.id() : 0L));
        return f0.f319900a;
    }
}
