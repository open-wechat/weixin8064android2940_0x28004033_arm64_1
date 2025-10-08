package h82;

import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wk5.n0;

/* loaded from: classes.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f259852d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(String str, Continuation continuation) {
        super(2, continuation);
        this.f259852d = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f259852d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean z16 = false;
        String str = this.f259852d;
        if (str == null || str.length() == 0) {
            return Boolean.FALSE;
        }
        Object obj2 = ((LinkedHashMap) x.f259887e).get(str);
        Boolean bool = Boolean.TRUE;
        if (kotlin.jvm.internal.o.b(obj2, bool)) {
            return bool;
        }
        Iterable iterableT = w6.t(str, false);
        if (iterableT != null) {
            Iterator it = iterableT.iterator();
            boolean z17 = false;
            while (it.hasNext()) {
                String name = ((x1) it.next()).f199918b;
                kotlin.jvm.internal.o.f(name, "name");
                if (n0.y(name, "manifest.json", false)) {
                    z17 = true;
                }
            }
            z16 = z17;
        }
        if (z16) {
            x.f259887e.put(str, Boolean.TRUE);
        }
        return Boolean.valueOf(z16);
    }
}
