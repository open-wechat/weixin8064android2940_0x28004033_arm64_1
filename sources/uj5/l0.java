package uj5;

import java.util.Arrays;
import java.util.Stack;

/* loaded from: classes14.dex */
public class l0 {

    /* renamed from: a, reason: collision with root package name */
    public final Stack f373490a = new Stack();

    public l0(k0 k0Var) {
    }

    public final void a(g gVar) {
        if (!gVar.k()) {
            if (gVar instanceof o0) {
                o0 o0Var = (o0) gVar;
                a(o0Var.f373502f);
                a(o0Var.f373503g);
                return;
            } else {
                String strValueOf = String.valueOf(gVar.getClass());
                StringBuilder sb6 = new StringBuilder(strValueOf.length() + 49);
                sb6.append("Has a new type of ByteString been created? Found ");
                sb6.append(strValueOf);
                throw new IllegalArgumentException(sb6.toString());
            }
        }
        int size = gVar.size();
        int[] iArr = o0.f373500n;
        int iBinarySearch = Arrays.binarySearch(iArr, size);
        if (iBinarySearch < 0) {
            iBinarySearch = (-(iBinarySearch + 1)) - 1;
        }
        int i16 = iArr[iBinarySearch + 1];
        Stack stack = this.f373490a;
        if (stack.isEmpty() || ((g) stack.peek()).size() >= i16) {
            stack.push(gVar);
            return;
        }
        int i17 = iArr[iBinarySearch];
        g o0Var2 = (g) stack.pop();
        while (!stack.isEmpty() && ((g) stack.peek()).size() < i17) {
            o0Var2 = new o0((g) stack.pop(), o0Var2);
        }
        o0 o0Var3 = new o0(o0Var2, gVar);
        while (!stack.isEmpty()) {
            int[] iArr2 = o0.f373500n;
            int iBinarySearch2 = Arrays.binarySearch(iArr2, o0Var3.f373501e);
            if (iBinarySearch2 < 0) {
                iBinarySearch2 = (-(iBinarySearch2 + 1)) - 1;
            }
            if (((g) stack.peek()).size() >= iArr2[iBinarySearch2 + 1]) {
                break;
            } else {
                o0Var3 = new o0((g) stack.pop(), o0Var3);
            }
        }
        stack.push(o0Var3);
    }
}
