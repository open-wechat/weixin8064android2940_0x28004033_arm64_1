package m45;

import android.content.Intent;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class e {

    /* renamed from: a */
    public final Intent f302606a;

    /* renamed from: b */
    public final String f302607b;

    /* renamed from: c */
    public final Object f302608c;

    /* renamed from: d */
    public final g f302609d;

    public e(Intent intent, String key, Object obj, g removeObjStrategy) {
        o.g(intent, "intent");
        o.g(key, "key");
        o.g(obj, "obj");
        o.g(removeObjStrategy, "removeObjStrategy");
        this.f302606a = intent;
        this.f302607b = key;
        this.f302608c = obj;
        this.f302609d = removeObjStrategy;
    }
}
