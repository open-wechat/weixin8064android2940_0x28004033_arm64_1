package n5;

import android.view.View;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes11.dex */
public class d0 implements e0 {

    /* renamed from: b, reason: collision with root package name */
    public static Class f308760b;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f308761c;

    /* renamed from: d, reason: collision with root package name */
    public static Method f308762d;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f308763e;

    /* renamed from: f, reason: collision with root package name */
    public static Method f308764f;

    /* renamed from: g, reason: collision with root package name */
    public static boolean f308765g;

    /* renamed from: a, reason: collision with root package name */
    public final View f308766a;

    public d0(View view) {
        this.f308766a = view;
    }

    @Override // n5.e0
    public void setVisibility(int i16) {
        View view = this.f308766a;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "androidx/transition/GhostViewApi21", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "androidx/transition/GhostViewApi21", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
