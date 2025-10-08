package mq4;

import com.tencent.kinda.framework.WxCrossServicesProvider;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f306254d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f306254d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f306254d;
        this.f306254d = i16 + 1;
        if (i16 == 0) {
            return WxCrossServicesProvider.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
