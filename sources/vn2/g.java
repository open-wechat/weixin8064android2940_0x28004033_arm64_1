package vn2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.crit.LivePkCritAnounceView;

/* loaded from: classes.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ LivePkCritAnounceView f385028d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(LivePkCritAnounceView livePkCritAnounceView) {
        super(0);
        this.f385028d = livePkCritAnounceView;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f385028d.f123960e;
        if (view != null) {
            return view.findViewById(R.id.ffm);
        }
        kotlin.jvm.internal.o.o("root");
        throw null;
    }
}
