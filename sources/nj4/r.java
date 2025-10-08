package nj4;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public final class r implements com.tencent.mm.ui.widget.dialog.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f311902a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f311903b;

    public r(String str, Context context) {
        this.f311902a = str;
        this.f311903b = context;
    }

    @Override // com.tencent.mm.ui.widget.dialog.f
    public final void a() {
        String str = this.f311902a;
        if (x8.K0(str)) {
            m2.j("MicroMsg.LuggageMenuSheetHelper", "webview recent share: onContentClick: url is null", null);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("hide_option_menu", true);
        oq4.l.j(this.f311903b, "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
