package ra1;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.List;

/* loaded from: classes6.dex */
public final class e1 extends v {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(long j16, ta1.g openMaterialScene, Context context, i1 bottomSheet, AppBrandOpenMaterialCollection openMaterialCollection, v0 v0Var, c1 launchAppBrandExecutor) {
        super(j16, openMaterialScene, context, bottomSheet, openMaterialCollection, v0Var, launchAppBrandExecutor);
        kotlin.jvm.internal.o.g(openMaterialScene, "openMaterialScene");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        kotlin.jvm.internal.o.g(openMaterialCollection, "openMaterialCollection");
        kotlin.jvm.internal.o.g(launchAppBrandExecutor, "launchAppBrandExecutor");
    }

    @Override // ra1.z0
    public void n(y0 type) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(type, "type");
        type.toString();
        List appBrandOpenMaterialDetailModels = this.f343806g.f81210g;
        kotlin.jvm.internal.o.f(appBrandOpenMaterialDetailModels, "appBrandOpenMaterialDetailModels");
        if (!appBrandOpenMaterialDetailModels.isEmpty()) {
            Context context = this.f343804e;
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.ee, (ViewGroup) null);
            int color = context.getResources().getColor(R.color.a0c);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.jrg);
            if (imageView != null) {
                imageView.setImageDrawable(gk.e(context, R.raw.icons_filled_mini_program, color));
            }
            TextView textView = (TextView) viewInflate.findViewById(R.id.jrh);
            if (textView != null) {
                textView.setTextColor(color);
            }
            viewInflate.setOnClickListener(new d1(this));
            i1 i1Var = this.f343805f;
            i1Var.o(viewInflate);
            this.f343809m.d();
            if (i1Var.i()) {
                w.b(i1Var, context);
            }
        }
    }
}
