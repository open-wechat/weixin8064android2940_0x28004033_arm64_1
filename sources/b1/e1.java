package b1;

import kotlin.coroutines.Continuation;
import x0.p2;

/* loaded from: classes12.dex */
public final class e1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f10639d;

    /* renamed from: e */
    public Object f10640e;

    /* renamed from: f */
    public Object f10641f;

    /* renamed from: g */
    public float f10642g;

    /* renamed from: h */
    public float f10643h;

    /* renamed from: i */
    public int f10644i;

    /* renamed from: m */
    public int f10645m;

    /* renamed from: n */
    public /* synthetic */ Object f10646n;

    /* renamed from: o */
    public final /* synthetic */ r1 f10647o;

    /* renamed from: p */
    public final /* synthetic */ int f10648p;

    /* renamed from: q */
    public final /* synthetic */ int f10649q;

    /* renamed from: r */
    public final /* synthetic */ int f10650r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(r1 r1Var, int i16, int i17, int i18, Continuation continuation) {
        super(2, continuation);
        this.f10647o = r1Var;
        this.f10648p = i16;
        this.f10649q = i17;
        this.f10650r = i18;
    }

    public static final boolean a(boolean z16, r1 r1Var, int i16, int i17) {
        return !z16 ? r1Var.d() >= i16 && (r1Var.d() != i16 || r1Var.e() >= i17) : r1Var.d() <= i16 && (r1Var.d() != i16 || r1Var.e() <= i17);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        e1 e1Var = new e1(this.f10647o, this.f10648p, this.f10649q, this.f10650r, continuation);
        e1Var.f10646n = obj;
        return e1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e1) create((p2) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x009f A[Catch: e -> 0x01b9, TryCatch #3 {e -> 0x01b9, blocks: (B:128:0x0097, B:130:0x009f, B:132:0x00a9, B:136:0x00be, B:140:0x00cd, B:147:0x00ed, B:154:0x0136, B:158:0x013f), top: B:203:0x0097 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0197 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0234 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:168:0x0198 -> B:205:0x019e). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r36) {
        /*
            Method dump skipped, instructions count: 577
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.e1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
