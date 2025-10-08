package tv2;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
public class p0 implements com.tencent.mm.plugin.webview.model.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u0 f367267a;

    public p0(u0 u0Var) {
        this.f367267a = u0Var;
    }

    @Override // com.tencent.mm.plugin.webview.model.n0
    public void a(boolean z16, int i16, String str, String str2, String str3, String str4) {
        u0 u0Var = this.f367267a;
        if (u0Var.f367284d.equals(str)) {
            View view = u0Var.f367282b;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/media/preview/VideoShareWrapper$5", "onFinish", "(ZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/game/media/preview/VideoShareWrapper$5", "onFinish", "(ZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            m2.j("MicroMsg.Haowan.VideoShareWrapper", "success : %b, errCode: %d, localId : %s, mediaId : %s, mediaUrl : %s, costTime: %d", Boolean.valueOf(z16), Integer.valueOf(i16), str, str2, str3, Long.valueOf(System.currentTimeMillis() - u0Var.f367287g));
            s0 s0Var = u0Var.f367286f;
            if (s0Var != null) {
                s0Var.a(new t0(u0Var, u0Var.f367285e, str3, str4));
            }
        }
    }
}
