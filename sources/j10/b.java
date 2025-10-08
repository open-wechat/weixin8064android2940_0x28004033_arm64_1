package j10;

import kotlin.jvm.internal.q;

/* loaded from: classes7.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f275907d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(i iVar) {
        super(0);
        this.f275907d = iVar;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f275907d.f275914a.getStringExtra("Retr_File_Name");
        return stringExtra == null ? "" : stringExtra;
    }
}
