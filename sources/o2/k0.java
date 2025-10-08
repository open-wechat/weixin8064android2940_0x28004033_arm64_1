package o2;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes12.dex */
public final class k0 implements j2 {

    /* renamed from: d, reason: collision with root package name */
    public i3.s f315999d = i3.s.Rtl;

    /* renamed from: e, reason: collision with root package name */
    public float f316000e;

    /* renamed from: f, reason: collision with root package name */
    public float f316001f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p0 f316002g;

    public k0(p0 p0Var) {
        this.f316002g = p0Var;
    }

    @Override // i3.f
    public long A(long j16) {
        return i3.e.e(this, j16);
    }

    @Override // i3.f
    public long D(float f16) {
        return i3.e.f(this, f16);
    }

    @Override // i3.f
    public int J(float f16) {
        return i3.e.a(this, f16);
    }

    @Override // i3.f
    public float M(long j16) {
        return i3.e.d(this, j16);
    }

    @Override // i3.f
    public float Q(float f16) {
        return f16 * getDensity();
    }

    @Override // o2.w0
    public t0 R(int i16, int i17, Map alignmentLines, di5.l placementBlock) {
        kotlin.jvm.internal.o.g(alignmentLines, "alignmentLines");
        kotlin.jvm.internal.o.g(placementBlock, "placementBlock");
        return u0.a(this, i16, i17, alignmentLines, placementBlock);
    }

    public List b(Object obj, di5.p content) {
        kotlin.jvm.internal.o.g(content, "content");
        p0 p0Var = this.f316002g;
        p0Var.getClass();
        p0Var.b();
        q2.w wVar = p0Var.f316028a;
        q2.c0 c0Var = wVar.f332490o;
        if (!(c0Var == q2.c0.Measuring || c0Var == q2.c0.LayingOut)) {
            throw new IllegalStateException("subcompose can only be used inside the measure or layout blocks".toString());
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) p0Var.f316033f;
        Object objD = linkedHashMap.get(obj);
        if (objD == null) {
            objD = (q2.w) p0Var.f316035h.remove(obj);
            if (objD != null) {
                int i16 = p0Var.f316038k;
                if (!(i16 > 0)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                p0Var.f316038k = i16 - 1;
            } else {
                objD = p0Var.d(obj);
                if (objD == null) {
                    int i17 = p0Var.f316031d;
                    q2.w wVar2 = new q2.w(true);
                    wVar.f332492q = true;
                    wVar.t(i17, wVar2);
                    wVar.f332492q = false;
                    objD = wVar2;
                }
            }
            linkedHashMap.put(obj, objD);
        }
        q2.w wVar3 = (q2.w) objD;
        int iIndexOf = ((k1.f) wVar.l()).indexOf(wVar3);
        int i18 = p0Var.f316031d;
        if (iIndexOf < i18) {
            throw new IllegalArgumentException("Key " + obj + " was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.");
        }
        if (i18 != iIndexOf) {
            wVar.f332492q = true;
            wVar.B(iIndexOf, i18, 1);
            wVar.f332492q = false;
        }
        p0Var.f316031d++;
        p0Var.c(wVar3, obj, content);
        return wVar3.k();
    }

    @Override // i3.f
    public long d(long j16) {
        return i3.e.c(this, j16);
    }

    @Override // i3.f
    public float getDensity() {
        return this.f316000e;
    }

    @Override // i3.f
    public float getFontScale() {
        return this.f316001f;
    }

    @Override // o2.u
    public i3.s getLayoutDirection() {
        return this.f315999d;
    }

    @Override // i3.f
    public float r(int i16) {
        return i3.e.b(this, i16);
    }

    @Override // i3.f
    public float s(float f16) {
        return f16 / getDensity();
    }
}
