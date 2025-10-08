package com.tencent.kinda.framework.api;

import com.tencent.kinda.framework.OfflinePayTsmServicesProvider;
import java.util.Iterator;
import zq.i;
import zq.n;
import zq.q;

/* loaded from: classes5.dex */
public enum ExtensionsOfIOfflinePayTsmServicesIn_boot implements i {
    INSTANCE;

    public static class LazyIterable<T extends n> implements Iterable<q> {

        public class LazyIterator implements Iterator<q> {
            private static final int ELEM_COUNT = 1;
            private int mIndex;

            private LazyIterator() {
                this.mIndex = 0;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.mIndex < 1;
            }

            @Override // java.util.Iterator
            public q next() {
                int i16 = this.mIndex;
                this.mIndex = i16 + 1;
                if (i16 == 0) {
                    return OfflinePayTsmServicesProvider.INSTANCE;
                }
                throw new IndexOutOfBoundsException("No more elements, total count: 1");
            }
        }

        private LazyIterable() {
        }

        @Override // java.lang.Iterable
        public Iterator<q> iterator() {
            return new LazyIterator();
        }
    }

    @Override // zq.i
    public Iterable<q> all() {
        return new LazyIterable();
    }
}
