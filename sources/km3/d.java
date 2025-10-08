package km3;

import c75.r;
import km3.o;
import km3.s;
import pb3.t0;

/* loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n f291490d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(n nVar) {
        super(0);
        this.f291490d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new t0(this.f291490d.C(), new c75.s() { // from class: com.tencent.mm.plugin.ringtone.widget.at.RingtoneAtSomeoneDialog$buildItemConvertFactory$1
            @Override // c75.s
            public r getItemConvert(int type) {
                return type == 1 ? new s() : new o();
            }
        }, false, 4, null);
    }
}
