package l42;

import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import fk2.q2;
import j42.n0;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import wq4.kr2;
import wq4.lk2;

/* loaded from: classes9.dex */
public final class e extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f295687d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ lk2 f295688e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, lk2 lk2Var) {
        super(1);
        this.f295687d = fVar;
        this.f295688e = lk2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String path = (String) obj;
        o.g(path, "path");
        this.f295687d.getClass();
        lk2 lk2Var = this.f295688e;
        if (lk2Var != null) {
            Object obj2 = null;
            m2.j("Finder.InnerDropTabRedDotInterceptor", "removeShowInfoWithReport :" + lk2Var.f404135e + ' ' + path, null);
            LinkedList show_infos = lk2Var.f404137g;
            o.f(show_infos, "show_infos");
            Iterator it = show_infos.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (o.b(((kr2) next).f403377i, path)) {
                    obj2 = next;
                    break;
                }
            }
            kr2 kr2Var = (kr2) obj2;
            if (kr2Var != null) {
                q2.m(q2.f230565a, lk2Var, kr2Var, 13, null, 0L, 24, null);
            }
            n0.g(lk2Var, path, true);
        }
        return f0.f319900a;
    }
}
