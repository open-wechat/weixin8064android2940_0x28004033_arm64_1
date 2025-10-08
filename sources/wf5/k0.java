package wf5;

import android.content.DialogInterface;
import com.tencent.xweb.WebView;
import gg5.w3;
import gg5.z3;
import java.io.File;

/* loaded from: classes6.dex */
public class k0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebView f391800d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f391801e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f391802f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f391803g;

    public k0(WebView webView, String str, String str2, String str3) {
        this.f391800d = webView;
        this.f391801e = str;
        this.f391802f = str2;
        this.f391803g = str3;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws Throwable {
        String str = this.f391801e;
        z3.c(str, this.f391802f);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        String str2 = File.separator;
        sb6.append(str2);
        String str3 = this.f391803g;
        sb6.append(str3.substring(0, str3.lastIndexOf(".zip")));
        sb6.append(str2);
        sb6.append("main.html");
        String string = sb6.toString();
        w3.f("XWebSavePageHelper", "loadSavedPage, htmlPath:" + string);
        this.f391800d.loadUrl("file://" + string);
    }
}
