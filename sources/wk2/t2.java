package wk2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopPromoteContainer;

/* loaded from: classes3.dex */
public final class t2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f393080d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(View view) {
        super(0);
        this.f393080d = view;
    }

    @Override // di5.a
    public Object invoke() {
        return (FinderLiveShopPromoteContainer) this.f393080d.findViewById(R.id.lce);
    }
}
