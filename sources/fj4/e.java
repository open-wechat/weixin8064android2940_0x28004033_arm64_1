package fj4;

import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCString;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class e extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f229836d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(r rVar) {
        super(1);
        this.f229836d = rVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String path = (String) obj;
        kotlin.jvm.internal.o.g(path, "path");
        r rVar = this.f229836d;
        if (rVar != null) {
            rVar.a(new IPCString(path));
        }
        return f0.f319900a;
    }
}
