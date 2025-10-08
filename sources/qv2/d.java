package qv2;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class d implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f340468d;

    public d(j jVar) {
        this.f340468d = jVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        j jVar = this.f340468d;
        if (jVar.f340484h == i.stopped) {
            m2.j("MicroMsg.GameJsCore", "destroy", null);
            jVar.f340484h = i.destroyed;
            jVar.f340482f.a(new f(jVar, "onDestroy"));
            e4 e4Var = new e4(new e(jVar), false);
            jVar.f340485i = e4Var;
            e4Var.c(60000L, 60000L);
        }
        return false;
    }
}
