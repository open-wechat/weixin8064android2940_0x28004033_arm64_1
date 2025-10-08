package wi2;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Set;
import wq4.al2;

/* loaded from: classes2.dex */
public final class i extends c75.p {

    /* renamed from: a */
    public final /* synthetic */ al2 f392207a;

    /* renamed from: b */
    public final /* synthetic */ k f392208b;

    public i(al2 al2Var, k kVar) {
        this.f392207a = al2Var;
        this.f392208b = kVar;
    }

    @Override // c75.p
    public float a(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        return 0.1f;
    }

    @Override // c75.p
    public void b(Set recordsSet) {
        kotlin.jvm.internal.o.g(recordsSet, "recordsSet");
        m2.j("FinderGridPageFeedPreloader", "onExposeTimeRecorded: size = " + recordsSet.size() + ", commentScene=" + this.f392207a.getInteger(5), null);
    }

    @Override // c75.p
    public void c(c75.j item) {
        kotlin.jvm.internal.o.g(item, "item");
        this.f392208b.da(item, this.f392207a);
    }
}
