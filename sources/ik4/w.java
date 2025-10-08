package ik4;

import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.ui.MMActivity;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f270685d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeakReference f270686e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(MMActivity mMActivity, WeakReference weakReference) {
        super(0);
        this.f270685d = mMActivity;
        this.f270686e = weakReference;
    }

    @Override // di5.a
    public Object invoke() {
        new pk4.d0().g((WebViewUI) this.f270685d, false, true, new v(this.f270686e));
        return oh5.f0.f319900a;
    }
}
