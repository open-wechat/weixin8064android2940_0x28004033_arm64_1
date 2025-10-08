package mm2;

import di5.l;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.o;
import oh5.f0;

/* loaded from: classes13.dex */
public final /* synthetic */ class d extends m implements l {
    public d(Object obj) {
        super(1, obj, e.class, "onAddTask", "onAddTask(Ljava/lang/String;)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String p06 = (String) obj;
        o.g(p06, "p0");
        e eVar = (e) this.receiver;
        eVar.f305897o.add(p06);
        eVar.f305896n.put(p06, Float.valueOf(0.0f));
        return f0.f319900a;
    }
}
