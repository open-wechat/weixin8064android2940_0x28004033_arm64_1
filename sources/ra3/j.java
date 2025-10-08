package ra3;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import oh5.f0;

/* loaded from: classes9.dex */
public final class j implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f343827d;

    public j(n nVar) {
        this.f343827d = nVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object value = ((Result) obj).getValue();
        if (Result.m317isFailureimpl(value)) {
            this.f343827d.getClass();
            m2.n("MicroMsg.FlutterMusicPlayerPlugin", Result.m314exceptionOrNullimpl(value), "error happened", new Object[0]);
        }
        return f0.f319900a;
    }
}
