package vn2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.crit.LivePkCritDoneView;

/* loaded from: classes9.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LivePkCritDoneView f385076d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(LivePkCritDoneView livePkCritDoneView) {
        super(0);
        this.f385076d = livePkCritDoneView;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f385076d.f123999e;
        if (view != null) {
            return (TextView) view.findViewById(R.id.i9e);
        }
        kotlin.jvm.internal.o.o("root");
        throw null;
    }
}
