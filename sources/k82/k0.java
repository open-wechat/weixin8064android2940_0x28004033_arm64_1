package k82;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class k0 extends c {

    /* renamed from: f, reason: collision with root package name */
    public final String f287187f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(Context context, ViewGroup parentRoot) {
        super(context, parentRoot);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(parentRoot, "parentRoot");
        this.f287187f = "GiftSamePkgGiftWidget";
    }

    @Override // k82.c
    public int a() {
        return R.layout.dc7;
    }

    @Override // k82.c
    public void d(ViewGroup attachView, String giftId) {
        kotlin.jvm.internal.o.g(attachView, "attachView");
        kotlin.jvm.internal.o.g(giftId, "giftId");
        super.d(attachView, giftId);
        m2.j(this.f287187f, "[showWidget] giftId:".concat(giftId), null);
        this.f287121c.setOnClickListener(new j0(this));
    }
}
