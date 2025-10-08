package pw3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class n implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final di5.l f331535d;

    /* renamed from: e, reason: collision with root package name */
    public final WeakReference f331536e;

    public n(Object obj, di5.l action) {
        kotlin.jvm.internal.o.g(obj, "obj");
        kotlin.jvm.internal.o.g(action, "action");
        this.f331535d = action;
        this.f331536e = new WeakReference(obj);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        SnsMethodCalculate.markStartTimeMs("onDismiss", "com.tencent.mm.plugin.sns.data.SafeDialogDismissListener");
        this.f331535d.invoke(this.f331536e.get());
        SnsMethodCalculate.markEndTimeMs("onDismiss", "com.tencent.mm.plugin.sns.data.SafeDialogDismissListener");
    }
}
