package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;

/* loaded from: classes12.dex */
public abstract class n2 extends ContextWrapper {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f5521a = new Object();

    public static Context a(Context context) {
        if (!(context instanceof n2) && !(context.getResources() instanceof p2)) {
            context.getResources();
            int i16 = f3.f5444a;
        }
        return context;
    }
}
