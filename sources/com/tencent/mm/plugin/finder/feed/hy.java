package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class hy implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ qy f101089d;

    /* renamed from: e */
    public final /* synthetic */ int f101090e;

    /* renamed from: f */
    public final /* synthetic */ sf2.h5 f101091f;

    /* renamed from: g */
    public final /* synthetic */ ay f101092g;

    public hy(qy qyVar, int i16, sf2.h5 h5Var, ay ayVar) {
        this.f101089d = qyVar;
        this.f101090e = i16;
        this.f101091f = h5Var;
        this.f101092g = ayVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qy qyVar = this.f101089d;
        qyVar.getClass();
        s65.q3 q3Var = new s65.q3(0);
        q3Var.f352589b = this.f101090e;
        q3Var.f352592e = this.f101091f;
        int iOrdinal = this.f101092g.ordinal();
        or orVar = qyVar.f103016c;
        if (iOrdinal == 0) {
            if (orVar != null) {
                ((gz) orVar).g().Q(q3Var);
            }
        } else if (iOrdinal == 1) {
            if (orVar != null) {
                ((gz) orVar).g().O(q3Var);
            }
        } else if (iOrdinal == 2 && orVar != null) {
            ((gz) orVar).g().Q(q3Var);
        }
    }
}
