package xh3;

import android.os.HandlerThread;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.r f423824d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f423825e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(di5.r rVar, f0 f0Var) {
        super(4);
        this.f423824d = rVar;
        this.f423825e = f0Var;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        String mixVideo = (String) obj;
        String mixThumb = (String) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        int iIntValue = ((Number) obj4).intValue();
        kotlin.jvm.internal.o.g(mixVideo, "mixVideo");
        kotlin.jvm.internal.o.g(mixThumb, "mixThumb");
        di5.r rVar = this.f423824d;
        if (rVar != null) {
            rVar.E(mixVideo, mixThumb, Boolean.valueOf(zBooleanValue), Integer.valueOf(iIntValue));
        }
        f0 f0Var = this.f423825e;
        HandlerThread handlerThread = f0Var.f423857z;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        m2.j("MicroMsg.Media.VideoMixer", "[onFinish] quit mixThread=" + f0Var.f423857z, null);
        f0Var.f423833b = null;
        return oh5.f0.f319900a;
    }
}
