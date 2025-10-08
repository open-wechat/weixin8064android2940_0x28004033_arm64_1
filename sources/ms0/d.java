package ms0;

import di5.p;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes6.dex */
public final class d extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f306472d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q2 f306473e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f306474f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(q2 q2Var, List list, Continuation continuation) {
        super(2, continuation);
        this.f306473e = q2Var;
        this.f306474f = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f306473e, this.f306474f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00b3  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws org.json.JSONException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 398
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ms0.d.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
