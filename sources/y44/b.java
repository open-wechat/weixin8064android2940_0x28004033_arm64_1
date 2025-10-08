package y44;

import e54.x;
import ht4.l0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class b implements wm.b {

    /* renamed from: a */
    public final int f429749a;

    public b(int i16, int i17, int i18, kotlin.jvm.internal.i iVar) {
        this.f429749a = (i18 & 2) != 0 ? 1 : i17;
    }

    @Override // wm.b
    public List a(int i16) {
        l0 l0VarC = c();
        o.e(l0VarC, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.conversation.storage.TextStatusConversationStorage");
        return ((c54.a) l0VarC).S0(i16, 60, null, this.f429749a);
    }

    @Override // wm.b
    public List b() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        LinkedList linkedList = new LinkedList();
        l0 l0VarC = c();
        o.e(l0VarC, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.conversation.storage.TextStatusConversationStorage");
        List listS0 = ((c54.a) l0VarC).S0(0, 15, null, this.f429749a);
        if (!listS0.isEmpty()) {
            linkedList.addAll(listS0);
        }
        x.f218689d.p().getClass();
        return linkedList;
    }

    @Override // wm.b
    public l0 c() {
        return x.f218689d.n();
    }
}
