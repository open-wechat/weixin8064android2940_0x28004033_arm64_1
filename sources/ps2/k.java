package ps2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.websearch.webview.WebSearchWebView;

/* loaded from: classes9.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AppCompatActivity f330542d;

    /* renamed from: e */
    public final /* synthetic */ m f330543e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(AppCompatActivity appCompatActivity, m mVar) {
        super(0);
        this.f330542d = appCompatActivity;
        this.f330543e = mVar;
    }

    @Override // di5.a
    public Object invoke() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        WebSearchWebView webSearchWebView = new WebSearchWebView(this.f330542d);
        webSearchWebView.U0(new qs2.i(), new b(this.f330543e));
        return webSearchWebView;
    }
}
