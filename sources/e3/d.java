package e3;

import android.graphics.Typeface;
import b3.k;
import b3.p;
import di5.r;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes12.dex */
public final class d extends q implements r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f218085d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar) {
        super(4);
        this.f218085d = eVar;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        b3.r fontWeight = (b3.r) obj2;
        int i16 = ((p) obj3).f11478a;
        int i17 = ((b3.q) obj4).f11479a;
        o.g(fontWeight, "fontWeight");
        e eVar = this.f218085d;
        i iVar = new i(((k) eVar.f218087b).b((b3.h) obj, fontWeight, i16, i17));
        ((ArrayList) eVar.f218091f).add(iVar);
        return (Typeface) iVar.f218099b;
    }
}
