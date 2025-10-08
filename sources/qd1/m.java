package qd1;

import android.graphics.Rect;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class m extends View.AccessibilityDelegate {

    /* renamed from: l */
    public static final j f335553l = new j(null);

    /* renamed from: m */
    public static final oh5.g f335554m = oh5.h.b(oh5.i.f319904e, i.f335550d);

    /* renamed from: a */
    public final View f335555a;

    /* renamed from: b */
    public final Class f335556b;

    /* renamed from: c */
    public final String f335557c;

    /* renamed from: d */
    public final boolean f335558d;

    /* renamed from: e */
    public final Boolean f335559e;

    /* renamed from: f */
    public final Boolean f335560f;

    /* renamed from: g */
    public final String f335561g;

    /* renamed from: h */
    public final di5.a f335562h;

    /* renamed from: i */
    public final Rect f335563i;

    /* renamed from: j */
    public final Rect f335564j = new Rect();

    /* renamed from: k */
    public final oh5.g f335565k = oh5.h.b(oh5.i.f319905f, new l(this));

    public m(View view, Class cls, String str, boolean z16, Boolean bool, Boolean bool2, String str2, di5.a aVar, Rect rect, kotlin.jvm.internal.i iVar) {
        this.f335555a = view;
        this.f335556b = cls;
        this.f335557c = str;
        this.f335558d = z16;
        this.f335559e = bool;
        this.f335560f = bool2;
        this.f335561g = str2;
        this.f335562h = aVar;
        this.f335563i = rect;
    }

    public static final void a(View view, Class cls, Integer num, boolean z16, Boolean bool, Boolean bool2, Integer num2, di5.a aVar, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7) {
        f335553l.a(view, cls, num, z16, bool, bool2, num2, aVar, num3, num4, num5, num6, num7);
    }

    @Override // android.view.View.AccessibilityDelegate
    public AccessibilityNodeProvider getAccessibilityNodeProvider(View host) {
        o.g(host, "host");
        k kVar = (k) this.f335565k.getValue();
        return kVar != null ? kVar : super.getAccessibilityNodeProvider(host);
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
        o.g(host, "host");
        o.g(info, "info");
        super.onInitializeAccessibilityNodeInfo(host, info);
        Class cls = this.f335556b;
        if (cls != null) {
            info.setClassName(cls.getName());
        }
        String str = this.f335557c;
        if (str != null) {
            info.setContentDescription(str);
        }
        if (this.f335558d) {
            info.setCollectionInfo(null);
        }
        Boolean bool = this.f335559e;
        if (bool != null) {
            info.setFocusable(bool.booleanValue());
        }
        Boolean bool2 = this.f335560f;
        if (bool2 != null) {
            info.setClickable(bool2.booleanValue());
        }
        String str2 = this.f335561g;
        if (str2 != null) {
            info.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, str2));
        }
        di5.a aVar = this.f335562h;
        if (aVar != null) {
            boolean zBooleanValue = ((Boolean) aVar.invoke()).booleanValue();
            info.setCheckable(true);
            info.setChecked(zBooleanValue);
        }
    }
}
