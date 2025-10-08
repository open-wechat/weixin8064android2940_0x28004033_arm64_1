package gf0;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.x;

/* loaded from: classes10.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n f237959d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(n nVar) {
        super(0);
        this.f237959d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        n nVar = this.f237959d;
        return x.k(nVar.L().getWidth(), nVar.L().getHeight(), Bitmap.Config.ARGB_8888, false);
    }
}
