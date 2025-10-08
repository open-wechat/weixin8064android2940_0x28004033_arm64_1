package org.tensorflow.lite;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.tensorflow.lite.flex.FlexDelegate;

/* loaded from: classes11.dex */
final class NativeInterpreterWrapper implements AutoCloseable {

    /* renamed from: d, reason: collision with root package name */
    public long f321654d;

    /* renamed from: e, reason: collision with root package name */
    public long f321655e;

    /* renamed from: f, reason: collision with root package name */
    public long f321656f;

    /* renamed from: g, reason: collision with root package name */
    public ByteBuffer f321657g;

    /* renamed from: h, reason: collision with root package name */
    public Tensor[] f321658h;

    /* renamed from: i, reason: collision with root package name */
    public Tensor[] f321659i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f321660m;

    /* renamed from: n, reason: collision with root package name */
    public final List f321661n = new ArrayList();

    /* renamed from: o, reason: collision with root package name */
    public final List f321662o = new ArrayList();

    public NativeInterpreterWrapper(ByteBuffer byteBuffer, c cVar) {
        b bVar;
        Iterator it;
        boolean z16 = false;
        this.f321660m = false;
        TensorFlowLite.a();
        if (byteBuffer == null || !((byteBuffer instanceof MappedByteBuffer) || (byteBuffer.isDirect() && byteBuffer.order() == ByteOrder.nativeOrder()))) {
            throw new IllegalArgumentException("Model ByteBuffer should be either a MappedByteBuffer of the model file, or a direct ByteBuffer using ByteOrder.nativeOrder() which contains bytes of model content.");
        }
        this.f321657g = byteBuffer;
        long jCreateErrorReporter = createErrorReporter(512);
        long jCreateModelWithBuffer = createModelWithBuffer(this.f321657g, jCreateErrorReporter);
        cVar = cVar == null ? new c() : cVar;
        this.f321654d = jCreateErrorReporter;
        this.f321656f = jCreateModelWithBuffer;
        long jCreateInterpreter = createInterpreter(jCreateModelWithBuffer, jCreateErrorReporter, -1);
        this.f321655e = jCreateInterpreter;
        this.f321658h = new Tensor[getInputCount(jCreateInterpreter)];
        this.f321659i = new Tensor[getOutputCount(this.f321655e)];
        boolean zHasUnresolvedFlexOp = hasUnresolvedFlexOp(this.f321655e);
        List list = cVar.f321676a;
        if (zHasUnresolvedFlexOp) {
            try {
                it = ((ArrayList) list).iterator();
            } catch (Exception unused) {
            }
            while (it.hasNext()) {
                if (FlexDelegate.class.isInstance((b) it.next())) {
                    bVar = null;
                    break;
                }
            }
            bVar = (b) FlexDelegate.class.getConstructor(new Class[0]).newInstance(new Object[0]);
            if (bVar != null) {
                ((ArrayList) this.f321662o).add((AutoCloseable) bVar);
                applyDelegate(this.f321655e, this.f321654d, bVar.a());
            }
        }
        try {
            Iterator it5 = ((ArrayList) list).iterator();
            while (it5.hasNext()) {
                b bVar2 = (b) it5.next();
                applyDelegate(this.f321655e, this.f321654d, bVar2.a());
                ((ArrayList) this.f321661n).add(bVar2);
            }
        } catch (IllegalArgumentException e16) {
            if (zHasUnresolvedFlexOp && !hasUnresolvedFlexOp(this.f321655e)) {
                z16 = true;
            }
            if (!z16) {
                throw e16;
            }
            System.err.println("Ignoring failed delegate application: " + e16);
        }
        allocateTensors(this.f321655e, jCreateErrorReporter);
        this.f321660m = true;
    }

    private static native long allocateTensors(long j16, long j17);

    private static native void allowBufferHandleOutput(long j16, boolean z16);

    private static native void allowFp16PrecisionForFp32(long j16, boolean z16);

    private static native void applyDelegate(long j16, long j17, long j18);

    private static native long createCancellationFlag(long j16);

    private static native long createErrorReporter(int i16);

    private static native long createInterpreter(long j16, long j17, int i16);

    private static native long createModel(String str, long j16);

    private static native long createModelWithBuffer(ByteBuffer byteBuffer, long j16);

    private static native void delete(long j16, long j17, long j18);

    private static native long deleteCancellationFlag(long j16);

    private static native int getExecutionPlanLength(long j16);

    private static native int getInputCount(long j16);

    private static native String[] getInputNames(long j16);

    private static native int getInputTensorIndex(long j16, int i16);

    private static native int getOutputCount(long j16);

    private static native int getOutputDataType(long j16, int i16);

    private static native String[] getOutputNames(long j16);

    private static native int getOutputTensorIndex(long j16, int i16);

    private static native boolean hasUnresolvedFlexOp(long j16);

    private static native void numThreads(long j16, int i16);

    private static native void resetVariableTensors(long j16, long j17);

    private static native boolean resizeInput(long j16, long j17, int i16, int[] iArr, boolean z16);

    private static native void run(long j16, long j17);

    private static native void setCancelled(long j16, long j17, boolean z16);

    private static native void useXNNPACK(long j16, long j17, boolean z16, int i16);

    public Tensor a(int i16) {
        if (i16 >= 0) {
            Tensor[] tensorArr = this.f321658h;
            if (i16 < tensorArr.length) {
                Tensor tensor = tensorArr[i16];
                if (tensor != null) {
                    return tensor;
                }
                long j16 = this.f321655e;
                Tensor tensorG = Tensor.g(j16, getInputTensorIndex(j16, i16));
                tensorArr[i16] = tensorG;
                return tensorG;
            }
        }
        throw new IllegalArgumentException("Invalid input Tensor index: " + i16);
    }

