package j10;

import kotlin.jvm.internal.q;

/* loaded from: classes7.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f275909d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(i iVar) {
        super(0);
        this.f275909d = iVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Long.valueOf(this.f275909d.f275914a.getLongExtra("Retr_Msg_Svr_Id", 0L));
    }
}
