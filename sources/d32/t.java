package d32;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.biz.FinderBizProfileFragment;

/* loaded from: classes2.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderBizProfileFragment f207778d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(FinderBizProfileFragment finderBizProfileFragment) {
        super(0);
        this.f207778d = finderBizProfileFragment;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f207778d.f193371h;
        kotlin.jvm.internal.o.d(view);
        return view.findViewById(R.id.rse);
    }
}
