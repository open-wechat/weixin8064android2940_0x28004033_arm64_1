package xx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f428227a;

    /* renamed from: b, reason: collision with root package name */
    public final String f428228b;

    /* renamed from: c, reason: collision with root package name */
    public final c f428229c;

    /* renamed from: d, reason: collision with root package name */
    public final List f428230d;

    public c(String key, String label, List list, c cVar) {
        o.g(key, "key");
        o.g(label, "label");
        this.f428227a = key;
        this.f428228b = label;
        this.f428229c = cVar;
        this.f428230d = list;
    }

    public final List a() {
        SnsMethodCalculate.markStartTimeMs("getChildNodes", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.PickDataNode");
        SnsMethodCalculate.markEndTimeMs("getChildNodes", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.PickDataNode");
        return this.f428230d;
    }

    public final String b() {
        SnsMethodCalculate.markStartTimeMs("getKey", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.PickDataNode");
        SnsMethodCalculate.markEndTimeMs("getKey", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.PickDataNode");
        return this.f428227a;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.PickDataNode");
        StringBuilder sb6 = new StringBuilder("PickDataNode(key='");
        sb6.append(this.f428227a);
        sb6.append("', label='");
        sb6.append(this.f428228b);
        sb6.append("', childNodes=");
        List list = this.f428230d;
        sb6.append(list != null ? Integer.valueOf(list.size()) : null);
        sb6.append(", parentNode=");
        sb6.append(this.f428229c);
        sb6.append(')');
        String string = sb6.toString();
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.PickDataNode");
        return string;
    }
}
