package nl1;

import java.util.List;
import kotlin.jvm.internal.q;
import oh5.f0;
import pj0.r;

/* loaded from: classes2.dex */
public final class k extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f312666d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f312667e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f312668f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f312669g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(List list, g gVar, l lVar, int i16) {
        super(1);
        this.f312666d = list;
        this.f312667e = gVar;
        this.f312668f = lVar;
        this.f312669g = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        r singleTask = (r) obj;
        kotlin.jvm.internal.o.g(singleTask, "singleTask");
        List list = this.f312666d;
        new pl1.f(list, this.f312667e).j().H(new j(this.f312668f, list, this.f312669g, singleTask));
        return f0.f319900a;
    }
}
