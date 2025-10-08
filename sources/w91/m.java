package w91;

import java.util.HashSet;
import java.util.List;

/* loaded from: classes8.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ List f389891d;

    /* renamed from: e */
    public final /* synthetic */ HashSet f389892e;

    /* renamed from: f */
    public final /* synthetic */ p f389893f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(List list, HashSet hashSet, p pVar) {
        super(0);
        this.f389891d = list;
        this.f389892e = hashSet;
        this.f389893f = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new qk0.a("MagicAdMiniProgram", null, this.f389891d, this.f389892e, new l(this.f389893f), 0.0d, 32, null);
    }
}
