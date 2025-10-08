package vl2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class a extends FinderTabUIC {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        m2.j("Finder.FinderTabUIC", "FinderBizTabUIC init cons", null);
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public IFinderTabProvider K3() {
        m2.j("Finder.FinderTabUIC", "FinderBizTabUIC generateProvider", null);
        return new b();
    }
}
