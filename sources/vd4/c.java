package vd4;

import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f380982d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(h hVar) {
        super(1);
        this.f380982d = hVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ByteBuffer data = (ByteBuffer) obj;
        kotlin.jvm.internal.o.g(data, "data");
        h hVar = this.f380982d;
        r1 r1Var = hVar.f381071l;
        if (r1Var != null) {
            h.o(hVar, data, r1Var.f346954x, r1Var.f346955y, false);
        }
        return oh5.f0.f319900a;
    }
}
