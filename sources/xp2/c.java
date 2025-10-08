package xp2;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.ui.widget.dialog.t1;
import kotlin.jvm.internal.o;
import oq4.l;

/* loaded from: classes.dex */
public final class c implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f425844a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f425845b;

    public c(String str, Context context) {
        this.f425844a = str;
        this.f425845b = context;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        if (z16) {
            String linkUrl = this.f425844a;
            o.f(linkUrl, "$linkUrl");
            if (linkUrl.length() > 0) {
                Intent intent = new Intent();
                intent.putExtra("rawUrl", linkUrl);
                l.j(this.f425845b, "webview", ".ui.tools.WebViewUI", intent, null);
            }
        }
    }
}
