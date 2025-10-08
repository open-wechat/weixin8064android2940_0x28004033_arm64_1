package nn3;

import android.graphics.Point;
import wq4.kh;

/* loaded from: classes10.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final int f312885a;

    /* renamed from: c, reason: collision with root package name */
    public Point f312887c;

    /* renamed from: f, reason: collision with root package name */
    public int f312890f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f312891g;

    /* renamed from: b, reason: collision with root package name */
    public String f312886b = "";

    /* renamed from: d, reason: collision with root package name */
    public String f312888d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f312889e = "";

    public s(long j16, int i16) {
        this.f312885a = i16;
    }

    public final kh a() {
        kh khVar = new kh();
        int i16 = this.f312890f;
        if (i16 == 1) {
            khVar.f403113d = 1;
        } else if (i16 == 0) {
            khVar.f403113d = 2;
        }
        khVar.f403116g = this.f312888d;
        khVar.f403117h = this.f312889e;
        Point point = this.f312887c;
        khVar.f403114e = point != null ? point.x : 0;
        khVar.f403115f = point != null ? point.y : 0;
        khVar.f403118i = 0;
        return khVar;
    }
}
