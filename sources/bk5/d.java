package bk5;

/* loaded from: classes14.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f16868a;

    public d(String str) {
        if (str != null) {
            this.f16868a = str;
        } else {
            a(5);
            throw null;
        }
    }

    public static /* synthetic */ void a(int i16) {
        String str = (i16 == 3 || i16 == 6 || i16 == 7 || i16 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i16 == 3 || i16 == 6 || i16 == 7 || i16 == 8) ? 2 : 3];
        switch (i16) {
            case 1:
                objArr[0] = "classId";
                break;
            case 2:
            case 4:
                objArr[0] = "fqName";
                break;
            case 3:
            case 6:
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
                break;
            case 5:
            default:
                objArr[0] = "internalName";
                break;
        }
        if (i16 == 3) {
            objArr[1] = "byFqNameWithoutInnerClasses";
        } else if (i16 == 6) {
            objArr[1] = "getFqNameForClassNameWithoutDollars";
        } else if (i16 == 7) {
            objArr[1] = "getPackageFqName";
        } else if (i16 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
        } else {
            objArr[1] = "getInternalName";
        }
        switch (i16) {
            case 1:
                objArr[2] = "byClassId";
                break;
            case 2:
            case 4:
                objArr[2] = "byFqNameWithoutInnerClasses";
                break;
            case 3:
            case 6:
            case 7:
            case 8:
                break;
            case 5:
                objArr[2] = "<init>";
                break;
            default:
                objArr[2] = "byInternalName";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i16 != 3 && i16 != 6 && i16 != 7 && i16 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static d b(sj5.b bVar) {
        if (bVar == null) {
            a(1);
            throw null;
        }
        sj5.c cVarH = bVar.h();
        String strReplace = bVar.i().b().replace('.', '$');
        if (cVarH.d()) {
            return new d(strReplace);
        }
        return new d(cVarH.b().replace('.', '/') + "/" + strReplace);
    }

    public static d c(sj5.c cVar) {
        if (cVar != null) {
            return new d(cVar.b().replace('.', '/'));
        }
        a(2);
        throw null;
    }

    public static d d(String str) {
        if (str != null) {
            return new d(str);
        }
        a(0);
        throw null;
    }

    public String e() {
        String str = this.f16868a;
        if (str != null) {
            return str;
        }
        a(8);
        throw null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        return this.f16868a.equals(((d) obj).f16868a);
    }

    public int hashCode() {
        return this.f16868a.hashCode();
    }

    public String toString() {
        return this.f16868a;
    }
}
