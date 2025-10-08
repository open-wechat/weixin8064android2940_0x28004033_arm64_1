package s74;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.w1;
import java.util.HashMap;

/* loaded from: classes9.dex */
public abstract class m1 {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f353628a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final rj.j f353629b = new rj.l(500);

    public static final void a(String imageKey, Bitmap bitmap, w1 w1Var, qa0.x xVar) {
        kotlin.jvm.internal.o.g(imageKey, "imageKey");
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        qa0.z zVar = (qa0.z) ((u2) f353629b).get(imageKey);
        if (zVar != null) {
            ah0.v.V(new h1(xVar, zVar));
        } else {
            ((rd5.t0) rd5.t0.f344539d).h(new i1(imageKey, bitmap, w1Var, xVar), "MicroMsg.TingPickImageColorManager");
        }
    }
}
