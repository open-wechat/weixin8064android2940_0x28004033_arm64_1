package gn0;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import wm0.c;

/* loaded from: classes13.dex */
public final class b {

    /* renamed from: a */
    public int f254655a;

    /* renamed from: b */
    public Context f254656b;

    /* renamed from: c */
    public c f254657c;

    /* renamed from: d */
    public final a f254658d;

    public b(Context ctx, jn0.a process) {
        o.g(ctx, "ctx");
        o.g(process, "process");
        this.f254656b = ctx;
        this.f254658d = new a(this, process, ctx);
    }

    public final void a(boolean z16, c cVar) {
        m2.j("MicroMsg.PreviewOrientationFit", "enable :" + z16 + " ,cameraConfig " + cVar, null);
        Context context = this.f254656b;
        if (context != null) {
            a aVar = this.f254658d;
            if (z16) {
                this.f254657c = cVar;
                o.e(context, "null cannot be cast to non-null type android.app.Activity");
                ((Activity) context).setRequestedOrientation(7);
                aVar.enable();
                return;
            }
            o.e(context, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context).setRequestedOrientation(1);
            aVar.disable();
            this.f254655a = 0;
        }
    }
}
