package vj5;

import java.lang.reflect.Field;

/* loaded from: classes14.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ a0 f383646d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(a0 a0Var) {
        super(0);
        this.f383646d = a0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // di5.a
    public Object invoke() throws IllegalAccessException, SecurityException, IllegalArgumentException {
        v vVar = v.f383645d;
        a0 a0Var = this.f383646d;
        a0Var.getClass();
        g0 g0Var = a0Var.f383561d;
        g0Var.getClass();
        g0 g0Var2 = new g0();
        Field[] declaredFields = g0.class.getDeclaredFields();
        kotlin.jvm.internal.o.f(declaredFields, "getDeclaredFields(...)");
        int length = declaredFields.length;
        ?? r76 = 0;
        int i16 = 0;
        while (i16 < length) {
            Field field = declaredFields[i16];
            if ((field.getModifiers() & 8) == 0) {
                field.setAccessible(true);
                Object obj = field.get(g0Var);
                gi5.b bVar = obj instanceof gi5.b ? (gi5.b) obj : null;
                if (bVar != null) {
                    String name = field.getName();
                    kotlin.jvm.internal.o.f(name, "getName(...)");
                    wk5.i0.w(name, "is", r76);
                    ki5.d dVarA = kotlin.jvm.internal.i0.a(g0.class);
                    String name2 = field.getName();
                    StringBuilder sb6 = new StringBuilder("get");
                    String name3 = field.getName();
                    kotlin.jvm.internal.o.f(name3, "getName(...)");
                    if (name3.length() > 0 ? true : r76) {
                        char upperCase = Character.toUpperCase(name3.charAt(r76));
                        String strSubstring = name3.substring(1);
                        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                        name3 = upperCase + strSubstring;
                    }
                    sb6.append(name3);
                    new kotlin.jvm.internal.a0(dVarA, name2, sb6.toString());
                    field.set(g0Var2, new e0(bVar.f247280a, g0Var2));
                }
            }
            i16++;
            r76 = 0;
        }
        vVar.invoke(g0Var2);
        g0Var2.f383590a = true;
        return new a0(g0Var2);
    }
}
