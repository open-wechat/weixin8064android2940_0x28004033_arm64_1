package androidx.compose.ui.platform;

import android.view.View;
import java.util.Map;

/* loaded from: classes12.dex */
public final class w5 {

    /* renamed from: a, reason: collision with root package name */
    public static final w5 f6479a = new w5();

    public final Map<Integer, Integer> a(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        Map<Integer, Integer> attributeSourceResourceMap = view.getAttributeSourceResourceMap();
        kotlin.jvm.internal.o.f(attributeSourceResourceMap, "view.attributeSourceResourceMap");
        return attributeSourceResourceMap;
    }
}
