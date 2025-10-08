package xm2;

import android.graphics.Bitmap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public final class k4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ List f425019d;

    /* renamed from: e */
    public final /* synthetic */ l4 f425020e;

    /* renamed from: f */
    public final /* synthetic */ di5.p f425021f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(List list, l4 l4Var, di5.p pVar) {
        super(0);
        this.f425019d = list;
        this.f425020e = l4Var;
        this.f425021f = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        Bitmap frameAtTime;
        Iterator it = this.f425019d.iterator();
        Bitmap bitmap = null;
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            fo.d dVar = this.f425020e.f425034b;
            if (dVar != null) {
                je0.a aVar = new je0.a();
                ThreadLocal threadLocal = je0.c.f279565a;
                aVar.c(2);
                aVar.c(Long.valueOf(1000 * jLongValue));
                ie0.a.d(dVar, aVar.b(), "com/tencent/mm/plugin/finder/video/FinderNormalVideoThumbFetcher$requestFrames$1", "invoke", "()V", "Undefined", "getFrameAtTime", "(JI)Landroid/graphics/Bitmap;");
                je0.c.f279565a.set(aVar);
                frameAtTime = dVar.getFrameAtTime(((Long) aVar.a(0)).longValue(), ((Integer) je0.c.a().a(1)).intValue());
                ie0.a.e(dVar, frameAtTime, "com/tencent/mm/plugin/finder/video/FinderNormalVideoThumbFetcher$requestFrames$1", "invoke", "()V", "Undefined", "getFrameAtTime", "(JI)Landroid/graphics/Bitmap;");
            } else {
                frameAtTime = null;
            }
            if (frameAtTime != null) {
                bitmap = frameAtTime;
            }
            this.f425021f.invoke(Long.valueOf(jLongValue), bitmap);
        }
        return oh5.f0.f319900a;
    }
}
