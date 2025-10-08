package n1;

import java.util.Arrays;

/* loaded from: classes12.dex */
public final class u {

    /* renamed from: e */
    public static final u f308093e = new u(0, 0, new Object[0]);

    /* renamed from: a */
    public int f308094a;

    /* renamed from: b */
    public int f308095b;

    /* renamed from: c */
    public final p1.d f308096c;

    /* renamed from: d */
    public Object[] f308097d;

    public u(int i16, int i17, Object[] buffer, p1.d dVar) {
        kotlin.jvm.internal.o.g(buffer, "buffer");
        this.f308094a = i16;
        this.f308095b = i17;
        this.f308096c = dVar;
        this.f308097d = buffer;
    }

    public final Object[] a(int i16, int i17, int i18, Object obj, Object obj2, int i19, p1.d dVar) {
        Object obj3 = this.f308097d[i16];
        u uVarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, x(i16), i18, obj, obj2, i19 + 5, dVar);
        int iT = t(i17) + 1;
        Object[] objArr = this.f308097d;
        int i26 = iT - 2;
        Object[] objArr2 = new Object[(objArr.length - 2) + 1];
        ph5.v.o(objArr, objArr2, 0, 0, i16, 6, null);
        ph5.v.k(objArr, objArr2, i16, i16 + 2, iT);
        objArr2[i26] = uVarJ;
        ph5.v.k(objArr, objArr2, i26 + 1, iT, objArr.length);
        return objArr2;
    }

    public final int b() {
        if (this.f308095b == 0) {
            return this.f308097d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.f308094a);
        int length = this.f308097d.length;
        for (int i16 = iBitCount * 2; i16 < length; i16++) {
            iBitCount += s(i16).b();
        }
        return iBitCount;
    }

    public final boolean c(Object obj) {
        ji5.i iVarK = ji5.p.k(ji5.p.l(0, this.f308097d.length), 2);
        int i16 = iVarK.f280342d;
        int i17 = iVarK.f280343e;
        int i18 = iVarK.f280344f;
        if ((i18 > 0 && i16 <= i17) || (i18 < 0 && i17 <= i16)) {
            while (!kotlin.jvm.internal.o.b(obj, this.f308097d[i16])) {
                if (i16 != i17) {
                    i16 += i18;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean d(int i16, Object obj, int i17) {
        int i18 = 1 << ((i16 >> i17) & 31);
        if (h(i18)) {
            return kotlin.jvm.internal.o.b(obj, this.f308097d[f(i18)]);
        }
        if (!i(i18)) {
            return false;
        }
        u uVarS = s(t(i18));
        return i17 == 30 ? uVarS.c(obj) : uVarS.d(i16, obj, i17 + 5);
    }

    public final boolean e(u uVar) {
        if (this == uVar) {
            return true;
        }
        if (this.f308095b != uVar.f308095b || this.f308094a != uVar.f308094a) {
            return false;
        }
        int length = this.f308097d.length;
        for (int i16 = 0; i16 < length; i16++) {
            if (this.f308097d[i16] != uVar.f308097d[i16]) {
                return false;
            }
        }
        return true;
    }

    public final int f(int i16) {
        return Integer.bitCount((i16 - 1) & this.f308094a) * 2;
    }

    public final Object g(int i16, Object obj, int i17) {
        int i18 = 1 << ((i16 >> i17) & 31);
        if (h(i18)) {
            int iF = f(i18);
            if (kotlin.jvm.internal.o.b(obj, this.f308097d[iF])) {
                return x(iF);
            }
            return null;
        }
        if (!i(i18)) {
            return null;
        }
        u uVarS = s(t(i18));
        if (i17 != 30) {
            return uVarS.g(i16, obj, i17 + 5);
        }
        ji5.i iVarK = ji5.p.k(ji5.p.l(0, uVarS.f308097d.length), 2);
        int i19 = iVarK.f280342d;
        int i26 = iVarK.f280343e;
        int i27 = iVarK.f280344f;
        if ((i27 <= 0 || i19 > i26) && (i27 >= 0 || i26 > i19)) {
            return null;
        }
        while (!kotlin.jvm.internal.o.b(obj, uVarS.f308097d[i19])) {
            if (i19 == i26) {
                return null;
            }
            i19 += i27;
        }
        return uVarS.x(i19);
    }

    public final boolean h(int i16) {
        return (i16 & this.f308094a) != 0;
    }

    public final boolean i(int i16) {
        return (i16 & this.f308095b) != 0;
    }

    public final u j(int i16, Object obj, Object obj2, int i17, Object obj3, Object obj4, int i18, p1.d dVar) {
        if (i18 > 30) {
            return new u(0, 0, new Object[]{obj, obj2, obj3, obj4}, dVar);
        }
        int i19 = (i16 >> i18) & 31;
        int i26 = (i17 >> i18) & 31;
        if (i19 != i26) {
            return new u((1 << i26) | (1 << i19), 0, i19 < i26 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, dVar);
        }
        return new u(0, 1 << i19, new Object[]{j(i16, obj, obj2, i17, obj3, obj4, i18 + 5, dVar)}, dVar);
    }

    public final u k(int i16, f fVar) {
        fVar.getClass();
        fVar.c(fVar.f308079i - 1);
        fVar.f308077g = x(i16);
        Object[] objArr = this.f308097d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f308096c != fVar.f308075e) {
            return new u(0, 0, y.b(objArr, i16), fVar.f308075e);
        }
        this.f308097d = y.b(objArr, i16);
        return this;
    }

    public final u l(int i16, Object obj, Object obj2, int i17, f mutator) {
        u uVarL;
        kotlin.jvm.internal.o.g(mutator, "mutator");
        int i18 = 1 << ((i16 >> i17) & 31);
        boolean zH = h(i18);
        p1.d dVar = this.f308096c;
        if (zH) {
            int iF = f(i18);
            if (!kotlin.jvm.internal.o.b(obj, this.f308097d[iF])) {
                mutator.c(mutator.f308079i + 1);
                p1.d dVar2 = mutator.f308075e;
                if (dVar != dVar2) {
                    return new u(this.f308094a ^ i18, this.f308095b | i18, a(iF, i18, i16, obj, obj2, i17, dVar2), dVar2);
                }
                this.f308097d = a(iF, i18, i16, obj, obj2, i17, dVar2);
                this.f308094a ^= i18;
                this.f308095b |= i18;
                return this;
            }
            mutator.f308077g = x(iF);
            if (x(iF) == obj2) {
                return this;
            }
            if (dVar == mutator.f308075e) {
                this.f308097d[iF + 1] = obj2;
                return this;
            }
            mutator.f308078h++;
            Object[] objArr = this.f308097d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            kotlin.jvm.internal.o.f(objArrCopyOf, "copyOf(this, size)");
            objArrCopyOf[iF + 1] = obj2;
            return new u(this.f308094a, this.f308095b, objArrCopyOf, mutator.f308075e);
        }
        if (!i(i18)) {
            mutator.c(mutator.f308079i + 1);
            p1.d dVar3 = mutator.f308075e;
            int iF2 = f(i18);
            if (dVar != dVar3) {
                return new u(this.f308094a | i18, this.f308095b, y.a(this.f308097d, iF2, obj, obj2), dVar3);
            }
            this.f308097d = y.a(this.f308097d, iF2, obj, obj2);
            this.f308094a |= i18;
            return this;
        }
        int iT = t(i18);
        u uVarS = s(iT);
        if (i17 == 30) {
            ji5.i iVarK = ji5.p.k(ji5.p.l(0, uVarS.f308097d.length), 2);
            int i19 = iVarK.f280342d;
            int i26 = iVarK.f280343e;
            int i27 = iVarK.f280344f;
            if ((i27 <= 0 || i19 > i26) && (i27 >= 0 || i26 > i19)) {
                mutator.c(mutator.f308079i + 1);
                uVarL = new u(0, 0, y.a(uVarS.f308097d, 0, obj, obj2), mutator.f308075e);
                break;
            }
            while (!kotlin.jvm.internal.o.b(obj, uVarS.f308097d[i19])) {
                if (i19 == i26) {
                    mutator.c(mutator.f308079i + 1);
                    uVarL = new u(0, 0, y.a(uVarS.f308097d, 0, obj, obj2), mutator.f308075e);
                    break;
                }
                i19 += i27;
            }
            mutator.f308077g = uVarS.x(i19);
            if (uVarS.f308096c == mutator.f308075e) {
                uVarS.f308097d[i19 + 1] = obj2;
                uVarL = uVarS;
            } else {
                mutator.f308078h++;
                Object[] objArr2 = uVarS.f308097d;
                Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                kotlin.jvm.internal.o.f(objArrCopyOf2, "copyOf(this, size)");
                objArrCopyOf2[i19 + 1] = obj2;
                uVarL = new u(0, 0, objArrCopyOf2, mutator.f308075e);
            }
        } else {
            uVarL = uVarS.l(i16, obj, obj2, i17 + 5, mutator);
        }
        return uVarS == uVarL ? this : r(iT, uVarL, mutator.f308075e);
    }

    public final u m(u otherNode, int i16, p1.a intersectionCounter, f mutator) {
        Object[] objArr;
        int i17;
        u uVar;
        int i18;
        u uVarJ;
        kotlin.jvm.internal.o.g(otherNode, "otherNode");
        kotlin.jvm.internal.o.g(intersectionCounter, "intersectionCounter");
        kotlin.jvm.internal.o.g(mutator, "mutator");
        if (this == otherNode) {
            intersectionCounter.f323640a += b();
            return this;
        }
        int i19 = 0;
        if (i16 > 30) {
            p1.d dVar = mutator.f308075e;
            Object[] objArr2 = this.f308097d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length + otherNode.f308097d.length);
            kotlin.jvm.internal.o.f(objArrCopyOf, "copyOf(this, newSize)");
            int length = this.f308097d.length;
            ji5.i iVarK = ji5.p.k(ji5.p.l(0, otherNode.f308097d.length), 2);
            int i26 = iVarK.f280342d;
            int i27 = iVarK.f280343e;
            int i28 = iVarK.f280344f;
            if ((i28 > 0 && i26 <= i27) || (i28 < 0 && i27 <= i26)) {
                while (true) {
                    if (c(otherNode.f308097d[i26])) {
                        intersectionCounter.f323640a++;
                    } else {
                        Object[] objArr3 = otherNode.f308097d;
                        objArrCopyOf[length] = objArr3[i26];
                        objArrCopyOf[length + 1] = objArr3[i26 + 1];
                        length += 2;
                    }
                    if (i26 == i27) {
                        break;
                    }
                    i26 += i28;
                }
            }
            if (length == this.f308097d.length) {
                return this;
            }
            if (length == otherNode.f308097d.length) {
                return otherNode;
            }
            if (length == objArrCopyOf.length) {
                return new u(0, 0, objArrCopyOf, dVar);
            }
            Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, length);
            kotlin.jvm.internal.o.f(objArrCopyOf2, "copyOf(this, newSize)");
            return new u(0, 0, objArrCopyOf2, dVar);
        }
        int i29 = this.f308095b | otherNode.f308095b;
        int i36 = this.f308094a;
        int i37 = otherNode.f308094a;
        int i38 = (i36 ^ i37) & (~i29);
        int i39 = i36 & i37;
        int i46 = i38;
        while (i39 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i39);
            if (kotlin.jvm.internal.o.b(this.f308097d[f(iLowestOneBit)], otherNode.f308097d[otherNode.f(iLowestOneBit)])) {
                i46 |= iLowestOneBit;
            } else {
                i29 |= iLowestOneBit;
            }
            i39 ^= iLowestOneBit;
        }
        if (!((i29 & i46) == 0)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        u uVar2 = (kotlin.jvm.internal.o.b(this.f308096c, mutator.f308075e) && this.f308094a == i46 && this.f308095b == i29) ? this : new u(i46, i29, new Object[(Integer.bitCount(i46) * 2) + Integer.bitCount(i29)]);
        int i47 = i29;
        int i48 = 0;
        while (i47 != 0) {
            int iLowestOneBit2 = Integer.lowestOneBit(i47);
            Object[] objArr4 = uVar2.f308097d;
            int length2 = (objArr4.length - 1) - i48;
            if (i(iLowestOneBit2)) {
                uVarJ = s(t(iLowestOneBit2));
                if (otherNode.i(iLowestOneBit2)) {
                    uVarJ = uVarJ.m(otherNode.s(otherNode.t(iLowestOneBit2)), i16 + 5, intersectionCounter, mutator);
                } else if (otherNode.h(iLowestOneBit2)) {
                    int iF = otherNode.f(iLowestOneBit2);
                    Object obj = otherNode.f308097d[iF];
                    Object objX = otherNode.x(iF);
                    int i49 = mutator.f308079i;
                    objArr = objArr4;
                    uVarJ = uVarJ.l(obj != null ? obj.hashCode() : i19, obj, objX, i16 + 5, mutator);
                    if (mutator.f308079i == i49) {
                        intersectionCounter.f323640a++;
                    }
                }
                objArr = objArr4;
            } else {
                objArr = objArr4;
                if (otherNode.i(iLowestOneBit2)) {
                    uVarJ = otherNode.s(otherNode.t(iLowestOneBit2));
                    if (h(iLowestOneBit2)) {
                        int iF2 = f(iLowestOneBit2);
                        Object obj2 = this.f308097d[iF2];
                        int i56 = i16 + 5;
                        if (uVarJ.d(obj2 != null ? obj2.hashCode() : 0, obj2, i56)) {
                            intersectionCounter.f323640a++;
                        } else {
                            uVarJ = uVarJ.l(obj2 != null ? obj2.hashCode() : 0, obj2, x(iF2), i56, mutator);
                        }
                    }
                } else {
                    int iF3 = f(iLowestOneBit2);
                    Object obj3 = this.f308097d[iF3];
                    Object objX2 = x(iF3);
                    int iF4 = otherNode.f(iLowestOneBit2);
                    Object obj4 = otherNode.f308097d[iF4];
                    i17 = iLowestOneBit2;
                    uVar = uVar2;
                    i18 = i46;
                    uVarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, objX2, obj4 != null ? obj4.hashCode() : 0, obj4, otherNode.x(iF4), i16 + 5, mutator.f308075e);
                    objArr[length2] = uVarJ;
                    i48++;
                    i47 ^= i17;
                    uVar2 = uVar;
                    i46 = i18;
                    i19 = 0;
                }
            }
            i17 = iLowestOneBit2;
            uVar = uVar2;
            i18 = i46;
            objArr[length2] = uVarJ;
            i48++;
            i47 ^= i17;
            uVar2 = uVar;
            i46 = i18;
            i19 = 0;
        }
        u uVar3 = uVar2;
        int i57 = 0;
        while (i46 != 0) {
            int iLowestOneBit3 = Integer.lowestOneBit(i46);
            int i58 = i57 * 2;
            if (otherNode.h(iLowestOneBit3)) {
                int iF5 = otherNode.f(iLowestOneBit3);
                Object[] objArr5 = uVar3.f308097d;
                objArr5[i58] = otherNode.f308097d[iF5];
                objArr5[i58 + 1] = otherNode.x(iF5);
                if (h(iLowestOneBit3)) {
                    intersectionCounter.f323640a++;
                }
            } else {
                int iF6 = f(iLowestOneBit3);
                Object[] objArr6 = uVar3.f308097d;
                objArr6[i58] = this.f308097d[iF6];
                objArr6[i58 + 1] = x(iF6);
            }
            i57++;
            i46 ^= iLowestOneBit3;
        }
        return e(uVar3) ? this : otherNode.e(uVar3) ? otherNode : uVar3;
    }

    public final u n(int i16, Object obj, int i17, f mutator) {
        u uVarN;
        kotlin.jvm.internal.o.g(mutator, "mutator");
        int i18 = 1 << ((i16 >> i17) & 31);
        if (h(i18)) {
            int iF = f(i18);
            return kotlin.jvm.internal.o.b(obj, this.f308097d[iF]) ? p(iF, i18, mutator) : this;
        }
        if (!i(i18)) {
            return this;
        }
        int iT = t(i18);
        u uVarS = s(iT);
        if (i17 == 30) {
            ji5.i iVarK = ji5.p.k(ji5.p.l(0, uVarS.f308097d.length), 2);
            int i19 = iVarK.f280342d;
            int i26 = iVarK.f280343e;
            int i27 = iVarK.f280344f;
            if ((i27 <= 0 || i19 > i26) && (i27 >= 0 || i26 > i19)) {
                uVarN = uVarS;
                break;
            }
            while (!kotlin.jvm.internal.o.b(obj, uVarS.f308097d[i19])) {
                if (i19 == i26) {
                    uVarN = uVarS;
                    break;
                }
                i19 += i27;
            }
            uVarN = uVarS.k(i19, mutator);
        } else {
            uVarN = uVarS.n(i16, obj, i17 + 5, mutator);
        }
        return q(uVarS, uVarN, iT, i18, mutator.f308075e);
    }

    public final u o(int i16, Object obj, Object obj2, int i17, f mutator) {
        u uVarO;
        kotlin.jvm.internal.o.g(mutator, "mutator");
        int i18 = 1 << ((i16 >> i17) & 31);
        if (h(i18)) {
            int iF = f(i18);
            return (kotlin.jvm.internal.o.b(obj, this.f308097d[iF]) && kotlin.jvm.internal.o.b(obj2, x(iF))) ? p(iF, i18, mutator) : this;
        }
        if (!i(i18)) {
            return this;
        }
        int iT = t(i18);
        u uVarS = s(iT);
        if (i17 == 30) {
            ji5.i iVarK = ji5.p.k(ji5.p.l(0, uVarS.f308097d.length), 2);
            int i19 = iVarK.f280342d;
            int i26 = iVarK.f280343e;
            int i27 = iVarK.f280344f;
            if ((i27 <= 0 || i19 > i26) && (i27 >= 0 || i26 > i19)) {
                uVarO = uVarS;
            } else {
                while (true) {
                    if (!kotlin.jvm.internal.o.b(obj, uVarS.f308097d[i19]) || !kotlin.jvm.internal.o.b(obj2, uVarS.x(i19))) {
                        if (i19 == i26) {
                            break;
                        }
                        i19 += i27;
                    } else {
                        uVarO = uVarS.k(i19, mutator);
                        break;
                    }
                }
                uVarO = uVarS;
            }
        } else {
            uVarO = uVarS.o(i16, obj, obj2, i17 + 5, mutator);
        }
        return q(uVarS, uVarO, iT, i18, mutator.f308075e);
    }

    public final u p(int i16, int i17, f fVar) {
        fVar.getClass();
        fVar.c(fVar.f308079i - 1);
        fVar.f308077g = x(i16);
        Object[] objArr = this.f308097d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f308096c != fVar.f308075e) {
            return new u(i17 ^ this.f308094a, this.f308095b, y.b(objArr, i16), fVar.f308075e);
        }
        this.f308097d = y.b(objArr, i16);
        this.f308094a ^= i17;
        return this;
    }

    public final u q(u uVar, u uVar2, int i16, int i17, p1.d dVar) {
        p1.d dVar2 = this.f308096c;
        if (uVar2 == null) {
            Object[] objArr = this.f308097d;
            if (objArr.length == 1) {
                return null;
            }
            if (dVar2 != dVar) {
                return new u(this.f308094a, i17 ^ this.f308095b, y.c(objArr, i16), dVar);
            }
            this.f308097d = y.c(objArr, i16);
            this.f308095b ^= i17;
        } else if (dVar2 == dVar || uVar != uVar2) {
            return r(i16, uVar2, dVar);
        }
        return this;
    }

    public final u r(int i16, u uVar, p1.d dVar) {
        Object[] objArr = this.f308097d;
        if (objArr.length == 1 && uVar.f308097d.length == 2 && uVar.f308095b == 0) {
            uVar.f308094a = this.f308095b;
            return uVar;
        }
        if (this.f308096c == dVar) {
            objArr[i16] = uVar;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        kotlin.jvm.internal.o.f(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i16] = uVar;
        return new u(this.f308094a, this.f308095b, objArrCopyOf, dVar);
    }

    public final u s(int i16) {
        Object obj = this.f308097d[i16];
        if (obj != null) {
            return (u) obj;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
    }

    public final int t(int i16) {
        return (this.f308097d.length - 1) - Integer.bitCount((i16 - 1) & this.f308095b);
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x00cb A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final n1.t u(int r11, java.lang.Object r12, java.lang.Object r13, int r14) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n1.u.u(int, java.lang.Object, java.lang.Object, int):n1.t");
    }

    public final u v(int i16, Object obj, int i17) {
        u uVarV;
        int i18 = 1 << ((i16 >> i17) & 31);
        if (h(i18)) {
            int iF = f(i18);
            if (!kotlin.jvm.internal.o.b(obj, this.f308097d[iF])) {
                return this;
            }
            Object[] objArr = this.f308097d;
            if (objArr.length == 2) {
                return null;
            }
            return new u(this.f308094a ^ i18, this.f308095b, y.b(objArr, iF));
        }
        if (!i(i18)) {
            return this;
        }
        int iT = t(i18);
        u uVarS = s(iT);
        if (i17 == 30) {
            ji5.i iVarK = ji5.p.k(ji5.p.l(0, uVarS.f308097d.length), 2);
            int i19 = iVarK.f280342d;
            int i26 = iVarK.f280343e;
            int i27 = iVarK.f280344f;
            if ((i27 <= 0 || i19 > i26) && (i27 >= 0 || i26 > i19)) {
                uVarV = uVarS;
                break;
            }
            while (!kotlin.jvm.internal.o.b(obj, uVarS.f308097d[i19])) {
                if (i19 == i26) {
                    uVarV = uVarS;
                    break;
                }
                i19 += i27;
            }
            Object[] objArr2 = uVarS.f308097d;
            uVarV = objArr2.length == 2 ? null : new u(0, 0, y.b(objArr2, i19));
        } else {
            uVarV = uVarS.v(i16, obj, i17 + 5);
        }
        if (uVarV != null) {
            return uVarS != uVarV ? w(iT, i18, uVarV) : this;
        }
        Object[] objArr3 = this.f308097d;
        if (objArr3.length == 1) {
            return null;
        }
        return new u(this.f308094a, this.f308095b ^ i18, y.c(objArr3, iT));
    }

    public final u w(int i16, int i17, u uVar) {
        Object[] objArr = uVar.f308097d;
        if (objArr.length != 2 || uVar.f308095b != 0) {
            Object[] objArr2 = this.f308097d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            kotlin.jvm.internal.o.f(objArrCopyOf, "copyOf(this, newSize)");
            objArrCopyOf[i16] = uVar;
            return new u(this.f308094a, this.f308095b, objArrCopyOf);
        }
        if (this.f308097d.length == 1) {
            uVar.f308094a = this.f308095b;
            return uVar;
        }
        int iF = f(i17);
        Object[] objArr3 = this.f308097d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        kotlin.jvm.internal.o.f(objArrCopyOf2, "copyOf(this, newSize)");
        ph5.v.k(objArrCopyOf2, objArrCopyOf2, i16 + 2, i16 + 1, objArr3.length);
        ph5.v.k(objArrCopyOf2, objArrCopyOf2, iF + 2, iF, i16);
        objArrCopyOf2[iF] = obj;
        objArrCopyOf2[iF + 1] = obj2;
        return new u(this.f308094a ^ i17, i17 ^ this.f308095b, objArrCopyOf2);
    }

    public final Object x(int i16) {
        return this.f308097d[i16 + 1];
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public u(int i16, int i17, Object[] buffer) {
        this(i16, i17, buffer, null);
        kotlin.jvm.internal.o.g(buffer, "buffer");
    }
}
