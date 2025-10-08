package rx.internal.util.unsafe;

import xn5.b;

/* loaded from: classes14.dex */
public final class SpscLinkedQueue<E> extends BaseLinkedQueue<E> {
    public SpscLinkedQueue() {
        spProducerNode(new b());
        spConsumerNode(this.producerNode);
        this.consumerNode.lazySet(null);
    }

    @Override // java.util.Queue
    public boolean offer(E e16) {
        if (e16 == null) {
            throw new NullPointerException("null elements not allowed");
        }
        b bVar = new b(e16);
        this.producerNode.lazySet(bVar);
        this.producerNode = bVar;
        return true;
    }

    @Override // java.util.Queue
    public E peek() {
        b bVarA = this.consumerNode.a();
        if (bVarA != null) {
            return (E) bVarA.f425651d;
        }
        return null;
    }

    @Override // java.util.Queue
    public E poll() {
        b bVarA = this.consumerNode.a();
        if (bVarA == null) {
            return null;
        }
        E e16 = (E) bVarA.f425651d;
        bVarA.f425651d = null;
        this.consumerNode = bVarA;
        return e16;
    }
}
