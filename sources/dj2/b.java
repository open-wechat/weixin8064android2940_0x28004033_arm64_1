package dj2;

import android.view.View;
import c75.p;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.o;
import wq4.al2;

/* loaded from: classes2.dex */
public final class b extends p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ al2 f211912a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f211913b;

    public b(al2 al2Var, f fVar) {
        this.f211912a = al2Var;
        this.f211913b = fVar;
    }

    @Override // c75.p
    public float a(View view) {
        o.g(view, "view");
        return 0.1f;
    }

    @Override // c75.p
    public void b(Set recordsSet) {
        o.g(recordsSet, "recordsSet");
        StringBuilder sb6 = new StringBuilder("onExposeTimeRecorded: size = ");
        sb6.append(recordsSet.size());
        sb6.append(", commentScene=");
        al2 al2Var = this.f211912a;
        sb6.append(al2Var.getInteger(5));
        m2.j("Finder.GridFeedPreloadCore", sb6.toString(), null);
        Iterator it = recordsSet.iterator();
        while (it.hasNext()) {
            this.f211913b.c((c75.j) it.next(), al2Var);
        }
    }

    @Override // c75.p
    public void c(c75.j item) {
        o.g(item, "item");
        this.f211913b.d(item, this.f211912a);
    }
}
