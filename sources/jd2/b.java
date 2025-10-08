package jd2;

import com.tencent.mm.modelbase.f;
import di5.q;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import oh5.f0;
import wq4.ls2;

/* loaded from: classes.dex */
public final class b implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f279350a;

    public b(q qVar) {
        this.f279350a = qVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        f fVar = (f) obj;
        q qVar = this.f279350a;
        if (qVar == null) {
            return null;
        }
        Integer numValueOf = Integer.valueOf(fVar.f66521b);
        LinkedList list = ((ls2) fVar.f66523d).getList(2);
        o.f(list, "getSong_infos(...)");
        LinkedList list2 = ((ls2) fVar.f66523d).getList(1);
        o.f(list2, "getBlock_song_names(...)");
        qVar.invoke(numValueOf, list, list2);
        return f0.f319900a;
    }
}
