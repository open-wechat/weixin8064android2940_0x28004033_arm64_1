package s74;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ String f353551d;

    /* renamed from: e */
    public final /* synthetic */ Bitmap f353552e;

    /* renamed from: f */
    public final /* synthetic */ String f353553f;

    /* renamed from: g */
    public final /* synthetic */ wu0.g f353554g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(String str, long j16, Bitmap bitmap, String str2, wu0.g gVar) {
        super(0);
        this.f353551d = str;
        this.f353552e = bitmap;
        this.f353553f = str2;
        this.f353554g = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        ArrayList arrayList = (ArrayList) d1.f353577c.remove(this.f353551d);
        if (arrayList != null) {
            Bitmap bitmap = this.f353552e;
            if (bitmap != null) {
                bitmap.getWidth();
            }
            if (bitmap != null) {
                bitmap.getHeight();
            }
            arrayList.size();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((xu0.k) it.next()).a(this.f353553f, null, bitmap, this.f353554g.C);
            }
        }
        return oh5.f0.f319900a;
    }
}
