package cw;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Random;
import tq4.mg;
import tq4.og;
import tq4.qg;
import wq4.rn5;

/* loaded from: classes4.dex */
public class b extends og implements mg {

    /* renamed from: a, reason: collision with root package name */
    public final rn5 f206454a;

    public b(String str, int i16, int i17) {
        rn5 rn5Var = new rn5();
        this.f206454a = rn5Var;
        rn5Var.setBaseRequest(qg.a(this));
        rn5Var.f409185d = i16;
        rn5Var.f409186e = i17;
        rn5Var.f409187f = str;
        Integer numValueOf = Integer.valueOf(i16);
        Integer numValueOf2 = Integer.valueOf(i17);
        boolean z16 = x8.f182599a;
        rn5Var.f409188g = String.format("cmd_%d_%s_%d_%d", numValueOf, str, numValueOf2, Integer.valueOf(new Random().nextInt()));
    }

    @Override // tq4.mg
    public int getFuncId() {
        return 17907;
    }

    @Override // tq4.mg
    public byte[] toProtoBuf() {
        return this.f206454a.toByteArray();
    }
}
