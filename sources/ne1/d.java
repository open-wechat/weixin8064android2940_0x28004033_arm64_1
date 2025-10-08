package ne1;

import com.tencent.mm.ui.widget.MMWebView;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes6.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f310717d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f310718e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h hVar, String str) {
        super(0);
        this.f310717d = hVar;
        this.f310718e = str;
    }

    @Override // di5.a
    public Object invoke() {
        MMWebView mMWebView = this.f310717d.f310725d;
        String str = this.f310718e;
        mMWebView.evaluateJavascript(str, new c(str));
        return f0.f319900a;
    }
}
