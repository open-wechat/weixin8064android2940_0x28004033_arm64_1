package i10;

import kotlin.jvm.internal.q;

/* loaded from: classes7.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f266179d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(i iVar) {
        super(0);
        this.f266179d = iVar;
    }

    @Override // di5.a
    public Object invoke() {
        i iVar = this.f266179d;
        String stringExtra = iVar.getIntent().getStringExtra("Retr_Msg_view_model");
        if (stringExtra == null) {
            stringExtra = "";
        }
        cn.a aVarJ3 = iVar.J3();
        aVarJ3.fromXml(stringExtra);
        return aVarJ3;
    }
}
