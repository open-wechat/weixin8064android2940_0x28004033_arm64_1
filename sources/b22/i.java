package b22;

import android.widget.ImageView;
import oh5.f0;

/* loaded from: classes2.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f11267d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f11268e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar, ImageView imageView) {
        super(0);
        this.f11267d = kVar;
        this.f11268e = imageView;
    }

    @Override // di5.a
    public Object invoke() {
        k kVar = this.f11267d;
        de5.c cVar = kVar.f11277o;
        if (cVar != null) {
            cVar.cancel(false);
        }
        this.f11268e.setVisibility(0);
        kVar.M3(true);
        return f0.f319900a;
    }
}
