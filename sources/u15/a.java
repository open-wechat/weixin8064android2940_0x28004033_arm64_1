package u15;

import android.content.Intent;
import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;
import oh5.f0;

/* loaded from: classes9.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f368962d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(d dVar) {
        super(0);
        this.f368962d = dVar;
    }

    @Override // di5.a
    public Object invoke() throws ClassNotFoundException {
        while (true) {
            d dVar = this.f368962d;
            if (!(!dVar.f368966b.isEmpty()) || !AppUIForegroundOwner.INSTANCE.isForeground()) {
                break;
            }
            Intent intent = (Intent) dVar.f368966b.poll();
            if (intent != null) {
                dVar.a(intent);
            }
        }
        return f0.f319900a;
    }
}
