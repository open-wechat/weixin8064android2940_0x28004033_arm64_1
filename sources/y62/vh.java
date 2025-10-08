package y62;

import wq4.e14;

/* loaded from: classes3.dex */
public final class vh implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ti f431985a;

    public vh(ti tiVar) {
        this.f431985a = tiVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        String str;
        e14 e14Var = new e14();
        ti tiVar = this.f431985a;
        z52.h hVar = tiVar.f431806n;
        if (hVar == null || (str = hVar.field_rewardProductId) == null) {
            str = "";
        }
        e14Var.set(0, str);
        e14Var.set(1, Boolean.FALSE);
        ((zd2.k2) tiVar.business(zd2.k2.class)).f443873p.postValue(e14Var);
        return oh5.f0.f319900a;
    }
}
