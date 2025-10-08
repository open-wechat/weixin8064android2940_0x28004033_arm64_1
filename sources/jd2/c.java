package jd2;

import com.tencent.mm.modelbase.f;
import di5.l;
import oh5.f0;

/* loaded from: classes.dex */
public final class c implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f279351a;

    public c(l lVar) {
        this.f279351a = lVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        l lVar;
        f fVar = (f) obj;
        int i16 = fVar.f66521b;
        if (i16 == 0 && fVar.f66520a == 0 && (lVar = this.f279351a) != null) {
            lVar.invoke(Integer.valueOf(i16));
        }
        return f0.f319900a;
    }
}
