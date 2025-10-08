package cv;

import android.content.Context;
import com.tencent.mm.pluginsdk.ui.tools.g7;
import com.tencent.mm.vfs.w6;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class n1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f206281d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(WeakReference weakReference) {
        super(1);
        this.f206281d = weakReference;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str = (String) obj;
        if (w6.k(str)) {
            j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
            Context context = (Context) this.f206281d.get();
            ((i70.e) oVar).getClass();
            g7.a(str, context);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizFlutterShareMsgHelper", "doDownloadAndSaveImg file not exist:" + str, null);
        }
        return oh5.f0.f319900a;
    }
}
