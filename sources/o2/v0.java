package o2;

import java.util.Map;

/* loaded from: classes12.dex */
public final class v0 implements t0 {

    /* renamed from: a */
    public final int f316050a;

    /* renamed from: b */
    public final int f316051b;

    /* renamed from: c */
    public final Map f316052c;

    /* renamed from: d */
    public final /* synthetic */ int f316053d;

    /* renamed from: e */
    public final /* synthetic */ w0 f316054e;

    /* renamed from: f */
    public final /* synthetic */ di5.l f316055f;

    public v0(int i16, int i17, Map map, w0 w0Var, di5.l lVar) {
        this.f316053d = i16;
        this.f316054e = w0Var;
        this.f316055f = lVar;
        this.f316050a = i16;
        this.f316051b = i17;
        this.f316052c = map;
    }

    @Override // o2.t0
    public Map c() {
        return this.f316052c;
    }

    @Override // o2.t0
    public void e() {
        k1 k1Var = l1.f316007a;
        i3.s layoutDirection = this.f316054e.getLayoutDirection();
        int i16 = l1.f316009c;
        i3.s sVar = l1.f316008b;
        l1.f316009c = this.f316053d;
        l1.f316008b = layoutDirection;
        this.f316055f.invoke(k1Var);
        l1.f316009c = i16;
        l1.f316008b = sVar;
    }

    @Override // o2.t0
    public int getHeight() {
        return this.f316051b;
    }

    @Override // o2.t0
    public int getWidth() {
        return this.f316050a;
    }
}
