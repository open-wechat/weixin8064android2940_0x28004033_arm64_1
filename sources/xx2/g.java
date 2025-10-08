package xx2;

import com.tencent.mm.sdk.storage.mvvm.MvvmStorage;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes7.dex */
public final class g extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f428217d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f428218e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(j jVar, String str) {
        super(0);
        this.f428217d = jVar;
        this.f428218e = str;
    }

    @Override // di5.a
    public Object invoke() {
        b bVarM3 = j.M3(this.f428217d, this.f428218e);
        if (bVarM3 != null) {
            MvvmStorage.F3(this.f428217d, bVarM3, false, false, 6, null);
            f fVar = this.f428217d.f428226n;
            String userName = this.f428218e;
            fVar.getClass();
            o.g(userName, "userName");
            synchronized (fVar.f428216a) {
                Iterator it = fVar.f428216a.iterator();
                o.f(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next = it.next();
                    o.f(next, "next(...)");
                    if (o.b(((b) next).field_UserName, userName)) {
                        it.remove();
                    }
                }
            }
        }
        return f0.f319900a;
    }
}
