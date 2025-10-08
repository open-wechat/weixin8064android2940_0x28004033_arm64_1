package vn2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.crit.LivePkCritDoingView;

/* loaded from: classes.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ LivePkCritDoingView f385072d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(LivePkCritDoingView livePkCritDoingView) {
        super(0);
        this.f385072d = livePkCritDoingView;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f385072d.f123982e;
        if (view != null) {
            return (TextView) view.findViewById(R.id.cmq);
        }
        kotlin.jvm.internal.o.o("root");
        throw null;
    }
}
