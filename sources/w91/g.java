package w91;

import android.widget.FrameLayout;
import com.tencent.mm.plugin.appbrand.page.z;
import com.tencent.mm.plugin.appbrand.v6;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes8.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ p f389874d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(p pVar) {
        super(0);
        this.f389874d = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        FrameLayout frameLayout = new FrameLayout(a3.f181960a);
        z zVar = ((v6) this.f389874d.f389900b).f85396a.f84054b.f70485u1;
        if (zVar != null) {
            zVar.B(frameLayout);
        }
        return frameLayout;
    }
}
