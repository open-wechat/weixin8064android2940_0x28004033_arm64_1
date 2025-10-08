package hj3;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.tencent.wcdb.core.Database;
import java.util.List;

/* loaded from: classes10.dex */
public final class o0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f262218a;

    /* renamed from: b, reason: collision with root package name */
    public long f262219b;

    public o0(List editorItems) {
        kotlin.jvm.internal.o.g(editorItems, "editorItems");
        this.f262218a = editorItems;
    }

    public final long a(Canvas canvas, Paint paint) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(paint, "paint");
        List<lj3.a> list = this.f262218a;
        if (list.size() <= 0) {
            return 0L;
        }
        long j16 = Database.DictDefaultMatchValue;
        for (lj3.a aVar : list) {
            long jA = aVar.a(this.f262219b);
            aVar.c(canvas, paint);
            if (jA < j16) {
                j16 = jA;
            }
        }
        this.f262219b = j16;
        return j16;
    }
}
