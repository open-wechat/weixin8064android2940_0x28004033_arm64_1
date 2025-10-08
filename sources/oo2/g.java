package oo2;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.snscover.SnsFinderImageBackView;

/* loaded from: classes4.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsFinderImageBackView f321196d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(SnsFinderImageBackView snsFinderImageBackView) {
        super(0);
        this.f321196d = snsFinderImageBackView;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f321196d.findViewById(R.id.a8o);
    }
}
