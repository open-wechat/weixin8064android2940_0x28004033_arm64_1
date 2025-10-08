package rx.internal.util.unsafe;

import java.util.Iterator;
import xn5.b;

/* loaded from: classes14.dex */
abstract class BaseLinkedQueue<E> extends BaseLinkedQueueConsumerNodeRef<E> {

    /* renamed from: p00, reason: collision with root package name */
    long f350394p00;

    /* renamed from: p01, reason: collision with root package name */
    long f350395p01;

    /* renamed from: p02, reason: collision with root package name */
    long f350396p02;

    /* renamed from: p03, reason: collision with root package name */
    long f350397p03;

    /* renamed from: p04, reason: collision with root package name */
    long f350398p04;

    /* renamed from: p05, reason: collision with root package name */
    long f350399p05;
    long p06;
    long p07;

    /* renamed from: p30, reason: collision with root package name */
    long f350400p30;

    /* renamed from: p31, reason: collision with root package name */
    long f350401p31;

    /* renamed from: p32, reason: collision with root package name */
    long f350402p32;

    /* renamed from: p33, reason: collision with root package name */
    long f350403p33;

    /* renamed from: p34, reason: collision with root package name */
    long f350404p34;

    /* renamed from: p35, reason: collision with root package name */
    long f350405p35;
    long p36;
    long p37;

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        return lvConsumerNode() == lvProducerNode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        b bVarA;
        b bVarLvConsumerNode = lvConsumerNode();
        b bVarLvProducerNode = lvProducerNode();
        int i16 = 0;
        while (bVarLvConsumerNode != bVarLvProducerNode && i16 < Integer.MAX_VALUE) {
            do {
                bVarA = bVarLvConsumerNode.a();
            } while (bVarA == null);
            i16++;
            bVarLvConsumerNode = bVarA;
        }
        return i16;
    }
}
