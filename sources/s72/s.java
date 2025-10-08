package s72;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.tf1;

/* loaded from: classes3.dex */
public final class s implements r62.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderObject f353300a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f353301b;

    public s(FinderObject finderObject, u uVar) {
        this.f353300a = finderObject;
        this.f353301b = uVar;
    }

    @Override // r62.a
    public boolean o() {
        k0 k0Var = (k0) this.f353301b.A3(k0.class);
        if (k0Var == null) {
            return false;
        }
        return k0Var.f353066g || k0Var.f353067h;
    }

    @Override // r62.a
    public boolean p() {
        FinderObject finderObject = this.f353300a;
        return kotlin.jvm.internal.o.b(finderObject != null ? finderObject.getUsername() : null, k12.b.f285577e.m0());
    }

    @Override // r62.a
    public boolean r(LinkedList linkedList) {
        Object obj = null;
        if (linkedList == null) {
            k0 k0Var = (k0) this.f353301b.A3(k0.class);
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
        FinderObject finderObject = this.f353300a;
        String username = finderObject != null ? finderObject.getUsername() : null;
        return username == null ? "" : username;
    }
}
