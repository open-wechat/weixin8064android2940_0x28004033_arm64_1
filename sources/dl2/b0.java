package dl2;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import rg0.j1;
import wq4.yd2;

/* loaded from: classes2.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yd2 f214810d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(yd2 yd2Var) {
        super(0);
        this.f214810d = yd2Var;
    }

    @Override // di5.a
    public Object invoke() {
        j1.u().d().x(y2.USERINFO_FINDER_OBJECT_WORDING_CONFIG_STRING_SYNC, x8.l(this.f214810d.toByteArray()));
        return oh5.f0.f319900a;
    }
}
