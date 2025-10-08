package vz0;

import android.os.Build;
import android.view.View;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.ui.oj;
import gl.d4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import nt0.f1;
import ph5.c1;
import vn.w0;

/* loaded from: classes.dex */
public abstract class z {

    /* renamed from: a */
    public static final y f387276a = new y(null);

    /* renamed from: b */
    public static final List f387277b = ph5.c0.i("es-419", "pt", "zh_TW", "zh_HK", "en", "ja", "ko", "th", "vi", d4.COL_ID);

    /* renamed from: c */
    public static final Map f387278c = c1.j(new oh5.l("es-419", "Espa\u00f1ol"), new oh5.l("pt", "Portugu\u00eas"), new oh5.l("zh-TW", "\u4e2d\u6587(\u56fd\u8bed) "), new oh5.l("zh-HK", "\u4e2d\u6587(\u7cb5\u8a9e)"), new oh5.l("en", "English"), new oh5.l("ja", "\u65e5\u672c\u8a9e"), new oh5.l("ko", "\ud55c\uad6d\uc5b4"), new oh5.l("th", "\u0e20\u0e32\u0e29\u0e32\u0e44\u0e17\u0e22"), new oh5.l("vi", "Ti\u1ebfng Vi\u1ec7t"), new oh5.l(d4.COL_ID, "Bahasa Indonesia"));

    static {
        c1.j(new oh5.l("+86", "\u4e2d\u6587(\u56fd\u8bed) "), new oh5.l("+886", "\u4e2d\u6587(\u56fd\u8bed)"), new oh5.l("+852", "\u4e2d\u6587(\u7cb5\u8a9e)"), new oh5.l("+853", "\u4e2d\u6587(\u7cb5\u8a9e)"), new oh5.l("+81", "\u65e5\u672c\u8a9e"), new oh5.l("+82", "\ud55c\uad6d\uc5b4"), new oh5.l("+66", "\u0e20\u0e32\u0e29\u0e32\u0e44\u0e17\u0e22"), new oh5.l("+84", "Ti\u1ebfng Vi\u1ec7t"), new oh5.l("+62", "Bahasa Indonesia"), new oh5.l("+55", "Portugu\u00eas"), new oh5.l("es-+34", "Espa\u00f1ol"));
    }

    public static final void a(View loginAsOtherDeviceBtn, androidx.lifecycle.y yVar) {
        kotlin.jvm.internal.o.g(loginAsOtherDeviceBtn, "loginAsOtherDeviceBtn");
        if (!oj.A() && !oj.Q()) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(loginAsOtherDeviceBtn, arrayList.toArray(), "com/tencent/mm/plugin/account/model/LoginUtil$Companion", "updateLoginAsExdevice", "(Landroid/view/View;Landroidx/lifecycle/LifecycleOwner;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            loginAsOtherDeviceBtn.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(loginAsOtherDeviceBtn, "com/tencent/mm/plugin/account/model/LoginUtil$Companion", "updateLoginAsExdevice", "(Landroid/view/View;Landroidx/lifecycle/LifecycleOwner;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        String BRAND = Build.BRAND;
        kotlin.jvm.internal.o.f(BRAND, "BRAND");
        Locale locale = Locale.getDefault();
        kotlin.jvm.internal.o.f(locale, "getDefault(...)");
        String lowerCase = BRAND.toLowerCase(locale);
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        us4.i.d(new LifecycleScope("aspad", yVar, 1), null, new f1(new x(loginAsOtherDeviceBtn), lowerCase, w0.m() + Build.CPU_ABI, null), 1, null);
    }
}
