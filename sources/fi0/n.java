package fi0;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f229478d;

    /* renamed from: e */
    public Object f229479e;

    /* renamed from: f */
    public Object f229480f;

    /* renamed from: g */
    public Object f229481g;

    /* renamed from: h */
    public int f229482h;

    /* renamed from: i */
    public int f229483i;

    /* renamed from: m */
    public /* synthetic */ Object f229484m;

    /* renamed from: n */
    public final /* synthetic */ h0 f229485n;

    /* renamed from: o */
    public final /* synthetic */ h f229486o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(h0 h0Var, h hVar, Continuation continuation) {
        super(2, continuation);
        this.f229485n = h0Var;
        this.f229486o = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        n nVar = new n(this.f229485n, this.f229486o, continuation);
        nVar.f229484m = obj;
        return nVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Path cross not found for [B:95:0x00c7, B:107:0x00e8], limit reached: 69 */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00aa  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:120:0x0137 -> B:122:0x013a). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fi0.n.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
