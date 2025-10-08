package m04;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import tw4.g4;
import tw4.o4;

/* loaded from: classes4.dex */
public final class m0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f301782d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMActivity f301783e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f301784f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f301785g;

    public m0(l1 l1Var, MMActivity mMActivity, String str, long j16) {
        this.f301782d = l1Var;
        this.f301783e = mMActivity;
        this.f301784f = str;
        this.f301785g = j16;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        SnsMethodCalculate.markStartTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.ui.sheet.ImageExcerptKt$addReadOriginTextChoose$1");
        g4Var.clear();
        g4Var.b(1016, R.string.g06, R.raw.icons_outlined_subscriptions);
        this.f301782d.j(new l0(this.f301783e, this.f301784f, this.f301785g));
        SnsMethodCalculate.markEndTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.ui.sheet.ImageExcerptKt$addReadOriginTextChoose$1");
    }
}
