package vn2;

import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.crit.LivePkCritAnounceView;

/* loaded from: classes.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ LivePkCritAnounceView f385043d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(LivePkCritAnounceView livePkCritAnounceView) {
        super(0);
        this.f385043d = livePkCritAnounceView;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f385043d.f123960e;
        if (view != null) {
            return (LinearLayout) view.findViewById(R.id.ffr);
        }
        kotlin.jvm.internal.o.o("root");
        throw null;
    }
}
