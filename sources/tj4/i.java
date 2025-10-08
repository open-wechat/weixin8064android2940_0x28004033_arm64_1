package tj4;

import android.content.DialogInterface;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.y0;
import gj4.y2;

/* loaded from: classes.dex */
public final class i implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f365079d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y2 f365080e;

    public i(y0 y0Var, y2 y2Var) {
        this.f365079d = y0Var;
        this.f365080e = y2Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        StringBuilder sb6 = new StringBuilder();
        y2 y2Var = this.f365080e;
        sb6.append(y2Var.f247564i);
        sb6.append(":ok");
        this.f365079d.j5(y2Var, sb6.toString(), null);
    }
}
