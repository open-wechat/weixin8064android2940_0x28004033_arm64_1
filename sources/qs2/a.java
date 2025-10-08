package qs2;

import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes9.dex */
public final class a extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f339506d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f339507e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, h hVar) {
        super(1);
        this.f339506d = gVar;
        this.f339507e = hVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        os2.a state = (os2.a) obj;
        o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof os2.c)) {
            g gVar = this.f339506d;
            gVar.e(this.f339507e.getWebView(), ((os2.c) dVar).f322120b / fi5.d.b(is4.a.g(gVar.f339521h)));
        }
        return f0.f319900a;
    }
}
