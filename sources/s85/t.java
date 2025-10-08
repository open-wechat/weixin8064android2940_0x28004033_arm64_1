package s85;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* loaded from: classes13.dex */
public final class t implements androidx.activity.result.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f353993a;

    public t(ArrayList arrayList) {
        this.f353993a = arrayList;
    }

    @Override // androidx.activity.result.b
    public void a(Object obj) {
        List list = (List) obj;
        m2.j("MicroMsg.VoIPMP.CoreV2", "after add member is " + list, null);
        Set setE0 = list != null ? ph5.n0.E0(list, ph5.n0.V0(this.f353993a)) : null;
        com.tencent.mm.plugin.voipmp.platform.f0.f167272b.e(new ArrayList(setE0 != null ? ph5.n0.Q0(setE0) : null), s.f353977a);
    }
}
