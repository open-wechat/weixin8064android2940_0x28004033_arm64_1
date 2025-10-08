package qd1;

import android.graphics.Rect;
import android.view.View;
import com.tencent.mm.ui.lk;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class j {
    public j(kotlin.jvm.internal.i iVar) {
    }

    /*  JADX ERROR: NullPointerException in pass: FixAccessModifiers
        java.lang.NullPointerException
        */
    /* JADX WARN: Failed to check method usage
    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.nodes.MethodNode.getTopParentClass()" because "m" is null
    	at jadx.core.codegen.ClassGen.lambda$skipMethod$4(ClassGen.java:364)
    	at java.base/java.util.stream.ReferencePipeline$2$1.accept(ReferencePipeline.java:178)
    	at java.base/java.util.ArrayList$ArrayListSpliterator.forEachRemaining(ArrayList.java:1708)
    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:509)
    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:499)
    	at java.base/java.util.stream.ReduceOps$ReduceOp.evaluateSequential(ReduceOps.java:921)
    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
    	at java.base/java.util.stream.ReferencePipeline.collect(ReferencePipeline.java:682)
    	at jadx.core.codegen.ClassGen.skipMethod(ClassGen.java:365)
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:327)
    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
     */
    public static /* synthetic */ void b(qd1.j r13, android.view.View r14, java.lang.Class r15, java.lang.Integer r16, boolean r17, java.lang.Boolean r18, java.lang.Boolean r19, java.lang.Integer r20, di5.a r21, java.lang.Integer r22, java.lang.Integer r23, java.lang.Integer r24, java.lang.Integer r25, java.lang.Integer r26, int r27, java.lang.Object r28) {
        /*
            r0 = r27
            r1 = r0 & 2
            r2 = 0
            if (r1 == 0) goto L9
            r1 = r2
            goto La
        L9:
            r1 = r15
        La:
            r3 = r0 & 4
            if (r3 == 0) goto L10
            r3 = r2
            goto L12
        L10:
            r3 = r16
        L12:
            r4 = r0 & 8
            if (r4 == 0) goto L18
            r4 = 0
            goto L1a
        L18:
            r4 = r17
        L1a:
            r5 = r0 & 16
            if (r5 == 0) goto L20
            r5 = r2
            goto L22
        L20:
            r5 = r18
        L22:
            r6 = r0 & 32
            if (r6 == 0) goto L28
            r6 = r2
            goto L2a
        L28:
            r6 = r19
        L2a:
            r7 = r0 & 64
            if (r7 == 0) goto L30
            r7 = r2
            goto L32
        L30:
            r7 = r20
        L32:
            r8 = r0 & 128(0x80, float:1.8E-43)
            if (r8 == 0) goto L38
            r8 = r2
            goto L3a
        L38:
            r8 = r21
        L3a:
            r9 = r0 & 256(0x100, float:3.59E-43)
            if (r9 == 0) goto L40
            r9 = r2
            goto L42
        L40:
            r9 = r22
        L42:
            r10 = r0 & 512(0x200, float:7.17E-43)
            if (r10 == 0) goto L48
            r10 = r2
            goto L4a
        L48:
            r10 = r23
        L4a:
            r11 = r0 & 1024(0x400, float:1.435E-42)
            if (r11 == 0) goto L50
            r11 = r2
            goto L52
        L50:
            r11 = r24
        L52:
            r12 = r0 & 2048(0x800, float:2.87E-42)
            if (r12 == 0) goto L58
            r12 = r2
            goto L5a
        L58:
            r12 = r25
        L5a:
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L5f
            goto L61
        L5f:
            r2 = r26
        L61:
            r15 = r13
            r16 = r14
            r17 = r1
            r18 = r3
            r19 = r4
            r20 = r5
            r21 = r6
            r22 = r7
            r23 = r8
            r24 = r9
            r25 = r10
            r26 = r11
            r27 = r12
            r28 = r2
            r15.a(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qd1.j.b(qd1.j, android.view.View, java.lang.Class, java.lang.Integer, boolean, java.lang.Boolean, java.lang.Boolean, java.lang.Integer, di5.a, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, int, java.lang.Object):void");
    }

    public final void a(View view, Class cls, Integer num, boolean z16, Boolean bool, Boolean bool2, Integer num2, di5.a aVar, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7) {
        o.g(view, "view");
        Rect rect = null;
        String string = num != null ? view.getContext().getString(num.intValue()) : null;
        String string2 = num2 != null ? view.getContext().getString(num2.intValue()) : null;
        int iE = num7 != null ? lk.e(view.getContext(), num7.intValue()) : 0;
        int iA = num3 != null ? lk.a(view.getContext(), num3.intValue()) : iE;
        int iA2 = num4 != null ? lk.a(view.getContext(), num4.intValue()) : iE;
        int iA3 = num5 != null ? lk.a(view.getContext(), num5.intValue()) : iE;
        if (num6 != null) {
            iE = lk.a(view.getContext(), num6.intValue());
        }
        int i16 = iE;
        if (iA != 0 || iA2 != 0 || iA3 != 0 || i16 != 0) {
            view.post(new h(view, iA, iA3, iA2, i16));
            rect = new Rect(iA, iA3, iA2, i16);
        }
        view.setAccessibilityDelegate(new m(view, cls, string, z16, bool, bool2, string2, aVar, rect, null));
    }
}
