package androidx.preference;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: classes12.dex */
public class c0 {

    /* renamed from: a */
    public final Context f7470a;

    /* renamed from: b */
    public long f7471b = 0;

    /* renamed from: c */
    public SharedPreferences f7472c = null;

    /* renamed from: d */
    public SharedPreferences.Editor f7473d;

    /* renamed from: e */
    public boolean f7474e;

    /* renamed from: f */
    public String f7475f;

    /* renamed from: g */
    public PreferenceScreen f7476g;

    /* renamed from: h */
    public b0 f7477h;

    /* renamed from: i */
    public z f7478i;

    /* renamed from: j */
    public a0 f7479j;

    public c0(Context context) {
        this.f7470a = context;
        this.f7475f = context.getPackageName() + "_preferences";
    }

    public SharedPreferences.Editor a() {
        if (!this.f7474e) {
            return b().edit();
        }
        if (this.f7473d == null) {
            this.f7473d = b().edit();
        }
        return this.f7473d;
    }

    public SharedPreferences b() {
        if (this.f7472c == null) {
            this.f7472c = this.f7470a.getSharedPreferences(this.f7475f, 0);
        }
        return this.f7472c;
    }
}
