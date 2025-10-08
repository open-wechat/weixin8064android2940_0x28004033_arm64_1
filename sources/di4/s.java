package di4;

import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;
import ki4.k0;
import kotlin.jvm.internal.h0;

/* loaded from: classes7.dex */
public final class s implements ct4.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f211773a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h0 f211774b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h0 f211775c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f211776d;

    public s(k0 k0Var, h0 h0Var, h0 h0Var2, h0 h0Var3) {
        this.f211773a = k0Var;
        this.f211774b = h0Var;
        this.f211775c = h0Var2;
        this.f211776d = h0Var3;
    }

    @Override // ct4.s
    public void a(ct4.x result) {
        kotlin.jvm.internal.o.g(result, "result");
        h0 h0Var = this.f211776d;
        k0 k0Var = this.f211773a;
        h0 h0Var2 = this.f211775c;
        h0 h0Var3 = this.f211774b;
        int i16 = result.f206004a;
        if (i16 == -1) {
            m2.s("MicroMsg.FTSTeachHotSearchLineItem", "loading image %s failed !", k0Var.f290430f);
            ((ImageView) h0Var3.f292782d).setVisibility(8);
            ((ImageView) h0Var2.f292782d).setVisibility(8);
            ((FrameLayout) h0Var.f292782d).setVisibility(0);
            return;
        }
        if (i16 != 0) {
            return;
        }
        m2.j("MicroMsg.FTSTeachHotSearchLineItem", "successfully load image from url: %s", k0Var.f290430f);
        ((ImageView) h0Var3.f292782d).postInvalidate();
        ((ImageView) h0Var3.f292782d).setVisibility(0);
        ((ImageView) h0Var2.f292782d).setVisibility(0);
        ((ImageView) h0Var3.f292782d).setElevation(5.0f);
        ((ImageView) h0Var2.f292782d).setElevation(10.0f);
        ((FrameLayout) h0Var.f292782d).setVisibility(8);
    }
}
