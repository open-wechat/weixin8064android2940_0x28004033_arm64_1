package wr0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f416739d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(n nVar, Continuation continuation) {
        super(2, continuation);
        this.f416739d = nVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f416739d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.j("MicroMsg.AIGC.AIMediaGeneratePollingTask", "handleBypEvent state:" + this.f416739d.f416751d, null);
        int iOrdinal = this.f416739d.f416751d.ordinal();
        f0 f0Var = f0.f319900a;
        switch (iOrdinal) {
            case 2:
            case 3:
                d dVar = this.f416739d.f416753f;
                String str = dVar != null ? dVar.f416720b : null;
                if (str == null || str.length() == 0) {
                    m2.e("MicroMsg.AIGC.AIMediaGeneratePollingTask", "handleBypEvent - taskId is null", null);
                    return f0Var;
                }
                n.a(this.f416739d, str, null, false);
                break;
            case 0:
            case 1:
            case 4:
            case 5:
            case 6:
            case 7:
            default:
                return f0Var;
        }
    }
}
