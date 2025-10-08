package hr4;

import android.content.SharedPreferences;

/* loaded from: classes11.dex */
public abstract class o implements n {

    /* renamed from: a, reason: collision with root package name */
    public final String f264605a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f264606b;

    /* renamed from: c, reason: collision with root package name */
    public SharedPreferences.Editor f264607c;

    public o(String str, Object obj) {
        this.f264605a = str;
        this.f264606b = obj;
    }

    public abstract void a(SharedPreferences.Editor editor);
}
