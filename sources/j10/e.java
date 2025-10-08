package j10;

import kotlin.jvm.internal.q;

/* loaded from: classes7.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f275910d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(i iVar) {
        super(0);
        this.f275910d = iVar;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f275910d.f275914a.getStringExtra("Retr_MsgTalker");
        return stringExtra == null ? "" : stringExtra;
    }
}
