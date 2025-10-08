package sm1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class d implements b5.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p0 f357333a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f357334b;

    public d(p0 p0Var, int i16) {
        this.f357333a = p0Var;
        this.f357334b = i16;
    }

    @Override // b5.h
    public final void a(b5.j jVar) {
        int i16 = this.f357334b;
        p0 p0Var = this.f357333a;
        if (jVar == null) {
            m2.j("MicroMsg.CardViewUtils", "getPrimaryColor, palette generated fail", null);
            ((b) p0Var).a(i16);
            return;
        }
        b5.i iVar = jVar.f12534d;
        if (iVar != null) {
            ((b) p0Var).a(iVar.f12524d);
        } else {
            m2.j("MicroMsg.CardViewUtils", "getPrimaryColor, palette generated but swatch is null", null);
            ((b) p0Var).a(i16);
        }
    }
}
