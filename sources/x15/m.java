package x15;

import androidx.appcompat.app.AppCompatActivity;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class m extends k43.k implements q43.e {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // q43.e
    public void G2(l43.k mediaInfo, q43.k listener) {
        o.g(mediaInfo, "mediaInfo");
        o.g(listener, "listener");
        q43.f fVarE = mediaInfo.e();
        if (fVarE == null) {
            return;
        }
        listener.c(q43.j.f333073e, fVarE.b(q43.l.f333083e, q43.l.f333084f, q43.l.f333086h));
    }

    @Override // q43.e
    public q43.j I2(l43.k mediaInfo) {
        o.g(mediaInfo, "mediaInfo");
        return q43.j.f333080o;
    }
}
