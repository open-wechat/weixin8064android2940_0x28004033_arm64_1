package lo0;

import android.graphics.Bitmap;
import com.tencent.maas.model.time.MJTime;
import java.util.Arrays;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final MJTime f298894a;

    /* renamed from: b, reason: collision with root package name */
    public final Bitmap f298895b;

    /* renamed from: c, reason: collision with root package name */
    public final String f298896c;

    /* renamed from: d, reason: collision with root package name */
    public String f298897d;

    /* renamed from: e, reason: collision with root package name */
    public byte[] f298898e;

    public l(MJTime time, Bitmap bitmap, String str) {
        o.g(time, "time");
        o.g(bitmap, "bitmap");
        this.f298894a = time;
        this.f298895b = bitmap;
        this.f298896c = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!o.b(l.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        o.e(obj, "null cannot be cast to non-null type com.tencent.mm.mj_publisher.finder.movie_composing.data.beans.SnapshotImageData");
        l lVar = (l) obj;
        return o.b(this.f298894a, lVar.f298894a) && o.b(this.f298895b, lVar.f298895b) && o.b(this.f298896c, lVar.f298896c) && Arrays.equals(this.f298898e, lVar.f298898e) && o.b(this.f298897d, lVar.f298897d);
    }

    public int hashCode() {
        int iHashCode = ((this.f298894a.hashCode() * 31) + this.f298895b.hashCode()) * 31;
        String str = this.f298896c;
        int iHashCode2 = (((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this.f298898e)) * 31;
        String str2 = this.f298897d;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "SnapshotImageData(time=" + this.f298894a + ", bitmap=" + this.f298895b + ", imageOcrData=" + this.f298896c + ')';
    }
}
