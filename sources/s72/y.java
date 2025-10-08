package s72;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.tf1;

/* loaded from: classes3.dex */
public final class y implements r62.a {

    /* renamed from: a */
    public final /* synthetic */ d0 f353490a;

    public y(d0 d0Var) {
        this.f353490a = d0Var;
    }

    @Override // r62.a
    public boolean o() {
        k0 k0Var = (k0) this.f353490a.A3(k0.class);
        if (k0Var == null) {
            return false;
        }
        return k0Var.f353066g || k0Var.f353067h;
    }

    @Override // r62.a
    public boolean p() {
        FinderItem feedObject;
        BaseFinderFeed baseFinderFeed = this.f353490a.f369882d.f369889h;
        return kotlin.jvm.internal.o.b((baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null) ? null : feedObject.field_username, k12.b.f285577e.m0());
    }

    @Override // r62.a
    public boolean r(LinkedList linkedList) {
        Object obj = null;
        if (linkedList == null) {
            k0 k0Var = (k0) this.f353490a.A3(k0.class);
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
        FinderItem feedObject;
        BaseFinderFeed baseFinderFeed = this.f353490a.f369882d.f369889h;
        String str = (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null) ? null : feedObject.field_username;
        return str == null ? "" : str;
    }
}
