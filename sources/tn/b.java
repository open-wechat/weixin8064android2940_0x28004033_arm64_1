package tn;

import android.os.Build;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes6.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final b f365933d = new b();

    public b() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return (Build.VERSION.SDK_INT != 30 || a3.f181960a.getApplicationInfo().targetSdkVersion < 30) ? Boolean.FALSE : !nl.k.j(nl.k.f312586y0, null, 1, null) ? Boolean.FALSE : Boolean.TRUE;
    }
}
