package vn2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.crit.LivePkCritBuffView;

/* loaded from: classes3.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ LivePkCritBuffView f385069d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(LivePkCritBuffView livePkCritBuffView) {
        super(0);
        this.f385069d = livePkCritBuffView;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f385069d.f123972e;
        if (view != null) {
            return (TextView) view.findViewById(R.id.kvx);
        }
        kotlin.jvm.internal.o.o("root");
        throw null;
    }
}
