package oo2;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.snscover.SnsFinderImageBackView;

/* loaded from: classes4.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsFinderImageBackView f321200d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(SnsFinderImageBackView snsFinderImageBackView) {
        super(0);
        this.f321200d = snsFinderImageBackView;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f321200d.findViewById(R.id.a8f);
    }
}