    public Tensor b(int i16) {
        if (i16 >= 0) {
            Tensor[] tensorArr = this.f321659i;
            if (i16 < tensorArr.length) {
                Tensor tensor = tensorArr[i16];
                if (tensor != null) {
                    return tensor;
                }
                long j16 = this.f321655e;
                Tensor tensorG = Tensor.g(j16, getOutputTensorIndex(j16, i16));
                tensorArr[i16] = tensorG;
                return tensorG;
            }
        }
        throw new IllegalArgumentException("Invalid output Tensor index: " + i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(java.lang.Object[] r10, java.util.Map r11) {
        /*
            r9 = this;
            if (r10 == 0) goto Lbf
            int r0 = r10.length
            if (r0 == 0) goto Lbf
            if (r11 == 0) goto Lb7
            boolean r0 = r11.isEmpty()
            if (r0 != 0) goto Lb7
            r0 = 0
            r8 = r0
        Lf:
            int r1 = r10.length
            if (r8 >= r1) goto L4f
            org.tensorflow.lite.Tensor r1 = r9.a(r8)
            r2 = r10[r8]
            r3 = 0
            if (r2 != 0) goto L1d
        L1b:
            r6 = r3
            goto L33
        L1d:
            boolean r4 = r2 instanceof java.nio.Buffer
            if (r4 == 0) goto L22
            goto L1b
        L22:
            r1.l(r2)
            int[] r2 = r1.d(r2)
            int[] r1 = r1.f321665c
            boolean r1 = java.util.Arrays.equals(r1, r2)
            if (r1 == 0) goto L32
            goto L1b
        L32:
            r6 = r2
        L33:
            if (r6 == 0) goto L4c
            r7 = 0
            long r1 = r9.f321655e
            long r3 = r9.f321654d
            r5 = r8
            boolean r1 = resizeInput(r1, r3, r5, r6, r7)
            if (r1 == 0) goto L4c
            r9.f321660m = r0
            org.tensorflow.lite.Tensor[] r1 = r9.f321658h
            r1 = r1[r8]
            if (r1 == 0) goto L4c
            r1.j()
        L4c:
            int r8 = r8 + 1
            goto Lf
        L4f:
            boolean r1 = r9.f321660m
            r2 = 1
            r1 = r1 ^ r2
            if (r1 == 0) goto L5e
            long r3 = r9.f321655e
            long r5 = r9.f321654d
            allocateTensors(r3, r5)
            r9.f321660m = r2
        L5e:
            r2 = r0
        L5f:
            int r3 = r10.length
            if (r2 >= r3) goto L6e
            org.tensorflow.lite.Tensor r3 = r9.a(r2)
            r4 = r10[r2]
            r3.k(r4)
            int r2 = r2 + 1
            goto L5f
        L6e:
            java.lang.System.nanoTime()
            long r2 = r9.f321655e
            long r4 = r9.f321654d
            run(r2, r4)
            java.lang.System.nanoTime()
            if (r1 == 0) goto L8c
        L7d:
            org.tensorflow.lite.Tensor[] r10 = r9.f321659i
            int r1 = r10.length
            if (r0 >= r1) goto L8c
            r10 = r10[r0]
            if (r10 == 0) goto L89
            r10.j()
        L89:
            int r0 = r0 + 1
            goto L7d
        L8c:
            java.util.Set r10 = r11.entrySet()
            java.util.Iterator r10 = r10.iterator()
        L94:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto Lb6
            java.lang.Object r11 = r10.next()
            java.util.Map$Entry r11 = (java.util.Map.Entry) r11
            java.lang.Object r0 = r11.getKey()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            org.tensorflow.lite.Tensor r0 = r9.b(r0)
            java.lang.Object r11 = r11.getValue()
            r0.e(r11)
            goto L94
        Lb6:
            return
        Lb7:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "Input error: Outputs should not be null or empty."
            r10.<init>(r11)
            throw r10
        Lbf:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "Input error: Inputs should not be null or empty."
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: org.tensorflow.lite.NativeInterpreterWrapper.c(java.lang.Object[], java.util.Map):void");
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        int i16 = 0;
        while (true) {
            Tensor[] tensorArr = this.f321658h;
            if (i16 >= tensorArr.length) {
                break;
            }
            Tensor tensor = tensorArr[i16];
            if (tensor != null) {
                tensor.b();
                this.f321658h[i16] = null;
            }
            i16++;
        }
        int i17 = 0;
        while (true) {
            Tensor[] tensorArr2 = this.f321659i;
            if (i17 >= tensorArr2.length) {
                break;
            }
            Tensor tensor2 = tensorArr2[i17];
            if (tensor2 != null) {
                tensor2.b();
                this.f321659i[i17] = null;
            }
            i17++;
        }
        delete(this.f321654d, this.f321656f, this.f321655e);
        deleteCancellationFlag(0L);
        this.f321654d = 0L;
        this.f321656f = 0L;
        this.f321655e = 0L;
        this.f321657g = null;
        this.f321660m = false;
        ((ArrayList) this.f321661n).clear();
        ArrayList arrayList = (ArrayList) this.f321662o;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                ((AutoCloseable) it.next()).close();
            } catch (Exception e16) {
                System.err.println("Failed to close flex delegate: " + e16);
            }
        }
        arrayList.clear();
    }
}
