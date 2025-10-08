package vn2;

import android.view.View;
import android.widget.HorizontalScrollView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.crit.LivePkCritAnounceView;

/* loaded from: classes.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ LivePkCritAnounceView f385024d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(LivePkCritAnounceView livePkCritAnounceView) {
        super(0);
        this.f385024d = livePkCritAnounceView;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f385024d.f123960e;
        if (view != null) {
            return (HorizontalScrollView) view.findViewById(R.id.ffl);
        }
        kotlin.jvm.internal.o.o("root");
        throw null;
    }
}
