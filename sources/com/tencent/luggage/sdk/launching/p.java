package com.tencent.luggage.sdk.launching;

import android.os.Parcel;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.u20;

/* loaded from: classes8.dex */
public enum p {
    LEGACY(0),
    PRE_RENDER(1),
    HEADLESS(2);


    /* renamed from: d, reason: collision with root package name */
    public final int f29140d;

    p(int i16) {
        this.f29140d = i16;
    }

    public static p i(Parcel parcel) {
        int i16 = parcel.readInt();
        for (p pVar : values()) {
            if (i16 == pVar.ordinal()) {
                return pVar;
            }
        }
        m2.e("Luggage.WxaColdStartMode", "readFromParcel get unrecognized ordinal %d", Integer.valueOf(i16));
        return LEGACY;
    }

    public void a(u20 u20Var) {
        u20Var.f411238e = false;
        u20Var.f411240g = 0;
        if (PRE_RENDER == this) {
            u20Var.f411238e = true;
        } else if (HEADLESS == this) {
            u20Var.f411240g = 1;
        }
    }

    public boolean h() {
        return this == PRE_RENDER || this == HEADLESS;
    }
}
