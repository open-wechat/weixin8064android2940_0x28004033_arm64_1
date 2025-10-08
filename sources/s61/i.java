package s61;

import android.content.Context;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.we;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMWebView;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes6.dex */
public final class i extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Context f352152d;

    /* renamed from: e */
    public final /* synthetic */ k f352153e;

    /* renamed from: f */
    public final /* synthetic */ String f352154f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context, k kVar, String str) {
        super(0);
        this.f352152d = context;
        this.f352153e = kVar;
        this.f352154f = str;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("MicroMsg.SnapshotWebViewService", "open context:" + this.f352152d + " runtime:" + this.f352153e.f352167d, null);
        k kVar = this.f352153e;
        if (kVar.f352169f == null) {
            int width = kVar.f352167d.f70478r.getWidth();
            int height = this.f352153e.f352167d.f70478r.getHeight();
            k kVar2 = this.f352153e;
            kVar2.f352169f = new ne1.h(this.f352152d, new f(kVar2));
            k kVar3 = this.f352153e;
            k6 k6Var = kVar3.f352167d;
            ne1.h hVar = kVar3.f352169f;
            o.d(hVar);
            MMWebView mMWebView = hVar.f310725d;
            mMWebView.setLayoutParams(new FrameLayout.LayoutParams(width, height));
            k6Var.getClass();
            we.SnapshotWebView.a(k6Var, mMWebView);
            this.f352153e.f352167d.M.a(new h(this.f352153e));
        }
        ne1.h hVar2 = this.f352153e.f352169f;
        if (hVar2 != null) {
            hVar2.c(this.f352154f);
        }
        return f0.f319900a;
    }
}
