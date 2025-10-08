package vn2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.crit.LivePkCritBuffView;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes3.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ LivePkCritBuffView f385071d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(LivePkCritBuffView livePkCritBuffView) {
        super(0);
        this.f385071d = livePkCritBuffView;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f385071d.f123972e;
        if (view == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        MMNeat7extView mMNeat7extView = (MMNeat7extView) view.findViewById(R.id.kw0);
        mMNeat7extView.setTextGravity(17);
        return mMNeat7extView;
    }
}
