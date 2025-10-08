package s72;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.tf1;

/* loaded from: classes3.dex */
public final class r0 implements r62.a {

    /* renamed from: a */
    public final /* synthetic */ FinderObject f353274a;

    /* renamed from: b */
    public final /* synthetic */ v0 f353275b;

    public r0(FinderObject finderObject, v0 v0Var) {
        this.f353274a = finderObject;
        this.f353275b = v0Var;
    }

    @Override // r62.a
    public boolean o() {
        k0 k0Var = (k0) this.f353275b.A3(k0.class);
        if (k0Var == null) {
            return false;
        }
        return k0Var.f353066g || k0Var.f353067h;
    }

    @Override // r62.a
    public boolean p() {
        FinderObject finderObject = this.f353274a;
        return kotlin.jvm.internal.o.b(finderObject != null ? finderObject.getUsername() : null, k12.b.f285577e.m0());
    }

    @Override // r62.a
    public boolean r(LinkedList linkedList) {
        Object obj = null;
        if (linkedList == null) {
            k0 k0Var = (k0) this.f353275b.A3(k0.class);
            linkedList = k0Var != null ? k0Var.f353069m : null;
        }
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((tf1) next).getInteger(0) == 10) {
                    obj = next;
                    break;
                }
            }
            obj = (tf1) obj;
        }
        return obj != null;
    }

    @Override // r62.a
    public String s() {
        FinderObject finderObject = this.f353274a;
        String username = finderObject != null ? finderObject.getUsername() : null;
        return username == null ? "" : username;
    }
}
