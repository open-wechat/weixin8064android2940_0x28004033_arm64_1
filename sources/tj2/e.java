package tj2;

import com.tencent.mm.plugin.finder.assist.m9;
import com.tencent.mm.plugin.finder.assist.r8;

/* loaded from: classes3.dex */
public final class e implements r8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f365009a;

    public e(l lVar) {
        this.f365009a = lVar;
    }

    @Override // com.tencent.mm.plugin.finder.assist.r8
    public void b() {
        this.f365009a.E3();
    }

    @Override // com.tencent.mm.plugin.finder.assist.r8
    public void c(m9 result) throws Throwable {
        kotlin.jvm.internal.o.g(result, "result");
        l lVar = this.f365009a;
        boolean z16 = result.f96920b;
        if (result.f96919a) {
            if (z16) {
                lVar.F3();
            }
            l.B3(lVar);
        } else {
            if (z16) {
                return;
            }
            lVar.E3();
        }
    }
}
