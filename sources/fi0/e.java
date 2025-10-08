package fi0;

import android.content.Context;
import com.tencent.mm.live.core.core.trtc.screencast.LiveScreenCastForegroundService;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f229437d;

    /* renamed from: e */
    public final /* synthetic */ h f229438e;

    /* renamed from: f */
    public final /* synthetic */ LiveScreenCastForegroundService f229439f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h hVar, LiveScreenCastForegroundService liveScreenCastForegroundService, Continuation continuation) {
        super(2, continuation);
        this.f229438e = hVar;
        this.f229439f = liveScreenCastForegroundService;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f229438e, this.f229439f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        List list;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f229437d;
        h hVar = this.f229438e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            s sVar = s.f229504a;
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            this.f229437d = 1;
            obj = sVar.a(context, hVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        LiveScreenCastForegroundService liveScreenCastForegroundService = this.f229439f;
        if (zBooleanValue) {
            liveScreenCastForegroundService.f64563d = hVar;
            if (hVar != null && (list = hVar.f229453l) != null) {
                list.add(liveScreenCastForegroundService.f64565f);
            }
        } else {
            m2.j("FinderLiveScreenCastForegroundService", "#onStartCommand workingRecorder is null", null);
            liveScreenCastForegroundService.stopSelf();
        }
        return f0.f319900a;
    }
}
