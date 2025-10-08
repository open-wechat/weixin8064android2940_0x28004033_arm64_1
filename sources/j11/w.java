package j11;

import com.tencent.mm.plugin.appbrand.app.s9;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class w implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f275948d = 0;

    public w(x xVar, v vVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f275948d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f275948d;
        this.f275948d = i16 + 1;
        if (i16 == 0) {
            return s9.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
