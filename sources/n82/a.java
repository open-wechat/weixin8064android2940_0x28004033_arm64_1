package n82;

import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.y0;
import n82.b;
import oh5.f0;

/* loaded from: classes3.dex */
public final class a extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b f309390d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar) {
        super(0);
        this.f309390d = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        final b bVar = this.f309390d;
        bVar.f309391d.getLifecycle().a(new x() { // from class: com.tencent.mm.plugin.finder.live.infrastructure.coroutine.LiveScope$1$1
            @l0(m.ON_DESTROY)
            public final void onDestroy() {
                b bVar2 = bVar;
                y0.e(bVar2, null, 1, null);
                bVar2.f309391d.getLifecycle().c(this);
                bVar2.f309394g.dead();
            }
        });
        return f0.f319900a;
    }
}
