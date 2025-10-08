package gw;

import android.content.Context;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f256436a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f256437b;

    public e(Context context) {
        o.g(context, "context");
        this.f256436a = new WeakReference(context);
    }
}
