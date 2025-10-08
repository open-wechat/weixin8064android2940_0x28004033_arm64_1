package com.tencent.mm.feature.emoji.api;

import com.tencent.mm.feature.emoji.GIFJNIFactoryFeatureServiceProvider;
import java.util.Iterator;

/* loaded from: classes5.dex */
public enum ExtensionsOfIGIFJNIFactoryServiceIn_boot implements zq.i {
    INSTANCE;

    public static class LazyIterable<T extends zq.n> implements Iterable<zq.q> {

        public class LazyIterator implements Iterator<zq.q> {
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
            public zq.q next() {
                int i16 = this.mIndex;
                this.mIndex = i16 + 1;
                if (i16 == 0) {
                    return GIFJNIFactoryFeatureServiceProvider.INSTANCE;
                }
                throw new IndexOutOfBoundsException("No more elements, total count: 1");
            }
        }

        private LazyIterable() {
        }

        @Override // java.lang.Iterable
        public Iterator<zq.q> iterator() {
            return new LazyIterator();
        }
    }

    @Override // zq.i
    public Iterable<zq.q> all() {
        return new LazyIterable();
    }
}
