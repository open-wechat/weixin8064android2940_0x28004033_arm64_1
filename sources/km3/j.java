package km3;

import com.tencent.mm.plugin.ringtone.widget.at.RingtoneAtSomeoneLiveList;
import com.tencent.mm.plugin.ringtone.widget.at.RingtoneAtSomeoneSearchDataSource;
import pb3.n0;

/* loaded from: classes.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n f291496d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(n nVar) {
        super(0);
        this.f291496d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        n nVar = this.f291496d;
        return new RingtoneAtSomeoneLiveList((c) ((oh5.n) nVar.f291504v).getValue(), (RingtoneAtSomeoneSearchDataSource) ((oh5.n) nVar.f291505w).getValue(), new n0(), nVar);
    }
}
