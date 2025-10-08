package vn2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.crit.LivePkCritDoneView;

/* loaded from: classes9.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LivePkCritDoneView f385078d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(LivePkCritDoneView livePkCritDoneView) {
        super(0);
        this.f385078d = livePkCritDoneView;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f385078d.f123999e;
        if (view != null) {
            return view.findViewById(R.id.i9f);
        }
        kotlin.jvm.internal.o.o("root");
        throw null;
    }
}
