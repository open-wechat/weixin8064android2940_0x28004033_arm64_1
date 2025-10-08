package oc1;

import com.tencent.mm.plugin.appbrand.report.v0;
import com.tencent.mm.plugin.appbrand.ui.collection.AppBrandCollectionDisplayVerticalList;

/* loaded from: classes8.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandCollectionDisplayVerticalList f317810d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(AppBrandCollectionDisplayVerticalList appBrandCollectionDisplayVerticalList) {
        super(0);
        this.f317810d = appBrandCollectionDisplayVerticalList;
    }

    @Override // di5.a
    public Object invoke() {
        int iIntValue = ((Number) ((oh5.n) this.f317810d.f84410p).getValue()).intValue();
        if (iIntValue != 6 && iIntValue != 7 && iIntValue != 8) {
            return v0.a();
        }
        String str = v0.f83322b;
        kotlin.jvm.internal.o.d(str);
        return str;
    }
}
