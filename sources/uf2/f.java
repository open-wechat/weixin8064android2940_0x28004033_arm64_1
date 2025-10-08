package uf2;

import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import xm2.o9;

/* loaded from: classes2.dex */
public final class f extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f372628d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar) {
        super(1);
        this.f372628d = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object it = (o9) obj;
        o.g(it, "it");
        g gVar = it instanceof g ? (g) it : null;
        g gVar2 = this.f372628d;
        boolean zB = o.b(gVar, gVar2);
        m2.j("FinderMusicTPPlayer", "release " + gVar2.hashCode() + ' ' + zB, null);
        return Boolean.valueOf(zB);
    }
}
