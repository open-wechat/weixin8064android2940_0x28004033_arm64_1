package gn2;

import android.view.ViewParent;
import com.tencent.mm.plugin.finder.view.FinderFeedBubbleTipsLayout;
import kotlin.jvm.internal.q;

/* loaded from: classes2.dex */
public final class k extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ m f254683d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m mVar) {
        super(0);
        this.f254683d = mVar;
    }

    @Override // di5.a
    public Object invoke() {
        ViewParent parent;
        ViewParent parent2;
        ViewParent parent3 = this.f254683d.f254685a.getParent();
        ViewParent parent4 = (parent3 == null || (parent = parent3.getParent()) == null || (parent2 = parent.getParent()) == null) ? null : parent2.getParent();
        if (parent4 instanceof FinderFeedBubbleTipsLayout) {
            return (FinderFeedBubbleTipsLayout) parent4;
        }
        return null;
    }
}
