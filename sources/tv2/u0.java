package tv2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.commlib.view.CycleProgressView;
import com.tencent.mm.plugin.webview.model.d4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes12.dex */
public class u0 {

    /* renamed from: k */
    public static final String f367280k = com.tencent.mm.plugin.game.commlib.util.m.b(com.tencent.mm.plugin.game.commlib.util.l.ONE_WEEK) + "haowan/";

    /* renamed from: a */
    public final Context f367281a;

    /* renamed from: b */
    public final View f367282b;

    /* renamed from: c */
    public final CycleProgressView f367283c;

    /* renamed from: d */
    public String f367284d;

    /* renamed from: e */
    public yt2.l f367285e;

    /* renamed from: f */
    public s0 f367286f;

    /* renamed from: g */
    public long f367287g;

    /* renamed from: h */
    public boolean f367288h = false;

    /* renamed from: i */
    public final com.tencent.mm.plugin.webview.model.n0 f367289i = new p0(this);

    /* renamed from: j */
    public final com.tencent.mm.plugin.webview.model.m0 f367290j = new r0(this);

    public u0(Context context, View view) {
        this.f367281a = context;
        this.f367282b = view;
        this.f367283c = (CycleProgressView) view.findViewById(R.id.cq2);
    }

    public final void a(yt2.l lVar, s0 s0Var) {
        if (lVar == null) {
            return;
        }
        this.f367288h = false;
        this.f367285e = lVar;
        this.f367286f = s0Var;
        if (!lVar.f439440d) {
            if (s0Var != null) {
                s0Var.a(new t0(this, lVar));
                return;
            }
            return;
        }
        View view = this.f367282b;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/media/preview/VideoShareWrapper", "prepareShare", "(Lcom/tencent/mm/plugin/game/autogen/ugc/GameVideoItem;Lcom/tencent/mm/plugin/game/media/preview/VideoShareWrapper$PrepareCallback;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/game/media/preview/VideoShareWrapper", "prepareShare", "(Lcom/tencent/mm/plugin/game/autogen/ugc/GameVideoItem;Lcom/tencent/mm/plugin/game/media/preview/VideoShareWrapper$PrepareCallback;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        aw2.f.l().postToWorker(new n0(this, lVar));
    }

    public void b() {
        this.f367288h = true;
        View view = this.f367282b;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/media/preview/VideoShareWrapper", "stopShare", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/game/media/preview/VideoShareWrapper", "stopShare", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        boolean zE = com.tencent.mm.plugin.webview.modeltools.z.Ia().e(this.f367284d);
        com.tencent.mm.plugin.webview.modeltools.z.Ia().h(this.f367289i);
        d4 d4VarIa = com.tencent.mm.plugin.webview.modeltools.z.Ia();
        com.tencent.mm.plugin.webview.model.m0 m0Var = this.f367290j;
        CopyOnWriteArraySet copyOnWriteArraySet = d4VarIa.f172796e;
        if (copyOnWriteArraySet != null && m0Var != null) {
            copyOnWriteArraySet.remove(m0Var);
        }
        m2.j("MicroMsg.Haowan.VideoShareWrapper", "cancel share task ret:%b, localId:%s", Boolean.valueOf(zE), this.f367284d);
    }
}
