package xa3;

import android.graphics.Bitmap;
import java.io.IOException;
import wq4.lh4;

/* loaded from: classes.dex */
public final class s extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f421961d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ lh4 f421962e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f421963f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(String str, lh4 lh4Var, di5.l lVar) {
        super(2);
        this.f421961d = str;
        this.f421962e = lh4Var;
        this.f421963f = lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws IOException {
        ((Number) obj).longValue();
        Bitmap bitmap = (Bitmap) obj2;
        if (bitmap != null) {
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            String str = this.f421961d;
            com.tencent.mm.sdk.platformtools.x.z0(bitmap, 100, compressFormat, str, false);
            this.f421962e.set(2, str);
        }
        this.f421963f.invoke(Boolean.valueOf(bitmap != null));
        return oh5.f0.f319900a;
    }
}
