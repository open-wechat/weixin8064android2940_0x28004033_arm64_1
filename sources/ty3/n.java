package ty3;

import android.content.DialogInterface;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class n implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f368188d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f368189e;

    public n(LinearLayout linearLayout, p pVar) {
        this.f368188d = linearLayout;
        this.f368189e = pVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSameStyleUIC$dealSecondCutJumpClick$1$2");
        this.f368188d.setBackground(is4.a.i(this.f368189e.getContext(), R.drawable.d3r));
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSameStyleUIC$dealSecondCutJumpClick$1$2");
    }
}
