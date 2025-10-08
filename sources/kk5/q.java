package kk5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public class q extends b {

    /* renamed from: c */
    public final ti5.g f291199c;

    /* renamed from: d */
    public final List f291200d;

    /* renamed from: e */
    public final Collection f291201e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(ti5.g gVar, List list, Collection collection, jk5.c0 c0Var) {
        super(c0Var);
        if (gVar == null) {
            k(0);
            throw null;
        }
        if (list == null) {
            k(1);
            throw null;
        }
        if (collection == null) {
            k(2);
            throw null;
        }
        if (c0Var == null) {
            k(3);
            throw null;
        }
        this.f291199c = gVar;
        this.f291200d = Collections.unmodifiableList(new ArrayList(list));
        this.f291201e = Collections.unmodifiableCollection(collection);
    }

    public static /* synthetic */ void k(int i16) {
        String str = (i16 == 4 || i16 == 5 || i16 == 6 || i16 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i16 == 4 || i16 == 5 || i16 == 6 || i16 == 7) ? 2 : 3];
        switch (i16) {
            case 1:
                objArr[0] = "parameters";
                break;
            case 2:
                objArr[0] = "supertypes";
                break;
            case 3:
                objArr[0] = "storageManager";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
                break;
            default:
                objArr[0] = "classDescriptor";
                break;
        }
        if (i16 == 4) {
            objArr[1] = "getParameters";
        } else if (i16 == 5) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i16 == 6) {
            objArr[1] = "computeSupertypes";
        } else if (i16 != 7) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
        } else {
            objArr[1] = "getSupertypeLoopChecker";
        }
        if (i16 != 4 && i16 != 5 && i16 != 6 && i16 != 7) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i16 != 4 && i16 != 5 && i16 != 6 && i16 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kk5.l
    public Collection c() {
        Collection collection = this.f291201e;
        if (collection != null) {
            return collection;
        }
        k(6);
        throw null;
    }

    @Override // kk5.l
    public ti5.c2 e() {
        return ti5.b2.f364852a;
    }

    @Override // kk5.c2
    public List getParameters() {
        List list = this.f291200d;
        if (list != null) {
            return list;
        }
        k(4);
        throw null;
    }

    @Override // kk5.c2
    public boolean j() {
        return true;
    }

    @Override // kk5.b
    /* renamed from: l */
    public ti5.g i() {
        ti5.g gVar = this.f291199c;
        if (gVar != null) {
            return gVar;
        }
        k(5);
        throw null;
    }

    public String toString() {
        String str = wj5.i.g(this.f291199c).f356873a;
        if (str != null) {
            return str;
        }
        sj5.e.a(4);
        throw null;
    }
}
