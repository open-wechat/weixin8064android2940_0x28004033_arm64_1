package l84;

import android.app.NotificationManager;

/* loaded from: classes9.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ t f296724d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(t tVar) {
        super(0);
        this.f296724d = tVar;
    }

    @Override // di5.a
    public Object invoke() {
        Object systemService = this.f296724d.f296726a.getSystemService("notification");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        return (NotificationManager) systemService;
    }
}
