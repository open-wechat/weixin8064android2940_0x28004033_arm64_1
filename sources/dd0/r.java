package dd0;

import android.animation.ValueAnimator;
import android.graphics.SurfaceTexture;
import com.tencent.pigeon.flutter_pag.FlutterPAGInfo;
import io.flutter.Log;
import io.flutter.view.TextureRegistry;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f210166d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FlutterPAGInfo f210167e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(t tVar, FlutterPAGInfo flutterPAGInfo, Continuation continuation) {
        super(2, continuation);
        this.f210166d = tVar;
        this.f210167e = flutterPAGInfo;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f210166d, this.f210167e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        t tVar = this.f210166d;
        SurfaceTexture surfaceTexture = tVar.f210181j;
        f0 f0Var = f0.f319900a;
        if (surfaceTexture == null) {
            return f0Var;
        }
        tVar.f210182k = tVar.f210173b.registerSurfaceTexture(surfaceTexture);
        if (this.f210167e.getAutoPlay()) {
            Log.d(tVar.f210175d, "startPlay: ");
            long j16 = tVar.f210186o;
            ValueAnimator valueAnimator = tVar.f210187p;
            valueAnimator.setCurrentPlayTime(j16);
            tVar.f210184m = false;
            valueAnimator.start();
        }
        TextureRegistry.SurfaceTextureEntry surfaceTextureEntry = tVar.f210182k;
        if (surfaceTextureEntry != null) {
            surfaceTextureEntry.setOnFrameConsumedListener(new q(tVar));
        }
        return f0Var;
    }
}
