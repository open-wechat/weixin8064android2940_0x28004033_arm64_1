package vk2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class m1 extends l1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(Context context, boolean z16, tb2.e liveData) {
        super(context, z16, liveData, 2);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(liveData, "liveData");
    }

    @Override // vk2.l1, c75.q0
    public c75.r0 x(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (i16 != 10) {
            return super.x(parent, i16);
        }
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.dt4, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new t(viewInflate);
    }
}
