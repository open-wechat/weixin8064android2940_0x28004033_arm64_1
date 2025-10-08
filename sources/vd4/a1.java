package vd4;

import android.hardware.display.DisplayManager;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes6.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a1 f380975d = new a1();

    public a1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Object systemService = a3.f181960a.getSystemService("display");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.hardware.display.DisplayManager");
        return (DisplayManager) systemService;
    }
}
