package ao0;

import com.tencent.maas.base.Vec2;

/* loaded from: classes6.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    public final float f8223a;

    /* renamed from: b, reason: collision with root package name */
    public final float f8224b;

    /* renamed from: c, reason: collision with root package name */
    public float f8225c;

    /* renamed from: d, reason: collision with root package name */
    public final Vec2 f8226d = new Vec2(0.0f, 0.0f);

    /* renamed from: e, reason: collision with root package name */
    public boolean f8227e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f8228f;

    public r(float f16, float f17) {
        this.f8223a = f16;
        this.f8224b = f17;
        this.f8225c = f17;
    }

    public abstract void a(float f16);

    public abstract float b(float f16, float f17, float f18);

    public abstract boolean c();

    public final void d() {
        this.f8225c = this.f8224b;
        this.f8227e = false;
        this.f8228f = false;
    }

    public String toString() {
        return "Flag(value=" + this.f8225c + ", has=" + this.f8227e + ", first=" + this.f8228f + ')';
    }
}
