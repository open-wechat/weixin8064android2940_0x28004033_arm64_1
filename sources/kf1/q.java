package kf1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.ting.AsyncResult;
import kotlin.Result;
import pp2.xa;
import wq4.k92;
import wq4.ns0;

/* loaded from: classes8.dex */
public final class q implements xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f289065d;

    public q(di5.l lVar) {
        this.f289065d = lVar;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        k92 req = (k92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        int integer = ret.getInteger(1);
        di5.l lVar = this.f289065d;
        if (integer == 0) {
            m2.j("FlutterBizAudioInteractPlugin", "black list succ", null);
            Result.Companion companion = Result.INSTANCE;
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(new AsyncResult(0L, "", new byte[0]))));
        } else {
            m2.j("FlutterBizAudioInteractPlugin", "black list failed", null);
            Result.Companion companion2 = Result.INSTANCE;
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(new AsyncResult(1L, "", new byte[0]))));
        }
    }
}
