package oi5;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;
import ni5.o4;

/* loaded from: classes14.dex */
public final class r0 implements k {

    /* renamed from: a */
    public final boolean f320137a;

    /* renamed from: b */
    public final k f320138b;

    /* renamed from: c */
    public final Member f320139c;

    /* renamed from: d */
    public final p0 f320140d;

    /* renamed from: e */
    public final ji5.k[] f320141e;

    /* renamed from: f */
    public final boolean f320142f;

    /* JADX WARN: Removed duplicated region for block: B:222:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x01ba A[LOOP:3: B:273:0x01b4->B:275:0x01ba, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:278:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0311  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public r0(ti5.d r11, oi5.k r12, boolean r13) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 845
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oi5.r0.<init>(ti5.d, oi5.k, boolean):void");
    }

    @Override // oi5.k
    public List a() {
        return this.f320138b.a();
    }

    @Override // oi5.k
    public Member b() {
        return this.f320139c;
    }

    @Override // oi5.k
    public Object call(Object[] args) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object objInvoke;
        Object objE;
        Object objE2;
        kotlin.jvm.internal.o.g(args, "args");
        p0 p0Var = this.f320140d;
        ji5.k kVar = p0Var.f320129a;
        List[] listArr = p0Var.f320130b;
        Method method = p0Var.f320131c;
        if (!kVar.isEmpty()) {
            boolean z16 = this.f320142f;
            int i16 = kVar.f280343e;
            int i17 = kVar.f280342d;
            if (z16) {
                qh5.e eVar = new qh5.e(args.length);
                for (int i18 = 0; i18 < i17; i18++) {
                    eVar.add(args[i18]);
                }
                if (i17 <= i16) {
                    while (true) {
                        List<Method> list = listArr[i17];
                        Object obj = args[i17];
                        if (list != null) {
                            for (Method method2 : list) {
                                if (obj != null) {
                                    objE2 = method2.invoke(obj, new Object[0]);
                                } else {
                                    Class<?> returnType = method2.getReturnType();
                                    kotlin.jvm.internal.o.f(returnType, "getReturnType(...)");
                                    objE2 = o4.e(returnType);
                                }
                                eVar.add(objE2);
                            }
                        } else {
                            eVar.add(obj);
                        }
                        if (i17 == i16) {
                            break;
                        }
                        i17++;
                    }
                }
                int i19 = i16 + 1;
                int length = args.length - 1;
                if (i19 <= length) {
                    while (true) {
                        eVar.add(args[i19]);
                        if (i19 == length) {
                            break;
                        }
                        i19++;
                    }
                }
                args = ph5.b0.a(eVar).toArray(new Object[0]);
            } else {
                int length2 = args.length;
                Object[] objArr = new Object[length2];
                int i26 = 0;
                while (i26 < length2) {
                    if (i26 <= i16 && i17 <= i26) {
                        List list2 = listArr[i26];
                        Method method3 = list2 != null ? (Method) ph5.n0.x0(list2) : null;
                        objE = args[i26];
                        if (method3 != null) {
                            if (objE != null) {
                                objE = method3.invoke(objE, new Object[0]);
                            } else {
                                Class<?> returnType2 = method3.getReturnType();
                                kotlin.jvm.internal.o.f(returnType2, "getReturnType(...)");
                                objE = o4.e(returnType2);
                            }
                        }
                    } else {
                        objE = args[i26];
                    }
                    objArr[i26] = objE;
                    i26++;
                }
                args = objArr;
            }
        }
        Object objCall = this.f320138b.call(args);
        return (objCall == uh5.a.f373049d || method == null || (objInvoke = method.invoke(null, objCall)) == null) ? objCall : objInvoke;
    }

    @Override // oi5.k
    public Type getReturnType() {
        return this.f320138b.getReturnType();
    }
}
