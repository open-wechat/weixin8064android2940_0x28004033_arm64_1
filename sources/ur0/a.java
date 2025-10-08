package ur0;

import android.content.DialogInterface;
import di5.l;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class a implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final l f375242d;

    /* renamed from: e, reason: collision with root package name */
    public final WeakReference f375243e;

    public a(Object obj, l action) {
        o.g(obj, "obj");
        o.g(action, "action");
        this.f375242d = action;
        this.f375243e = new WeakReference(obj);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f375242d.invoke(this.f375243e.get());
    }
}
