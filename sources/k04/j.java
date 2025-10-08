package k04;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView;
import com.tencent.mm.plugin.sns.ui.t4;
import java.util.List;

/* loaded from: classes4.dex */
public final class j extends s {

    /* renamed from: m */
    public final String f285471m;

    public j(View view, View view2, View view3, View view4, Context context, List list, int i16, DynamicGridView dynamicGridView, t4 t4Var, d dVar, boolean z16) {
        super(view, view2, view3, view4, context, list, i16, dynamicGridView, t4Var, dVar, z16);
        this.f285471m = "MicroMsg.SnsUpload.DynamicGridPreviewImgV2View";
    }

    @Override // k04.s
    public int e() {
        SnsMethodCalculate.markStartTimeMs("getPicSize", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgV2View");
        int iC2 = l4.mc().c2();
        Context context = this.f285485a;
        int dimensionPixelSize = ((iC2 - (context.getResources().getDimensionPixelSize(R.dimen.ab1) * 4)) - (context.getResources().getDimensionPixelSize(R.dimen.hj) * 2)) / 3;
        int i16 = l4.f154649y0;
        if (dimensionPixelSize > i16) {
            dimensionPixelSize = i16;
        }
        SnsMethodCalculate.markEndTimeMs("getPicSize", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgV2View");
        return dimensionPixelSize;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00ea  */
    @Override // k04.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f(int r15) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k04.j.f(int):void");
    }
}
