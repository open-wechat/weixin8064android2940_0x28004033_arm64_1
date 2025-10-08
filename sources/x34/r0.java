package x34;

import android.content.Context;
import android.util.SparseArray;
import com.tencent.mm.plugin.taskbar.ui.dynamicbackground.DynamicBgServiceImpl;

@cv4.b(dependencies = {s.class})
/* loaded from: classes9.dex */
public final class r0 extends bv4.w implements y34.l {

    /* renamed from: d, reason: collision with root package name */
    public final SparseArray f419893d = new SparseArray();

    /* renamed from: e, reason: collision with root package name */
    public final DynamicBgServiceImpl f419894e = new DynamicBgServiceImpl();

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        jp.c cVar = jp.d.f281645a;
        DynamicBgServiceImpl dynamicBgService = this.f419894e;
        kotlin.jvm.internal.o.h(dynamicBgService, "dynamicBgService");
        kp.h.b("MicroMsg.DynamicBgServiceManager", "alvinluo setDynamicBgService", new Object[0]);
        jp.d.f281645a = dynamicBgService;
    }
}
