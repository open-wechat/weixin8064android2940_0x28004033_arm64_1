package v05;

import android.text.Editable;

/* loaded from: classes10.dex */
public final class a extends Editable.Factory {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f377739a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static volatile Editable.Factory f377740b;

    /* renamed from: c, reason: collision with root package name */
    public static Class f377741c;

    public a() {
        try {
            f377741c = a.class.getClassLoader().loadClass("android.text.DynamicLayout$ChangeWatcher");
        } catch (Throwable unused) {
        }
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        Class cls = f377741c;
        return cls != null ? new d(cls, charSequence) : super.newEditable(charSequence);
    }
}
