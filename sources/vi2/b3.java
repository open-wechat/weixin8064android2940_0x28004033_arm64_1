package vi2;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.assist.m9;
import com.tencent.mm.plugin.finder.assist.r8;
import com.tencent.mm.plugin.finder.post.PostMainUIC;

/* loaded from: classes2.dex */
public final class b3 implements r8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PostMainUIC f382200a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.a f382201b;

    public b3(PostMainUIC postMainUIC, di5.a aVar) {
        this.f382200a = postMainUIC;
        this.f382201b = aVar;
    }

    @Override // com.tencent.mm.plugin.finder.assist.r8
    public void b() {
        this.f382200a.Y3();
    }

    @Override // com.tencent.mm.plugin.finder.assist.r8
    public void c(m9 result) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(result, "result");
        boolean z16 = result.f96919a;
        PostMainUIC postMainUIC = this.f382200a;
        boolean z17 = result.f96920b;
        if (z16) {
            if (z17) {
                postMainUIC.l4("");
            }
            this.f382201b.invoke();
        } else {
            if (z17) {
                return;
            }
            postMainUIC.Y3();
        }
    }
}
