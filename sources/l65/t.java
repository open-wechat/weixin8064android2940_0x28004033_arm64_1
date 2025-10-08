package l65;

import android.graphics.Bitmap;
import oh5.f0;

/* loaded from: classes7.dex */
public final class t extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f296248d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(di5.l lVar) {
        super(2);
        this.f296248d = lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        Bitmap bitmap = (Bitmap) obj2;
        StringBuilder sb6 = new StringBuilder("getThumbBitmap result, timeMs:");
        sb6.append(jLongValue);
        sb6.append(", bitmap:");
        sb6.append(bitmap);
        sb6.append(", size:[");
        sb6.append(bitmap != null ? Integer.valueOf(bitmap.getWidth()) : null);
        sb6.append(", ");
        sb6.append(bitmap != null ? Integer.valueOf(bitmap.getHeight()) : null);
        sb6.append(']');
        r65.b.c("VideoComposition", sb6.toString(), new Object[0]);
        this.f296248d.invoke(bitmap);
        return f0.f319900a;
    }
}
