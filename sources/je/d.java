package je;

import java.util.LinkedList;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class d extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f279553d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f279554e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(di5.l lVar, LinkedList linkedList) {
        super(1);
        this.f279553d = lVar;
        this.f279554e = linkedList;
    }

    @Override // di5.l
    public Object invoke(Object e16) {
        o.g(e16, "e");
        Object objInvoke = this.f279553d.invoke(e16);
        if (objInvoke != null) {
            this.f279554e.add(objInvoke);
        }
        return f0.f319900a;
    }
}
