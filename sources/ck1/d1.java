package ck1;

import wq4.im;

/* loaded from: classes7.dex */
public class d1 implements rw4.e {

    /* renamed from: a */
    public final /* synthetic */ f1 f24448a;

    public d1(f1 f1Var) {
        this.f24448a = f1Var;
    }

    @Override // rw4.e
    public int a() {
        return this.f24448a.getCount();
    }

    @Override // rw4.e
    public String b(int i16) {
        if (i16 >= 0) {
            f1 f1Var = this.f24448a;
            if (i16 < f1Var.getCount()) {
                im imVar = (im) f1Var.getItem(i16);
                if (imVar == null) {
                    return null;
                }
                return imVar.f401714d;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.EnterpriseBizListAdapter", "pos is invalid", null);
        return null;
    }
}
