package rx.internal.util.unsafe;

/* loaded from: classes14.dex */
public interface MessagePassingQueue<M> {
    boolean isEmpty();

    boolean offer(M m16);

    M peek();

    M poll();

    int size();
}
