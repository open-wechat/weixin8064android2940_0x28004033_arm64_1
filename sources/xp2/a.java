package xp2;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.ui.widget.dialog.t1;
import kotlin.jvm.internal.o;
import oq4.l;

/* loaded from: classes.dex */
public final class a implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f425840a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f425841b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f425842c;

    public a(String str, int i16, Context context) {
        this.f425840a = str;
        this.f425841b = i16;
        this.f425842c = context;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        if (z16) {
            String linkUrl = this.f425840a;
            o.f(linkUrl, "$linkUrl");
            if ((linkUrl.length() > 0) && this.f425841b == 1) {
                Intent intent = new Intent();
                intent.putExtra("rawUrl", linkUrl);
                l.j(this.f425842c, "webview", ".ui.tools.WebViewUI", intent, null);
            }
        }
    }
}
