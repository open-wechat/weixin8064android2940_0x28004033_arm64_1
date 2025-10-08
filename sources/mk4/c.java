package mk4;

import android.graphics.Bitmap;
import b93.v;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;

/* loaded from: classes6.dex */
public final class c extends v {

    /* renamed from: x, reason: collision with root package name */
    public boolean f305692x;

    /* renamed from: y, reason: collision with root package name */
    public final g f305693y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(s83.c pageAdapter, WebViewUI webViewUI) {
        super(pageAdapter);
        o.g(pageAdapter, "pageAdapter");
        o.g(webViewUI, "webViewUI");
        this.f305693y = h.a(new b(pageAdapter));
        h.a(new a(this));
    }

    @Override // b93.b
    public boolean G() {
        return false;
    }

    @Override // b93.b, b93.e
    public void g(Bitmap bitmap) {
        if (this.f305692x) {
            super.g(bitmap);
        }
    }

    @Override // b93.b, b93.e
    public void j() {
    }

    @Override // b93.b
    public void m(Bitmap bitmap) {
        if (this.f305692x) {
            super.m(bitmap);
        }
    }

    @Override // b93.b
    public boolean t() {
        return true;
    }

    @Override // b93.b
    public boolean w() {
        return true;
    }
}
