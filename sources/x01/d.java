package x01;

import com.tencent.mm.autogen.events.TabRedDotChangeEvent;
import com.tencent.mm.autogen.events.WeChatTabRedDotEvent;
import dl.f20;

/* loaded from: classes9.dex */
public class d extends de5.n {

    /* renamed from: d */
    public final /* synthetic */ WeChatTabRedDotEvent f419120d;

    /* renamed from: e */
    public final /* synthetic */ f f419121e;

    public d(f fVar, WeChatTabRedDotEvent weChatTabRedDotEvent) {
        this.f419121e = fVar;
        this.f419120d = weChatTabRedDotEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        WeChatTabRedDotEvent weChatTabRedDotEvent = this.f419120d;
        int i16 = weChatTabRedDotEvent.f52320g.f212778a;
        boolean z16 = weChatTabRedDotEvent.f52320g.f212779b;
        int i17 = weChatTabRedDotEvent.f52320g.f212780c;
        f fVar = this.f419121e;
        if (fVar.f419126f.containsKey(Integer.valueOf(weChatTabRedDotEvent.f52320g.f212778a))) {
            f20 f20Var = (f20) fVar.f419126f.get(Integer.valueOf(weChatTabRedDotEvent.f52320g.f212778a));
            f20 f20Var2 = weChatTabRedDotEvent.f52320g;
            fVar.getClass();
            if (f20Var.f212778a == f20Var2.f212778a && (f20Var.f212779b != f20Var2.f212779b || f20Var.f212780c != f20Var2.f212780c)) {
                TabRedDotChangeEvent tabRedDotChangeEvent = new TabRedDotChangeEvent();
                tabRedDotChangeEvent.f52219g.getClass();
                tabRedDotChangeEvent.e();
            }
        }
        fVar.f419126f.put(Integer.valueOf(weChatTabRedDotEvent.f52320g.f212778a), weChatTabRedDotEvent.f52320g);
    }
}
