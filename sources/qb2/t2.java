package qb2;

import com.tencent.mm.ui.MMActivity;
import wq4.cz1;

/* loaded from: classes3.dex */
public final class t2 implements g32.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMActivity f334933a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.p f334934b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f334935c;

    public t2(MMActivity mMActivity, di5.p pVar, boolean z16) {
        this.f334933a = mMActivity;
        this.f334934b = pVar;
        this.f334935c = z16;
    }

    @Override // g32.u1
    public void a(int i16, int i17, String str, cz1 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        ah0.v.V(new s2(this.f334933a, i16, i17, this.f334934b, resp, this.f334935c));
    }
}
