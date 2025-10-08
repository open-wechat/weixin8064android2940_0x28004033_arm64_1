package com.tencent.mapsdk.internal;

import android.view.animation.Interpolator;
import com.tencent.map.lib.models.GeoPoint;
import com.tencent.mapsdk.internal.im;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public final class in extends im {

    /* renamed from: i, reason: collision with root package name */
    protected boolean f31349i;

    /* renamed from: j, reason: collision with root package name */
    protected List<im> f31350j;

    public in(boolean z16) {
        this.f31350j = null;
        this.f31349i = z16;
        this.f31350j = new ArrayList();
    }

    public final void a(im imVar) {
        if (imVar == null) {
            return;
        }
        this.f31350j.add(imVar);
    }

    public final void c() {
        List<im> list = this.f31350j;
        if (list == null) {
            return;
        }
        list.clear();
    }

    @Override // com.tencent.mapsdk.internal.im
    public final void a(long j16) {
        int size;
        super.a(j16);
        List<im> list = this.f31350j;
        if (list == null || (size = list.size()) == 0) {
            return;
        }
        for (int i16 = 0; i16 < size; i16++) {
            im imVar = this.f31350j.get(i16);
            if (imVar != null) {
                imVar.a(j16);
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.im
    public final void a(float f16, Interpolator interpolator) {
        int size;
        List<im> list = this.f31350j;
        if (list == null || (size = list.size()) == 0) {
            return;
        }
        for (int i16 = 0; i16 < size; i16++) {
            im imVar = this.f31350j.get(i16);
            if (imVar != null) {
                if (this.f31349i) {
                    imVar.a(f16, interpolator);
                } else {
                    imVar.a(f16, imVar.f31346f);
                }
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.im
    public final boolean a(GeoPoint geoPoint, GeoPoint geoPoint2) {
        List<im> list;
        int size;
        boolean zA = super.a(geoPoint, geoPoint2);
        if (!zA || (list = this.f31350j) == null || (size = list.size()) == 0) {
            return false;
        }
        for (int i16 = 0; i16 < size; i16++) {
            im imVar = this.f31350j.get(i16);
            if (imVar != null) {
                zA = zA && imVar.a(geoPoint, geoPoint2);
            }
        }
        return zA;
    }

    @Override // com.tencent.mapsdk.internal.im
    public final void a(im.b bVar) {
        int size;
        super.a(bVar);
        List<im> list = this.f31350j;
        if (list == null || (size = list.size()) == 0) {
            return;
        }
        for (int i16 = 0; i16 < size; i16++) {
            im imVar = this.f31350j.get(i16);
            if (imVar != null) {
                imVar.a(bVar);
            }
        }
    }
}
