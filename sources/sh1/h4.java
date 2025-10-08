package sh1;

import java.util.Iterator;

/* loaded from: classes7.dex */
public final class h4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k4 f356251d;

    /* renamed from: e */
    public final /* synthetic */ jh1.f0 f356252e;

    /* renamed from: f */
    public final /* synthetic */ float f356253f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4(k4 k4Var, jh1.f0 f0Var, float f16) {
        super(0);
        this.f356251d = k4Var;
        this.f356252e = f0Var;
        this.f356253f = f16;
    }

    @Override // di5.a
    public Object invoke() {
        jh1.f0 f0Var;
        k4 k4Var = this.f356251d;
        Iterator it = k4Var.f356291e.iterator();
        int i16 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            f0Var = this.f356252e;
            if (!zHasNext) {
                i16 = -1;
                break;
            }
            if (((com.tencent.wechat.aff.affroam.g) it.next()).f202440d == f0Var.f279950i) {
                break;
            }
            i16++;
        }
        StringBuilder sb6 = new StringBuilder("pkgId=");
        sb6.append(f0Var.f279950i);
        sb6.append(", position = ");
        sb6.append(i16);
        sb6.append(", percentage=");
        float f16 = this.f356253f;
        sb6.append(f16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectPackageUI", sb6.toString(), null);
        if (i16 != -1) {
            k4Var.notifyItemChanged(i16, ph5.c0.i(1, Float.valueOf(f16), f0Var));
        }
        return oh5.f0.f319900a;
    }
}
