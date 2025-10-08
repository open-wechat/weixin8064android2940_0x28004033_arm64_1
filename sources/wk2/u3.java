package wk2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShoppingSkuList;

/* loaded from: classes3.dex */
public final class u3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f393093d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3(View view) {
        super(0);
        this.f393093d = view;
    }

    @Override // di5.a
    public Object invoke() {
        return (FinderLiveShoppingSkuList) this.f393093d.findViewById(R.id.q1_);
    }
}
