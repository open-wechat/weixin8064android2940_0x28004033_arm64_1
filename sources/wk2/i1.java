package wk2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopCountDownAnimView;

/* loaded from: classes3.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f392927d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(View view) {
        super(0);
        this.f392927d = view;
    }

    @Override // di5.a
    public Object invoke() {
        return (FinderLiveShopCountDownAnimView) this.f392927d.findViewById(R.id.r_d);
    }
}
