package df2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import kotlin.jvm.internal.q;

/* loaded from: classes2.dex */
public final class g extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f210916d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(k kVar) {
        super(0);
        this.f210916d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        return (FinderRefreshLayout) this.f210916d.findViewById(R.id.qk_);
    }
}
