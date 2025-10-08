package r75;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.y;
import kotlin.jvm.internal.o;
import r75.p0;
import r75.q0;
import wq4.x37;

/* loaded from: classes11.dex */
public final class m implements z {

    /* renamed from: a, reason: collision with root package name */
    public static final m f343055a = new m();

    @Override // r75.z
    public View a(Context context, int i16, ViewGroup viewGroup, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        return null;
    }

    @Override // r75.z
    public void b(x37 preloadData) {
        kotlin.jvm.internal.o.g(preloadData, "preloadData");
    }

    @Override // r75.z
    public void c() {
    }

    @Override // r75.z
    public void d(Context context, androidx.lifecycle.y lifecycleOwner, String actName) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.o.g(actName, "actName");
        p0 p0Var = q0.f343063a;
        q0.f343070h = new l(context, lifecycleOwner, actName);
        lifecycleOwner.getLifecycle().a(new androidx.lifecycle.f() { // from class: com.tencent.mm.view.x2c.DummyLayoutCachePool$preload$2
            @Override // androidx.lifecycle.f, androidx.lifecycle.h
            public void onDestroy(y owner) {
                o.g(owner, "owner");
                p0 p0Var2 = q0.f343063a;
                q0.f343070h = null;
            }
        });
    }
}
