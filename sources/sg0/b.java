package sg0;

import com.tencent.mm.feature.app.extension.p0;
import com.tencent.mm.feature.app.extension.v0;
import com.tencent.mm.feature.app.extension.y0;
import com.tencent.mm.plugin.appbrand.app.j7;
import com.tencent.mm.plugin.appbrand.task.preload.a0;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d */
    public int f355779d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f355779d < 11;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f355779d;
        this.f355779d = i16 + 1;
        switch (i16) {
            case 0:
                return y0.INSTANCE;
            case 1:
                return e70.m.INSTANCE;
            case 2:
                return a0.INSTANCE;
            case 3:
                return com.tencent.mm.plugin.appbrand.performance.a0.INSTANCE;
            case 4:
                return ec.m.INSTANCE;
            case 5:
                return com.tencent.mm.plugin.appbrand.o.INSTANCE;
            case 6:
                return v0.INSTANCE;
            case 7:
                return j7.INSTANCE;
            case 8:
                return p0.INSTANCE;
            case 9:
                return ev2.o.INSTANCE;
            case 10:
                return com.tencent.mm.plugin.webview.ui.tools.floatball.i.INSTANCE;
            default:
                throw new IndexOutOfBoundsException("No more elements, total count: 11");
        }
    }
}
