package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class i7 extends k7 {

    /* renamed from: c */
    public static final Class f26811c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    public i7(h7 h7Var) {
        super(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List d(Object obj, long j16, int i16) {
        f7 f7Var;
        List list = (List) ib.o(obj, j16);
        if (list.isEmpty()) {
            List f7Var2 = list instanceof g7 ? new f7(i16) : ((list instanceof f9) && (list instanceof v6)) ? ((v6) list).C(i16) : new ArrayList(i16);
            ib.w(obj, j16, f7Var2);
            return f7Var2;
        }
        if (f26811c.isAssignableFrom(list.getClass())) {
            ArrayList arrayList = new ArrayList(list.size() + i16);
            arrayList.addAll(list);
            ib.w(obj, j16, arrayList);
            f7Var = arrayList;
        } else {
            if (!(list instanceof cb)) {
                if (!(list instanceof f9) || !(list instanceof v6)) {
                    return list;
                }
                v6 v6Var = (v6) list;
                if (((h) v6Var).f26761d) {
                    return list;
                }
                v6 v6VarC = v6Var.C(list.size() + i16);
                ib.w(obj, j16, v6VarC);
                return v6VarC;
            }
            f7 f7Var3 = new f7(list.size() + i16);
            f7Var3.addAll((cb) list);
            ib.w(obj, j16, f7Var3);
            f7Var = f7Var3;
        }
        return f7Var;
    }

    @Override // com.google.protobuf.k7
    public void a(Object obj, long j16) {
        Object objUnmodifiableList;
        List list = (List) ib.o(obj, j16);
        if (list instanceof g7) {
            objUnmodifiableList = ((g7) list).b();
        } else {
            if (f26811c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof f9) && (list instanceof v6)) {
                h hVar = (h) ((v6) list);
                if (hVar.f26761d) {
                    hVar.f26761d = false;
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        ib.w(obj, j16, objUnmodifiableList);
    }

    @Override // com.google.protobuf.k7
    public void b(Object obj, Object obj2, long j16) {
        List list = (List) ib.o(obj2, j16);
        List listD = d(obj, j16, list.size());
        int size = listD.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            listD.addAll(list);
        }
        if (size > 0) {
            list = listD;
        }
        ib.w(obj, j16, list);
    }

    @Override // com.google.protobuf.k7
    public List c(Object obj, long j16) {
        return d(obj, j16, 10);
    }
}
