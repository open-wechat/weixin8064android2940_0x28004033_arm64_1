package ph5;

import java.util.Map;

/* loaded from: classes.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f327407d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar) {
        super(1);
        this.f327407d = jVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Map.Entry it = (Map.Entry) obj;
        kotlin.jvm.internal.o.g(it, "it");
        j jVar = this.f327407d;
        jVar.getClass();
        StringBuilder sb6 = new StringBuilder();
        Object key = it.getKey();
        sb6.append(key == jVar ? "(this Map)" : String.valueOf(key));
        sb6.append('=');
        Object value = it.getValue();
        sb6.append(value != jVar ? String.valueOf(value) : "(this Map)");
        return sb6.toString();
    }
}
