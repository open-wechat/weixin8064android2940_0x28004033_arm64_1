package ri4;

import android.graphics.RectF;
import com.tencent.mm.ui.base.WxImageView;
import kotlin.jvm.internal.q;
import oh5.f0;
import yh4.o;

/* loaded from: classes3.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yh4.h f346397d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f346398e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(yh4.h hVar, k kVar) {
        super(0);
        this.f346397d = hVar;
        this.f346398e = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        o oVar = this.f346397d.f436971c;
        k kVar = this.f346398e;
        WxImageView wxImageViewJ3 = kVar.J3();
        kVar.f346408e = new RectF(oVar.f436984a * wxImageViewJ3.getImageWidth(), oVar.f436985b * wxImageViewJ3.getImageHeight(), oVar.f436986c * wxImageViewJ3.getImageWidth(), oVar.f436987d * wxImageViewJ3.getImageHeight());
        kVar.I3(true);
        return f0.f319900a;
    }
}
