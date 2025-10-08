package gn0;

import android.app.Activity;
import android.content.Context;
import android.view.OrientationEventListener;
import com.tencent.mm.sdk.platformtools.m2;
import dn0.p;
import kotlin.jvm.internal.o;
import wm0.c;

/* loaded from: classes13.dex */
public final class a extends OrientationEventListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f254653a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ jn0.a f254654b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, jn0.a aVar, Context context) {
        super(context, 3);
        this.f254653a = bVar;
        this.f254654b = aVar;
    }

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int i16) {
        c cVar;
        b bVar = this.f254653a;
        Context context = bVar.f254656b;
        char c16 = 0;
        if (context != null) {
            o.e(context, "null cannot be cast to non-null type android.app.Activity");
            int rotation = ((Activity) context).getWindowManager().getDefaultDisplay().getRotation();
            if (rotation == bVar.f254655a) {
                return;
            }
            m2.j("MicroMsg.PreviewOrientationFit", "last rotation :" + bVar.f254655a + " ,current rotation:" + rotation, null);
            bVar.f254655a = rotation;
            if (rotation != 0) {
                if (rotation == 1) {
                    c16 = 'Z';
                } else if (rotation == 2) {
                    c16 = '\u00b4';
                } else if (rotation == 3) {
                    c16 = '\u010e';
                }
            }
            jn0.a aVar = this.f254654b;
            if (c16 != 0) {
                if (c16 == '\u00b4' && (cVar = bVar.f254657c) != null) {
                    c.f393524d = 90;
                    aVar.getCameraPreviewView().p(cVar);
                    pm0.c cVar2 = p.f215080b;
                    if (cVar2 != null) {
                        cVar2.r(c.f393524d);
                        return;
                    }
                    return;
                }
                return;
            }
            c cVar3 = bVar.f254657c;
            if (cVar3 != null) {
                c.f393524d = 270;
                aVar.getCameraPreviewView().p(cVar3);
                pm0.c cVar4 = p.f215080b;
                if (cVar4 != null) {
                    cVar4.r(c.f393524d);
                }
            }
        }
    }
}
