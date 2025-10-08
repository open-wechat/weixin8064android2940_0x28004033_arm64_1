package rx.internal.util.unsafe;

import xn5.b;

/* loaded from: classes14.dex */
public final class MpscLinkedQueue<E> extends BaseLinkedQueue<E> {
    public MpscLinkedQueue() {
        b bVar = new b();
        this.consumerNode = bVar;
        xchgProducerNode(bVar);
    }

    @Override // java.util.Queue
    public boolean offer(E e16) {
        if (e16 == null) {
            throw new NullPointerException("null elements not allowed");
        }
        b bVar = new b(e16);
        xchgProducerNode(bVar).lazySet(bVar);
        return true;
    }

    @Override // java.util.Queue
    public E peek() {
        b bVarA;
        b bVar = this.consumerNode;
        b bVarA2 = bVar.a();
        if (bVarA2 != null) {
            return (E) bVarA2.f425651d;
        }
        if (bVar == lvProducerNode()) {
            return null;
        }
        do {
            bVarA = bVar.a();
        } while (bVarA == null);
        return (E) bVarA.f425651d;
    }

    @Override // java.util.Queue
    public E poll() {
        b bVarA;
        b bVarLpConsumerNode = lpConsumerNode();
        b bVarA2 = bVarLpConsumerNode.a();
        if (bVarA2 != null) {
            E e16 = (E) bVarA2.f425651d;
            bVarA2.f425651d = null;
            spConsumerNode(bVarA2);
            return e16;
        }
        if (bVarLpConsumerNode == lvProducerNode()) {
            return null;
        }
        do {
            bVarA = bVarLpConsumerNode.a();
        } while (bVarA == null);
        E e17 = (E) bVarA.f425651d;
        bVarA.f425651d = null;
        this.consumerNode = bVarA;
        return e17;
    }

    public b xchgProducerNode(b bVar) {
        b bVar2;
        do {
            bVar2 = this.producerNode;
        } while (!a.a(UnsafeAccess.UNSAFE, this, BaseLinkedQueueProducerNodeRef.P_NODE_OFFSET, bVar2, bVar));
        return bVar2;
    }
}
