package xx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f428231a;

    /* renamed from: b, reason: collision with root package name */
    public final String f428232b;

    public d(String key, String str) {
        o.g(key, "key");
        this.f428231a = key;
        this.f428232b = str;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.PickItem");
        String str = "PickItem(key='" + this.f428231a + "', label=" + this.f428232b + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.PickItem");
        return str;
    }
}
