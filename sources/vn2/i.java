package vn2;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.crit.LivePkCritAnounceView;

/* loaded from: classes.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ LivePkCritAnounceView f385041d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(LivePkCritAnounceView livePkCritAnounceView) {
        super(0);
        this.f385041d = livePkCritAnounceView;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f385041d.f123960e;
        if (view != null) {
            return (ImageView) view.findViewById(R.id.ffp);
        }
        kotlin.jvm.internal.o.o("root");
        throw null;
    }
}
