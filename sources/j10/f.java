package j10;

import kotlin.jvm.internal.q;

/* loaded from: classes7.dex */
public final class f extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f275911d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i iVar) {
        super(0);
        this.f275911d = iVar;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f275911d.f275914a.getStringExtra("msg_forward_sns_obj_id");
        return stringExtra == null ? "" : stringExtra;
    }
}
