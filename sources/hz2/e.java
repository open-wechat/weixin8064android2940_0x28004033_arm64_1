package hz2;

import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchLoginCardChooseUI;
import oh5.f0;

/* loaded from: classes12.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ KidsWatchLoginCardChooseUI f265825d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(KidsWatchLoginCardChooseUI kidsWatchLoginCardChooseUI) {
        super(0);
        this.f265825d = kidsWatchLoginCardChooseUI;
    }

    @Override // di5.a
    public Object invoke() {
        KidsWatchLoginCardChooseUI kidsWatchLoginCardChooseUI = this.f265825d;
        kidsWatchLoginCardChooseUI.finish();
        gz2.g gVar = gz2.g.f257164a;
        gz2.c cVar = gz2.c.f257149f;
        String str = kidsWatchLoginCardChooseUI.f134637e;
        if (str != null) {
            gVar.a(cVar, str, gz2.e.f257158e, gz2.d.f257154g, kidsWatchLoginCardChooseUI.f134641i, 0);
            return f0.f319900a;
        }
        kotlin.jvm.internal.o.o("loginUrl");
        throw null;
    }
}
