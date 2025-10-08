package qp2;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.r3;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class q extends s {

    /* renamed from: b, reason: collision with root package name */
    public r3 f338763b;

    /* renamed from: c, reason: collision with root package name */
    public String f338764c;

    /* renamed from: d, reason: collision with root package name */
    public DialogInterface.OnCancelListener f338765d;

    public q() {
        String string = a3.f181960a.getString(R.string.f46576zq);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        this.f338764c = string;
    }

    @Override // qp2.s
    public void a() {
        r3 r3Var = this.f338763b;
        if (r3Var != null) {
            r3Var.dismiss();
        }
    }

    @Override // qp2.s
    public void b() {
        Context context;
        WeakReference weakReference = this.f338767a;
        if (weakReference == null || (context = (Context) weakReference.get()) == null) {
            context = a3.f181960a;
        }
        String str = this.f338764c;
        DialogInterface.OnCancelListener onCancelListener = this.f338765d;
        this.f338763b = r3.g(context, str, onCancelListener != null, 0, onCancelListener);
    }
}
