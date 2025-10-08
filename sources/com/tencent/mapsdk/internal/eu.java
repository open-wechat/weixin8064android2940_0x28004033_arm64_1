package com.tencent.mapsdk.internal;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.ViewGroup;

/* loaded from: classes11.dex */
public interface eu extends fn {

    public enum a {
        LEFT(0),
        RIGHT(1),
        BOTTOM(2),
        TOP(3);


        /* renamed from: e, reason: collision with root package name */
        public int f30851e;

        a(int i16) {
            this.f30851e = i16;
        }

        public static final a a(int i16) {
            if (i16 < 0 || i16 >= values().length) {
                i16 = 0;
            }
            return values()[i16];
        }
    }

    public enum b {
        LEFT_BOTTOM(0),
        CENTER_BOTTOM(4),
        RIGHT_BOTTOM(1),
        LEFT_TOP(3),
        CENTER_TOP(5),
        RIGHT_TOP(2);


        /* renamed from: g, reason: collision with root package name */
        public final int f30859g;

        b(int i16) {
            this.f30859g = i16;
        }

        public static b a(int i16) {
            if (i16 < 0 || i16 >= values().length) {
                i16 = 0;
            }
            b bVar = LEFT_BOTTOM;
            for (b bVar2 : values()) {
                if (bVar2.f30859g == i16) {
                    return bVar2;
                }
            }
            return bVar;
        }
    }

    Rect a();

    void a(b bVar);

    boolean a(ViewGroup viewGroup, Bundle bundle);

    void c();

    b d();
}
