package vn2;

import android.view.View;
import android.widget.ScrollView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.crit.LivePkCritDoingView;

/* loaded from: classes.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ LivePkCritDoingView f385025d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(LivePkCritDoingView livePkCritDoingView) {
        super(0);
        this.f385025d = livePkCritDoingView;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f385025d.f123982e;
        if (view != null) {
            return (ScrollView) view.findViewById(R.id.cms);
        }
        kotlin.jvm.internal.o.o("root");
        throw null;
    }
}
