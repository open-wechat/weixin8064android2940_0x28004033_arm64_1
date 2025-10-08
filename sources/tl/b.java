package tl;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.t1;
import rg0.j1;

/* loaded from: classes.dex */
public class b implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DialogInterface.OnClickListener f365367a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f365368b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DialogInterface.OnClickListener f365369c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f365370d;

    public b(a aVar, DialogInterface.OnClickListener onClickListener, Context context, DialogInterface.OnClickListener onClickListener2) {
        this.f365370d = aVar;
        this.f365367a = onClickListener;
        this.f365368b = context;
        this.f365369c = onClickListener2;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        Context context;
        if (!z16) {
            DialogInterface.OnClickListener onClickListener = this.f365369c;
            if (onClickListener != null) {
                onClickListener.onClick(null, -2);
                return;
            }
            return;
        }
        DialogInterface.OnClickListener onClickListener2 = this.f365367a;
        if (onClickListener2 != null) {
            onClickListener2.onClick(null, -1);
            return;
        }
        String str2 = this.f365370d.f365351a;
        if ((str2 == null || str2.length() == 0) || (context = this.f365368b) == null) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str2);
        if (!a3.q() || !j1.a()) {
            intent.putExtra("neverGetA8Key", true);
        }
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
