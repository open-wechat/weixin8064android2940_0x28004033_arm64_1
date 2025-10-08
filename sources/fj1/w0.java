package fj1;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;

@cv4.b
/* loaded from: classes10.dex */
public class w0 extends bv4.w implements g0 {

    /* renamed from: d, reason: collision with root package name */
    public static volatile boolean f229691d;

    public static void aa() {
        if (f229691d) {
            return;
        }
        if (!com.tencent.mm.plugin.sight.base.i.f152664a) {
            eo.d0.o("xffmpeg");
            com.tencent.mm.plugin.sight.base.i.f152664a = true;
        }
        lb0.q.a();
        eo.d0.o("wechatsight_v7a");
        eo.d0.o("wechatpack");
        f229691d = true;
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
        int iA = vn.r.a() >> 12;
        m2.j("MicroMsg.SightInitTask", "load wechatsight_v7a, core number[%d]", Integer.valueOf(iA));
        if (iA >= 4) {
            com.tencent.mm.plugin.sight.base.d.f152654a = 3;
            com.tencent.mm.plugin.sight.base.d.f152655b = 3;
            com.tencent.mm.plugin.sight.base.d.f152656c = 544000;
        } else {
            com.tencent.mm.plugin.sight.base.d.f152654a = 1;
            com.tencent.mm.plugin.sight.base.d.f152655b = 1;
            com.tencent.mm.plugin.sight.base.d.f152656c = 640000;
        }
    }
}
