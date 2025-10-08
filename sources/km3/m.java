package km3;

import com.tencent.mm.plugin.ringtone.widget.at.RingtoneAtSomeoneSearchDataSource;

/* loaded from: classes.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n f291499d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar) {
        super(0);
        this.f291499d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        RingtoneAtSomeoneSearchDataSource ringtoneAtSomeoneSearchDataSource = new RingtoneAtSomeoneSearchDataSource();
        this.f291499d.getLifecycle().a(ringtoneAtSomeoneSearchDataSource);
        return ringtoneAtSomeoneSearchDataSource;
    }
}
