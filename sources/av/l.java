package av;

import com.tencent.mm.ipcinvoker.type.IPCString;
import yt.z2;

/* loaded from: classes13.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z2 f9447d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(z2 z2Var) {
        super(1);
        this.f9447d = z2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.ipcinvoker.r rVar = ((com.tencent.mm.plugin.appbrand.jsapi.biz.n) this.f9447d).f75495a;
        if (rVar != null) {
            rVar.a(new IPCString(it));
        }
        return oh5.f0.f319900a;
    }
}
