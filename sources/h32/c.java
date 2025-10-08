package h32;

import b32.s1;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.m0;
import ph5.n0;
import pp2.ua;

/* loaded from: classes9.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ p f258705d;

    /* renamed from: e */
    public final /* synthetic */ String f258706e;

    /* renamed from: f */
    public final /* synthetic */ di5.l f258707f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(p pVar, String str, di5.l lVar) {
        super(1);
        this.f258705d = pVar;
        this.f258706e = str;
        this.f258707f = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List resultList = (List) obj;
        kotlin.jvm.internal.o.g(resultList, "resultList");
        ConcurrentHashMap concurrentHashMap = this.f258705d.f258812a;
        m0.c(concurrentHashMap).remove(this.f258706e);
        Object s1Var = (ua) n0.X(resultList);
        if (s1Var == null) {
            s1Var = new s1();
        }
        this.f258707f.invoke(s1Var);
        return oh5.f0.f319900a;
    }
}
