package ft0;

import com.tencent.mm.sdk.platformtools.m2;
import j1.p4;
import j1.r4;
import j1.u2;
import java.util.Objects;
import v0.c0;
import x0.q1;

/* loaded from: classes12.dex */
public final class n implements q1 {

    /* renamed from: a, reason: collision with root package name */
    public final r f233349a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.l f233350b;

    /* renamed from: c, reason: collision with root package name */
    public final c0 f233351c;

    /* renamed from: d, reason: collision with root package name */
    public final v0.o f233352d;

    /* renamed from: e, reason: collision with root package name */
    public final u2 f233353e;

    public n(r layoutInfo, di5.l maximumFlingDistance, c0 decayAnimationSpec, v0.o springAnimationSpec) {
        kotlin.jvm.internal.o.g(layoutInfo, "layoutInfo");
        kotlin.jvm.internal.o.g(maximumFlingDistance, "maximumFlingDistance");
        kotlin.jvm.internal.o.g(decayAnimationSpec, "decayAnimationSpec");
        kotlin.jvm.internal.o.g(springAnimationSpec, "springAnimationSpec");
        this.f233349a = layoutInfo;
        this.f233350b = maximumFlingDistance;
        this.f233351c = decayAnimationSpec;
        this.f233352d = springAnimationSpec;
        this.f233353e = r4.c(null, null, 2, null);
    }

    public static final boolean b(n nVar, v0.n nVar2, s sVar, int i16, di5.l lVar) {
        nVar.getClass();
        ((Number) nVar2.c()).floatValue();
        Objects.toString(sVar);
        float fFloatValue = ((Number) nVar2.c()).floatValue();
        r rVar = nVar.f233349a;
        int iC = (fFloatValue <= 0.0f || sVar.a() != i16) ? (fFloatValue >= 0.0f || sVar.a() != i16 + (-1)) ? 0 : rVar.c(sVar.a() + 1) : rVar.c(sVar.a());
        if (iC == 0) {
            return false;
        }
        m2.j("SnapperFlingBehavior", "Scrolled past item. vel:" + ((Number) nVar2.c()).floatValue() + ", current item: " + sVar + "} target:" + i16, null);
        lVar.invoke(Float.valueOf((float) iC));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01cb  */
    @Override // x0.q1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(x0.p2 r19, float r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 509
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ft0.n.a(x0.p2, float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final float c(float f16) {
        r rVar = this.f233349a;
        if (f16 < 0.0f && !rVar.b()) {
            return f16;
        }
        if (f16 <= 0.0f || rVar.a()) {
            return 0.0f;
        }
        return f16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Integer, java.lang.Object, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(x0.p2 r25, ft0.s r26, int r27, float r28, boolean r29, kotlin.coroutines.Continuation r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 459
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ft0.n.d(x0.p2, ft0.s, int, float, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Integer, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(x0.p2 r26, ft0.s r27, int r28, float r29, kotlin.coroutines.Continuation r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ft0.n.e(x0.p2, ft0.s, int, float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void f(Integer num) {
        ((p4) this.f233353e).setValue(num);
    }
}
