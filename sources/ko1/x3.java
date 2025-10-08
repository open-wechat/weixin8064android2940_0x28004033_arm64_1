package ko1;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingDetailUI;

/* loaded from: classes10.dex */
public final class x3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d4 f292543d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(d4 d4Var) {
        super(1);
        this.f292543d = d4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        e75.e create = (e75.e) obj;
        kotlin.jvm.internal.o.g(create, "$this$create");
        d4 d4Var = this.f292543d;
        create.f219579g = d4Var.f291931d.getResources().getDimensionPixelSize(R.dimen.akh);
        CleanChattingDetailUI cleanChattingDetailUI = d4Var.f291931d;
        int dimensionPixelSize = cleanChattingDetailUI.getResources().getDimensionPixelSize(R.dimen.agu);
        create.f219580h = -dimensionPixelSize;
        create.f219581i = dimensionPixelSize;
        cleanChattingDetailUI.getResources().getDimensionPixelSize(R.dimen.f36373yd);
        return oh5.f0.f319900a;
    }
}
