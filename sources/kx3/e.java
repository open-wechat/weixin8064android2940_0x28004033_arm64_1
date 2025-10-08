package kx3;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;
import tw4.u4;

/* loaded from: classes.dex */
public final class e implements u4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f294499a;

    public e(Context context) {
        this.f294499a = context;
    }

    @Override // tw4.u4
    public void a(View view) {
        SnsMethodCalculate.markStartTimeMs("onMenuItemViewCustomize", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic$createPostSheetSpringMenuItem$1");
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("onMenuItemViewCustomize", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic$createPostSheetSpringMenuItem$1");
            return;
        }
        View viewFindViewById = view.findViewById(R.id.obc);
        o.f(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.f40666cu2);
        o.f(viewFindViewById2, "findViewById(...)");
        textView.post(new d(this.f294499a, textView, (TextView) viewFindViewById2));
        SnsMethodCalculate.markEndTimeMs("onMenuItemViewCustomize", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic$createPostSheetSpringMenuItem$1");
    }
}
