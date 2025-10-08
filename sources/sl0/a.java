package sl0;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes7.dex */
public final class a extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public long f357070d;

    /* renamed from: e, reason: collision with root package name */
    public int f357071e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f357072f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c f357073g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(boolean z16, c cVar, Continuation continuation) {
        super(2, continuation);
        this.f357072f = z16;
        this.f357073g = cVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f357072f, this.f357073g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        long jElapsedRealtime;
        long j16;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f357071e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb6 = new StringBuilder("preOpenCamera:");
            boolean z16 = this.f357072f;
            sb6.append(z16);
            sb6.append(' ');
            c cVar = this.f357073g;
            sb6.append(cVar.f357097e);
            m2.j("MicroMsg.Camera.CameraKit", sb6.toString(), null);
            boolean z17 = x8.f182599a;
            jElapsedRealtime = SystemClock.elapsedRealtime();
            vl0.i iVar = cVar.f357097e;
            if (iVar != null) {
                Boolean boolValueOf = Boolean.valueOf(z16);
                this.f357070d = jElapsedRealtime;
                this.f357071e = 1;
                if (iVar.p(boolValueOf, this) == aVar) {
                    return aVar;
                }
                j16 = jElapsedRealtime;
            }
            StringBuilder sb7 = new StringBuilder("preOpenCamera cost:");
            boolean z18 = x8.f182599a;
            sb7.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
            m2.j("MicroMsg.Camera.CameraKit", sb7.toString(), null);
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j16 = this.f357070d;
        ResultKt.throwOnFailure(obj);
        jElapsedRealtime = j16;
        StringBuilder sb72 = new StringBuilder("preOpenCamera cost:");
        boolean z182 = x8.f182599a;
        sb72.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
        m2.j("MicroMsg.Camera.CameraKit", sb72.toString(), null);
        return oh5.f0.f319900a;
    }
}
