package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public final class v0 {

    /* renamed from: e */
    public static final Class[] f7330e = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};

    /* renamed from: a */
    public final Map f7331a;

    /* renamed from: b */
    public final Map f7332b;

    /* renamed from: c */
    public final Map f7333c;

    /* renamed from: d */
    public final h5.d f7334d;

    public v0(Map map) {
        this.f7332b = new HashMap();
        this.f7333c = new HashMap();
        this.f7334d = new u0(this);
        this.f7331a = new HashMap(map);
    }

    public v0() {
        this.f7332b = new HashMap();
        this.f7333c = new HashMap();
        this.f7334d = new u0(this);
        this.f7331a = new HashMap();
    }
}
