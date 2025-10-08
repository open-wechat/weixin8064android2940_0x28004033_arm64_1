package x32;

import di5.p;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class i extends vh5.l implements p {

    /* renamed from: d */
    public Object f419818d;

    /* renamed from: e */
    public Object f419819e;

    /* renamed from: f */
    public int f419820f;

    /* renamed from: g */
    public int f419821g;

    /* renamed from: h */
    public final /* synthetic */ k f419822h;

    /* renamed from: i */
    public final /* synthetic */ List f419823i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar, List list, Continuation continuation) {
        super(2, continuation);
        this.f419822h = kVar;
        this.f419823i = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f419822h, this.f419823i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00ec  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x00c7 -> B:89:0x00ca). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) throws java.io.IOException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x32.i.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
