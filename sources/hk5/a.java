package hk5;

import kotlin.jvm.internal.o;
import uj5.l;
import uj5.u;
import wk5.i0;

/* loaded from: classes14.dex */
public final class a extends fk5.a {

    /* renamed from: q, reason: collision with root package name */
    public static final a f262450q = new a();

    public a() {
        l lVar = new l();
        oj5.c.a(lVar);
        u packageFqName = oj5.c.f320264a;
        o.f(packageFqName, "packageFqName");
        u constructorAnnotation = oj5.c.f320266c;
        o.f(constructorAnnotation, "constructorAnnotation");
        u classAnnotation = oj5.c.f320265b;
        o.f(classAnnotation, "classAnnotation");
        u functionAnnotation = oj5.c.f320267d;
        o.f(functionAnnotation, "functionAnnotation");
        u propertyAnnotation = oj5.c.f320268e;
        o.f(propertyAnnotation, "propertyAnnotation");
        u propertyGetterAnnotation = oj5.c.f320269f;
        o.f(propertyGetterAnnotation, "propertyGetterAnnotation");
        u propertySetterAnnotation = oj5.c.f320270g;
        o.f(propertySetterAnnotation, "propertySetterAnnotation");
        u enumEntryAnnotation = oj5.c.f320272i;
        o.f(enumEntryAnnotation, "enumEntryAnnotation");
        u compileTimeValue = oj5.c.f320271h;
        o.f(compileTimeValue, "compileTimeValue");
        u parameterAnnotation = oj5.c.f320273j;
        o.f(parameterAnnotation, "parameterAnnotation");
        u typeAnnotation = oj5.c.f320274k;
        o.f(typeAnnotation, "typeAnnotation");
        u typeParameterAnnotation = oj5.c.f320275l;
        o.f(typeParameterAnnotation, "typeParameterAnnotation");
        super(lVar, packageFqName, constructorAnnotation, classAnnotation, functionAnnotation, null, propertyAnnotation, propertyGetterAnnotation, propertySetterAnnotation, null, null, null, enumEntryAnnotation, compileTimeValue, parameterAnnotation, typeAnnotation, typeParameterAnnotation);
    }

    public final String a(sj5.c fqName) {
        String strH;
        o.g(fqName, "fqName");
        StringBuilder sb6 = new StringBuilder();
        String strB = fqName.b();
        o.f(strB, "asString(...)");
        sb6.append(i0.s(strB, '.', '/', false, 4, null));
        sb6.append('/');
        if (fqName.d()) {
            strH = "default-package";
        } else {
            strH = fqName.f().h();
            o.f(strH, "asString(...)");
        }
        sb6.append(strH.concat(".kotlin_builtins"));
        return sb6.toString();
    }
}
