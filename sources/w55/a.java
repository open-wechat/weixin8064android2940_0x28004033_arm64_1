package w55;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.t1;
import rg0.j1;

/* loaded from: classes.dex */
public final class a implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f389065a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f389066b;

    public a(Context context, String str) {
        this.f389065a = context;
        this.f389066b = str;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        Context context;
        if (z16) {
            String str2 = this.f389066b;
            if ((str2 == null || str2.length() == 0) || (context = this.f389065a) == null) {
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
}
