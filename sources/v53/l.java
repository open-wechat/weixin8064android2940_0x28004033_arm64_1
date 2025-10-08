package v53;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import zk5.w;

/* loaded from: classes4.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f378819d;

    /* renamed from: e */
    public Object f378820e;

    /* renamed from: f */
    public Object f378821f;

    /* renamed from: g */
    public Object f378822g;

    /* renamed from: h */
    public Object f378823h;

    /* renamed from: i */
    public Object f378824i;

    /* renamed from: m */
    public int f378825m;

    /* renamed from: n */
    public int f378826n;

    /* renamed from: o */
    public long f378827o;

    /* renamed from: p */
    public int f378828p;

    /* renamed from: q */
    public final /* synthetic */ p f378829q;

    /* renamed from: r */
    public final /* synthetic */ x0 f378830r;

    /* renamed from: s */
    public final /* synthetic */ w f378831s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p pVar, x0 x0Var, w wVar, Continuation continuation) {
        super(2, continuation);
        this.f378829q = pVar;
        this.f378830r = x0Var;
        this.f378831s = wVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f378829q, this.f378830r, this.f378831s, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:75:0x00bc, B:77:0x00c1], limit reached: 58 */
    /* JADX WARN: Path cross not found for [B:77:0x00c1, B:75:0x00bc], limit reached: 58 */
    /* JADX WARN: Path cross not found for [B:84:0x0136, B:87:0x0144], limit reached: 58 */
    /* JADX WARN: Path cross not found for [B:87:0x0144, B:84:0x0136], limit reached: 58 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00af A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00bc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x019f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x0152 -> B:91:0x0165). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 483
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v53.l.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
