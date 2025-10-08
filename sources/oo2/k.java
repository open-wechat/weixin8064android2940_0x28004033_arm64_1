package oo2;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.snscover.SnsFinderImageBackView;

/* loaded from: classes4.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsFinderImageBackView f321206d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(SnsFinderImageBackView snsFinderImageBackView) {
        super(0);
        this.f321206d = snsFinderImageBackView;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f321206d.findViewById(R.id.n8d);
    }
}
