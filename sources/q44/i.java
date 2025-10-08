package q44;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import oh5.f0;

/* loaded from: classes6.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f333095d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar) {
        super(0);
        this.f333095d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("onAccountInitialized: start pendingDBTask size=");
        k kVar = this.f333095d;
        sb6.append(kVar.f333098e.size());
        m2.j("MicroMsg.TextStatus.PluginTextStatus", sb6.toString(), null);
        CopyOnWriteArrayList copyOnWriteArrayList = kVar.f333098e;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ((di5.a) it.next()).invoke();
        }
        copyOnWriteArrayList.clear();
        return f0.f319900a;
    }
}
