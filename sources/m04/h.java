package m04;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f301723a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f301724b;

    /* renamed from: c, reason: collision with root package name */
    public final g f301725c;

    /* renamed from: d, reason: collision with root package name */
    public final b f301726d;

    /* renamed from: e, reason: collision with root package name */
    public final f f301727e;

    public h(kotlinx.coroutines.x0 coroutineScope, Context context, g materialInfo, b bottomSheetProvider, f curMaterialPathProvider) {
        kotlin.jvm.internal.o.g(coroutineScope, "coroutineScope");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(materialInfo, "materialInfo");
        kotlin.jvm.internal.o.g(bottomSheetProvider, "bottomSheetProvider");
        kotlin.jvm.internal.o.g(curMaterialPathProvider, "curMaterialPathProvider");
        this.f301723a = coroutineScope;
        this.f301724b = context;
        this.f301725c = materialInfo;
        this.f301726d = bottomSheetProvider;
        this.f301727e = curMaterialPathProvider;
    }

    public final b a() {
        SnsMethodCalculate.markStartTimeMs("getBottomSheetProvider", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$Params");
        SnsMethodCalculate.markEndTimeMs("getBottomSheetProvider", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$Params");
        return this.f301726d;
    }

    public final g b() {
        SnsMethodCalculate.markStartTimeMs("getMaterialInfo", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$Params");
        SnsMethodCalculate.markEndTimeMs("getMaterialInfo", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$Params");
        return this.f301725c;
    }
}
