package vn2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.crit.LivePkCritBuffView;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes3.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ LivePkCritBuffView f385077d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(LivePkCritBuffView livePkCritBuffView) {
        super(0);
        this.f385077d = livePkCritBuffView;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f385077d.f123972e;
        if (view != null) {
            return (MMNeat7extView) view.findViewById(R.id.kvz);
        }
        kotlin.jvm.internal.o.o("root");
        throw null;
    }
}
