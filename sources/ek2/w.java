package ek2;

import android.view.ViewConfiguration;
import com.tencent.mm.plugin.finder.replay.widget.FinderLiveReplaySeekbar;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f221940d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveReplaySeekbar f221941e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(FinderLiveReplaySeekbar finderLiveReplaySeekbar, Continuation continuation) {
        super(2, continuation);
        this.f221941e = finderLiveReplaySeekbar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(this.f221941e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f221940d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long doubleTapTimeout = ViewConfiguration.getDoubleTapTimeout();
            this.f221940d = 1;
            if (j1.b(doubleTapTimeout, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        FinderLiveReplaySeekbar finderLiveReplaySeekbar = this.f221941e;
        di5.l lVar = finderLiveReplaySeekbar.f118029i;
        if (lVar != null) {
            lVar.invoke(finderLiveReplaySeekbar.f118031n);
        }
        finderLiveReplaySeekbar.f118031n = null;
        return f0.f319900a;
    }
}
