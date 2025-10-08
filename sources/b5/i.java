package b5;

import android.graphics.Color;
import java.util.Arrays;

/* loaded from: classes11.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final int f12521a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12522b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12523c;

    /* renamed from: d, reason: collision with root package name */
    public final int f12524d;

    /* renamed from: e, reason: collision with root package name */
    public final int f12525e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f12526f;

    /* renamed from: g, reason: collision with root package name */
    public int f12527g;

    /* renamed from: h, reason: collision with root package name */
    public int f12528h;

    /* renamed from: i, reason: collision with root package name */
    public float[] f12529i;

    public i(int i16, int i17) {
        this.f12521a = Color.red(i16);
        this.f12522b = Color.green(i16);
        this.f12523c = Color.blue(i16);
        this.f12524d = i16;
        this.f12525e = i17;
    }

    public final void a() {
        if (this.f12526f) {
            return;
        }
        int i16 = this.f12524d;
        int iF = x3.b.f(-1, i16, 4.5f);
        int iF2 = x3.b.f(-1, i16, 3.0f);
        if (iF != -1 && iF2 != -1) {
            this.f12528h = x3.b.i(-1, iF);
            this.f12527g = x3.b.i(-1, iF2);
            this.f12526f = true;
            return;
        }
        int iF3 = x3.b.f(-16777216, i16, 4.5f);
        int iF4 = x3.b.f(-16777216, i16, 3.0f);
        if (iF3 == -1 || iF4 == -1) {
            this.f12528h = iF != -1 ? x3.b.i(-1, iF) : x3.b.i(-16777216, iF3);
            this.f12527g = iF2 != -1 ? x3.b.i(-1, iF2) : x3.b.i(-16777216, iF4);
            this.f12526f = true;
        } else {
            this.f12528h = x3.b.i(-16777216, iF3);
            this.f12527g = x3.b.i(-16777216, iF4);
            this.f12526f = true;
        }
    }

    public float[] b() {
        if (this.f12529i == null) {
            this.f12529i = new float[3];
        }
        x3.b.a(this.f12521a, this.f12522b, this.f12523c, this.f12529i);
        return this.f12529i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        return this.f12525e == iVar.f12525e && this.f12524d == iVar.f12524d;
    }

    public int hashCode() {
        return (this.f12524d * 31) + this.f12525e;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder(i.class.getSimpleName());
        sb6.append(" [RGB: #");
        sb6.append(Integer.toHexString(this.f12524d));
        sb6.append("] [HSL: ");
        sb6.append(Arrays.toString(b()));
        sb6.append("] [Population: ");
        sb6.append(this.f12525e);
        sb6.append("] [Title Text: #");
        a();
        sb6.append(Integer.toHexString(this.f12527g));
        sb6.append("] [Body Text: #");
        a();
        sb6.append(Integer.toHexString(this.f12528h));
        sb6.append(']');
        return sb6.toString();
    }
}
