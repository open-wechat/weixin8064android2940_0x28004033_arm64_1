package nw3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.cover.preview.SnsImageBackPreview;
import com.tencent.mm.plugin.sns.storage.s1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.util.ArrayList;
import tw4.e1;

/* loaded from: classes4.dex */
public final class p implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsImageBackPreview f314903d;

    /* renamed from: e */
    public final /* synthetic */ iw3.g f314904e;

    public p(SnsImageBackPreview snsImageBackPreview, iw3.g gVar) {
        this.f314903d = snsImageBackPreview;
        this.f314904e = gVar;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) throws Resources.NotFoundException, IOException {
        SnsMethodCalculate.markStartTimeMs("onLongClick", "com.tencent.mm.plugin.sns.cover.preview.SnsImageBackPreview$loadCover$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/cover/preview/SnsImageBackPreview$loadCover$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        Context context = this.f314903d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        SnsMethodCalculate.markStartTimeMs("showImageDebugInfo", "com.tencent.mm.plugin.sns.cover.edit.util.SnsCoverDebugUtil");
        iw3.g coverInfo = this.f314904e;
        kotlin.jvm.internal.o.g(coverInfo, "coverInfo");
        s1 s1Var = (s1) coverInfo;
        BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(s1Var.y0());
        String str = "path:" + s1Var.y0() + "\n width:" + optionsJ0.outWidth + " height:" + optionsJ0.outHeight + " \nsize:" + w6.l(s1Var.y0());
        SnsMethodCalculate.markStartTimeMs("showAlert", "com.tencent.mm.plugin.sns.cover.edit.util.SnsCoverDebugUtil");
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setGravity(19);
        textView.setTextSize(1, 10.0f);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        textView.setTextColor(context.getResources().getColor(R.color.FG_0));
        textView.setTypeface(Typeface.MONOSPACE);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.hf);
        textView.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        e1.p(context, null, textView, null);
        SnsMethodCalculate.markEndTimeMs("showAlert", "com.tencent.mm.plugin.sns.cover.edit.util.SnsCoverDebugUtil");
        SnsMethodCalculate.markEndTimeMs("showImageDebugInfo", "com.tencent.mm.plugin.sns.cover.edit.util.SnsCoverDebugUtil");
        ie0.a.i(true, this, "com/tencent/mm/plugin/sns/cover/preview/SnsImageBackPreview$loadCover$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        SnsMethodCalculate.markEndTimeMs("onLongClick", "com.tencent.mm.plugin.sns.cover.preview.SnsImageBackPreview$loadCover$2");
        return true;
    }
}
