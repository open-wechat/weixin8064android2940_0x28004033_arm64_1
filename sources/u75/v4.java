package u75;

import com.tencent.pigeon.voipmp.ILinkVoIPFlutterFeature;
import java.util.Set;

/* loaded from: classes.dex */
public final class v4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Set f371243d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4(Set set) {
        super(1);
        this.f371243d = set;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ILinkVoIPFlutterFeature it = (ILinkVoIPFlutterFeature) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Set set = this.f371243d;
        it.onMemberInvitedChanges(set != null ? ph5.n0.Q0(set) : ph5.p0.f327427d, u4.f371211d);
        return oh5.f0.f319900a;
    }
}
