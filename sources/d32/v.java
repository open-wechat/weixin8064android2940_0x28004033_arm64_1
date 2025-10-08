package d32;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.biz.FinderBizProfileFragment;

/* loaded from: classes2.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderBizProfileFragment f207780d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(FinderBizProfileFragment finderBizProfileFragment) {
        super(0);
        this.f207780d = finderBizProfileFragment;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f207780d.f193371h;
        kotlin.jvm.internal.o.d(view);
        return (TextView) view.findViewById(R.id.hq6);
    }
}
