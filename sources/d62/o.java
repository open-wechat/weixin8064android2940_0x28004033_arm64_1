package d62;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.live.plugin.gi0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c62.a f208374d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f208375e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(c62.a aVar, q qVar) {
        super(0);
        this.f208374d = aVar;
        this.f208375e = qVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        c62.a aVar = this.f208374d;
        boolean z16 = aVar.f19814g instanceof gi0;
        q qVar = this.f208375e;
        if (z16) {
            qVar.C1();
        } else {
            qVar.u1(aVar.f19811d);
        }
        return f0.f319900a;
    }
}
