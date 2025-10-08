package dj5;

import java.util.Map;
import ph5.b0;
import ph5.b1;
import ph5.q0;

/* loaded from: classes14.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r f212067d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar) {
        super(0);
        this.f212067d = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        jj5.b bVar = this.f212067d.f212049d;
        yj5.g gVarA = bVar instanceof jj5.e ? h.f212056a.a(((zi5.n) ((jj5.e) bVar)).a()) : bVar instanceof jj5.m ? h.f212056a.a(b0.c(bVar)) : null;
        Map mapD = gVarA != null ? b1.d(new oh5.l(f.f212052c, gVarA)) : null;
        return mapD == null ? q0.f327432d : mapD;
    }
}
