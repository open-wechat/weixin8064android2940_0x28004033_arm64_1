package h65;

/* loaded from: classes9.dex */
public abstract class j {

    /* renamed from: a */
    public Object[] f259497a;

    public static a b(Object obj) {
        a aVar = new a();
        aVar.f259497a = new Object[]{obj};
        return aVar;
    }

    public static b c(Object obj, Object obj2) {
        b bVar = new b();
        bVar.f259497a = new Object[]{obj, obj2};
        return bVar;
    }

    public static c d(Object obj, Object obj2, Object obj3) {
        c cVar = new c();
        cVar.f259497a = new Object[]{obj, obj2, obj3};
        return cVar;
    }

    public static d e(Object obj, Object obj2, Object obj3, Object obj4) {
        d dVar = new d();
        dVar.f259497a = new Object[]{obj, obj2, obj3, obj4};
        return dVar;
    }

    public static e f(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        e eVar = new e();
        eVar.f259497a = new Object[]{obj, obj2, obj3, obj4, obj5};
        return eVar;
    }

    public static f g(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        f fVar = new f();
        fVar.f259497a = new Object[]{obj, obj2, obj3, obj4, obj5, obj6};
        return fVar;
    }

    public Object a(int i16) {
        Object[] objArr = this.f259497a;
        if (objArr.length <= i16) {
            return null;
        }
        return objArr[i16];
    }

    public int h() {
        Object[] objArr = this.f259497a;
        if (objArr == null) {
            return 0;
        }
        return objArr.length;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        boolean z16 = true;
        for (Object obj : this.f259497a) {
            if (z16) {
                z16 = false;
            } else {
                sb6.append(",");
            }
            sb6.append(obj);
        }
        return sb6.toString();
    }
}
