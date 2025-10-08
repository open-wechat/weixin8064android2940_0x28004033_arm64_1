package u75;

import java.util.List;

/* loaded from: classes.dex */
public final class w4 implements androidx.activity.result.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f371251a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o6 f371252b;

    public w4(List list, o6 o6Var) {
        this.f371251a = list;
        this.f371252b = o6Var;
    }

    @Override // androidx.activity.result.b
    public void a(Object obj) {
        List list = (List) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "after add member is " + list, null);
        this.f371252b.c(new v4(list != null ? ph5.n0.E0(list, ph5.n0.V0(this.f371251a)) : null));
    }
}
