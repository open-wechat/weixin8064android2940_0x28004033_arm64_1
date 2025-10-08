package mh1;

import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.u2;
import java.io.File;
import v55.i1;

/* loaded from: classes11.dex */
public final class k {

    /* renamed from: a */
    public final r f304955a;

    /* renamed from: b */
    public final u2 f304956b;

    /* renamed from: c */
    public final u2 f304957c;

    /* renamed from: d */
    public final SparseArray f304958d;

    public k(r rootDocument, int i16) {
        kotlin.jvm.internal.o.g(rootDocument, "rootDocument");
        this.f304955a = rootDocument;
        this.f304956b = new u2(i16);
        this.f304957c = new u2(i16);
        this.f304958d = new SparseArray();
    }

    public final r a(String path, boolean z16) {
        kotlin.jvm.internal.o.g(path, "path");
        return (r) i1.a("getDocument", new j(this, path, z16));
    }

    public final r b(String str) {
        Object obj;
        if ((str == null || str.length() == 0) || kotlin.jvm.internal.o.b(str, "/")) {
            return this.f304955a;
        }
        r rVar = (r) this.f304956b.get(str);
        if (rVar != null) {
            return rVar;
        }
        r rVarC = this.f304955a.c(str);
        if (rVarC != null) {
            this.f304956b.put(str, rVarC);
            return rVarC;
        }
        File file = new File(str);
        r rVarB = b(file.getParent());
        r rVar2 = null;
        if (rVarB == null) {
            return null;
        }
        int iHashCode = str.hashCode();
        Object obj2 = this.f304958d.get(iHashCode);
        if (obj2 == null) {
            synchronized (this.f304958d) {
                Object obj3 = this.f304958d.get(iHashCode);
                if (obj3 == null) {
                    obj = new byte[0];
                    this.f304958d.put(iHashCode, obj);
                } else {
                    obj = obj3;
                }
            }
            obj2 = obj;
        }
        synchronized (obj2) {
            r rVar3 = (r) this.f304956b.get(str);
            if (rVar3 != null) {
                return rVar3;
            }
            String name = file.getName();
            kotlin.jvm.internal.o.f(name, "getName(...)");
            r rVarH = rVarB.h(name);
            if (rVarH != null) {
                this.f304956b.put(str, rVarH);
                rVar2 = rVarH;
            }
            return rVar2;
        }
    }
}
