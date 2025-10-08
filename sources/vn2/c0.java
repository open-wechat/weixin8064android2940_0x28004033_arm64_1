package vn2;

import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.crit.LivePkCritDoingView;

/* loaded from: classes.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ LivePkCritDoingView f385021d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(LivePkCritDoingView livePkCritDoingView) {
        super(0);
        this.f385021d = livePkCritDoingView;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f385021d.f123982e;
        if (view != null) {
            return (LinearLayout) view.findViewById(R.id.i9a);
        }
        kotlin.jvm.internal.o.o("root");
        throw null;
    }
}
