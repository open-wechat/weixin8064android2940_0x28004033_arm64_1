package gf0;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.x;

/* loaded from: classes13.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f237885d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar) {
        super(0);
        this.f237885d = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        b bVar = this.f237885d;
        return x.k(bVar.M.getWidth(), bVar.M.getHeight(), Bitmap.Config.ARGB_8888, false);
    }
}
