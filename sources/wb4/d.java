package wb4;

import android.media.MediaCodec;
import di5.p;
import java.io.IOException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.c0;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class d extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f390384d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f390385e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f390386f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f390387g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(c0 c0Var, j jVar, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f390384d = c0Var;
        this.f390385e = jVar;
        this.f390386f = str;
        this.f390387g = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f390384d, this.f390385e, this.f390386f, this.f390387g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws MediaCodec.CryptoException, IOException {
        d dVar = (d) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        dVar.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x014a A[LOOP:0: B:22:0x00af->B:49:0x014a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x012d A[EDGE_INSN: B:86:0x012d->B:47:0x012d BREAK  A[LOOP:0: B:22:0x00af->B:49:0x014a], SYNTHETIC] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r28) throws android.media.MediaCodec.CryptoException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 422
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wb4.d.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
