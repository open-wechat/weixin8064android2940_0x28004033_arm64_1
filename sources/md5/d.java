package md5;

import android.content.SharedPreferences;
import android.util.SparseArray;

/* loaded from: classes15.dex */
public class d {

    /* renamed from: e, reason: collision with root package name */
    public static volatile d f304366e;

    /* renamed from: a, reason: collision with root package name */
    public boolean f304367a = false;

    /* renamed from: b, reason: collision with root package name */
    public boolean f304368b = false;

    /* renamed from: c, reason: collision with root package name */
    public SparseArray f304369c = new SparseArray(10);

    /* renamed from: d, reason: collision with root package name */
    public SharedPreferences f304370d = null;

    public static d b() {
        d dVar;
        if (f304366e != null) {
            return f304366e;
        }
        synchronized (d.class) {
            if (f304366e == null) {
                f304366e = new d();
            }
            dVar = f304366e;
        }
        return dVar;
    }

    public SparseArray a() {
        SparseArray sparseArray;
        synchronized (d.class) {
            sparseArray = this.f304369c;
        }
        return sparseArray;
    }

    public SharedPreferences c() {
        SharedPreferences sharedPreferences;
        synchronized (d.class) {
            sharedPreferences = this.f304370d;
        }
        return sharedPreferences;
    }

    public boolean d() {
        boolean z16;
        synchronized (d.class) {
            z16 = this.f304367a;
        }
        return z16;
    }

    public boolean e() {
        boolean z16;
        synchronized (d.class) {
            z16 = this.f304368b;
        }
        return z16;
    }
}
