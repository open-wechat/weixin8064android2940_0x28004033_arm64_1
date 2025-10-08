package s61;

import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.plugin.appbrand.skyline.nativeview.l;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes6.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f352146d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(k kVar) {
        super(0);
        this.f352146d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("close runtime:");
        k kVar = this.f352146d;
        sb6.append(kVar.f352167d);
        m2.j("MicroMsg.SnapshotWebViewService", sb6.toString(), null);
        ne1.h hVar = kVar.f352169f;
        if (hVar != null) {
            hVar.b();
            kVar.f352169f = null;
        }
        l lVar = kVar.f352168e;
        if (lVar != null) {
            if (lVar.getParent() != null) {
                l lVar2 = kVar.f352168e;
                o.d(lVar2);
                ViewParent parent = lVar2.getParent();
                o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) parent).removeView(kVar.f352168e);
            }
            kVar.f352168e = null;
        }
        return f0.f319900a;
    }
}
