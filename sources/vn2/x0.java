package vn2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.crit.LivePkCritDoneView;

/* loaded from: classes9.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ LivePkCritDoneView f385086d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(LivePkCritDoneView livePkCritDoneView) {
        super(0);
        this.f385086d = livePkCritDoneView;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f385086d.f123999e;
        if (view != null) {
            return (TextView) view.findViewById(R.id.i9j);
        }
        kotlin.jvm.internal.o.o("root");
        throw null;
    }
}
