package oc1;

import com.tencent.mm.plugin.appbrand.ui.collection.AppBrandCollectionDisplayVerticalList;
import tw4.a1;

/* loaded from: classes6.dex */
public final class m implements a1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBrandCollectionDisplayVerticalList f317812a;

    public m(AppBrandCollectionDisplayVerticalList appBrandCollectionDisplayVerticalList) {
        this.f317812a = appBrandCollectionDisplayVerticalList;
    }

    @Override // tw4.a1
    public final boolean onFinish(CharSequence charSequence) {
        String string;
        if (charSequence != null && (string = charSequence.toString()) != null) {
            l lVar = l.f317811d;
            int i16 = AppBrandCollectionDisplayVerticalList.f84404t;
            this.f317812a.getClass();
            if (!(string.length() == 0)) {
                lVar.invoke(string);
            }
        }
        return true;
    }
}
