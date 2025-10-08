package rx.internal.util.unsafe;

import com.tencent.wcdb.core.Database;

/* loaded from: classes14.dex */
public class MpmcArrayQueue<E> extends MpmcArrayQueueConsumerField<E> {

    /* renamed from: p30 */
    long f350442p30;

    /* renamed from: p31 */
    long f350443p31;

    /* renamed from: p32 */
    long f350444p32;

    /* renamed from: p33 */
    long f350445p33;

    /* renamed from: p34 */
    long f350446p34;

    /* renamed from: p35 */
    long f350447p35;
    long p36;
    long p37;

    /* renamed from: p40 */
    long f350448p40;

    /* renamed from: p41 */
    long f350449p41;

    /* renamed from: p42 */
    long f350450p42;

    /* renamed from: p43 */
    long f350451p43;

    /* renamed from: p44 */
    long f350452p44;

    /* renamed from: p45 */
    long f350453p45;
    long p46;

    public MpmcArrayQueue(int i16) {
        super(Math.max(2, i16));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, rx.internal.util.unsafe.MessagePassingQueue
    public boolean isEmpty() {
        return lvConsumerIndex() == lvProducerIndex();
    }

    @Override // java.util.Queue, rx.internal.util.unsafe.MessagePassingQueue
    public boolean offer(E e16) {
        if (e16 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        long j16 = this.mask + 1;
        long[] jArr = this.sequenceBuffer;
        long jLvConsumerIndex = Database.DictDefaultMatchValue;
        while (true) {
            long jLvProducerIndex = lvProducerIndex();
            long jCalcSequenceOffset = calcSequenceOffset(jLvProducerIndex);
            long jLvSequence = lvSequence(jArr, jCalcSequenceOffset) - jLvProducerIndex;
            if (jLvSequence == 0) {
                long j17 = jLvProducerIndex + 1;
                if (casProducerIndex(jLvProducerIndex, j17)) {
                    spElement(calcElementOffset(jLvProducerIndex), e16);
                    soSequence(jArr, jCalcSequenceOffset, j17);
                    return true;
                }
            } else if (jLvSequence < 0) {
                long j18 = jLvProducerIndex - j16;
                if (j18 <= jLvConsumerIndex) {
                    jLvConsumerIndex = lvConsumerIndex();
                    if (j18 <= jLvConsumerIndex) {
                        return false;
                    }
                } else {
                    continue;
                }
            } else {
                continue;
            }
        }
    }

    @Override // java.util.Queue, rx.internal.util.unsafe.MessagePassingQueue
    public E peek() {
        long jLvConsumerIndex;
        E eLpElement;
        do {
            jLvConsumerIndex = lvConsumerIndex();
            eLpElement = lpElement(calcElementOffset(jLvConsumerIndex));
            if (eLpElement != null) {
                break;
            }
        } while (jLvConsumerIndex != lvProducerIndex());
        return eLpElement;
    }

    @Override // java.util.Queue, rx.internal.util.unsafe.MessagePassingQueue
    public E poll() {
        long[] jArr = this.sequenceBuffer;
        long jLvProducerIndex = -1;
        while (true) {
            long jLvConsumerIndex = lvConsumerIndex();
            long jCalcSequenceOffset = calcSequenceOffset(jLvConsumerIndex);
            long j16 = jLvConsumerIndex + 1;
            long jLvSequence = lvSequence(jArr, jCalcSequenceOffset) - j16;
            if (jLvSequence == 0) {
                if (casConsumerIndex(jLvConsumerIndex, j16)) {
                    long jCalcElementOffset = calcElementOffset(jLvConsumerIndex);
                    E eLpElement = lpElement(jCalcElementOffset);
                    spElement(jCalcElementOffset, null);
                    soSequence(jArr, jCalcSequenceOffset, jLvConsumerIndex + this.mask + 1);
                    return eLpElement;
                }
            } else if (jLvSequence < 0 && jLvConsumerIndex >= jLvProducerIndex) {
                jLvProducerIndex = lvProducerIndex();
                if (jLvConsumerIndex == jLvProducerIndex) {
                    return null;
                }
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, rx.internal.util.unsafe.MessagePassingQueue
    public int size() {
        long jLvConsumerIndex = lvConsumerIndex();
        while (true) {
            long jLvProducerIndex = lvProducerIndex();
            long jLvConsumerIndex2 = lvConsumerIndex();
            if (jLvConsumerIndex == jLvConsumerIndex2) {
                return (int) (jLvProducerIndex - jLvConsumerIndex2);
            }
            jLvConsumerIndex = jLvConsumerIndex2;
        }
    }
}
