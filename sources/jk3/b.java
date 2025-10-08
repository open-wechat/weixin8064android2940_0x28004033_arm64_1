package jk3;

import android.content.Context;
import com.tencent.mm.plugin.recordvideo.ui.editor.view.BehaviorStatusView;
import com.tencent.mm.ui.widget.loading.MMProgressLoading;

/* loaded from: classes7.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Context f280635d;

    /* renamed from: e */
    public final /* synthetic */ BehaviorStatusView f280636e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, BehaviorStatusView behaviorStatusView) {
        super(0);
        this.f280635d = context;
        this.f280636e = behaviorStatusView;
    }

    @Override // di5.a
    public Object invoke() {
        MMProgressLoading mMProgressLoading = new MMProgressLoading(this.f280635d);
        int i16 = this.f280636e.f147127f.f280643e;
        mMProgressLoading.f198774h = 0;
        mMProgressLoading.f198771e = i16;
        mMProgressLoading.f198772f = 100;
        mMProgressLoading.f198773g = -90;
        mMProgressLoading.invalidate();
        return mMProgressLoading;
    }
}
