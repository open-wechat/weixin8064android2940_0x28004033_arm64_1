package k3;

import android.os.Looper;

/* loaded from: classes4.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f285890d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o oVar) {
        super(1);
        this.f285890d = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        final di5.a command = (di5.a) obj;
        kotlin.jvm.internal.o.g(command, "command");
        o oVar = this.f285890d;
        if (oVar.getHandler().getLooper() == Looper.myLooper()) {
            command.invoke();
        } else {
            oVar.getHandler().post(new Runnable() { // from class: k3.m$$a
                @Override // java.lang.Runnable
                public final void run() {
                    di5.a tmp0 = command;
                    kotlin.jvm.internal.o.g(tmp0, "$tmp0");
                    tmp0.invoke();
                }
            });
        }
        return oh5.f0.f319900a;
    }
}
