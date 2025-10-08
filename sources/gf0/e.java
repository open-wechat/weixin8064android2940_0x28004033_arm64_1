package gf0;

import android.graphics.PointF;
import java.util.List;

/* loaded from: classes13.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final float[] f237911a;

    /* renamed from: b, reason: collision with root package name */
    public final float[] f237912b;

    /* renamed from: c, reason: collision with root package name */
    public final int f237913c;

    public e(f fVar, List list) {
        int size = list.size();
        this.f237913c = size;
        this.f237911a = new float[size];
        this.f237912b = new float[size];
        for (int i16 = 0; i16 < this.f237913c; i16++) {
            this.f237911a[i16] = ((PointF) list.get(i16)).x;
            this.f237912b[i16] = ((PointF) list.get(i16)).y;
        }
    }
}
