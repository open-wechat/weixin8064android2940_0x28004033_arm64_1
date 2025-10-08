package s6;

import android.content.Context;
import android.net.Uri;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class c implements b {

    /* renamed from: a, reason: collision with root package name */
    public final Context f352122a;

    public c(Context context) {
        o.g(context, "context");
        this.f352122a = context;
    }

    @Override // s6.b
    public boolean a(Object obj) {
        return this.f352122a.getResources().getResourceEntryName(((Number) obj).intValue()) != null;
    }

    @Override // s6.b
    public Object d(Object obj) {
        Uri uri = Uri.parse("android.resource://" + ((Object) this.f352122a.getPackageName()) + '/' + ((Number) obj).intValue());
        o.f(uri, "parse(this)");
        return uri;
    }
}
