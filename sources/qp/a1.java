package qp;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r4 f338583d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(r4 r4Var) {
        super(0);
        this.f338583d = r4Var;
    }

    @Override // di5.a
    public Object invoke() {
        return String.valueOf(this.f338583d.getBoolean("effect", true));
    }
}
