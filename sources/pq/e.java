package pq;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.widget.FrameLayout;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes7.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f329740d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f329741e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f329742f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, Context context, di5.l lVar) {
        super(1);
        this.f329740d = gVar;
        this.f329741e = context;
        this.f329742f = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Activity activity;
        int iIntValue = ((Number) obj).intValue();
        g gVar = this.f329740d;
        int iCeil = (int) Math.ceil(iIntValue * g.a(gVar));
        m2.j("MicroMsg.BizEmoticonContext", "h5 input panel height: " + iIntValue + ", panelHeight:" + iCeil + ", webview density: " + g.a(gVar), null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, iCeil);
        layoutParams.gravity = 80;
        layoutParams.bottomMargin = -iCeil;
        Context context = this.f329741e;
        kotlin.jvm.internal.o.g(context, "context");
        Context baseContext = context;
        while (true) {
            if (!(baseContext instanceof ContextWrapper)) {
                activity = null;
                break;
            }
            if (baseContext instanceof Activity) {
                activity = (Activity) baseContext;
                break;
            }
            baseContext = ((ContextWrapper) baseContext).getBaseContext();
            kotlin.jvm.internal.o.f(baseContext, "getBaseContext(...)");
        }
        di5.l lVar = this.f329742f;
        if (activity == null) {
            m2.s("MicroMsg.BizEmoticonContext", "context isn't Activity, " + context, null);
            lVar.invoke(Boolean.FALSE);
        } else {
            ChatFooterPanel chatFooterPanel = gVar.f329748c;
            activity.addContentView(chatFooterPanel, layoutParams);
            chatFooterPanel.animate().translationY(-iCeil).withStartAction(new d(gVar)).setDuration(300L).start();
            lVar.invoke(Boolean.TRUE);
        }
        return f0.f319900a;
    }
}
