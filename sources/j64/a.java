package j64;

import com.tencent.mm.plugin.textstatus.ui.card.TextStatusCardFeedUIC;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.vas.VASActivity;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes10.dex */
public final class a extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f277651d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(e eVar) {
        super(1);
        this.f277651d = eVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        VASActivity vASActivity = (VASActivity) obj;
        e eVar = this.f277651d;
        m2.j(eVar.f277659d, "addStatusFeedVASFragmentToRoot: attach fragment, " + vASActivity, null);
        eVar.f277664i = new WeakReference(vASActivity);
        m2.j(eVar.f277659d, "doOnInit: ", null);
        TextStatusCardFeedUIC textStatusCardFeedUICJ3 = eVar.J3();
        if (textStatusCardFeedUICJ3 != null) {
            textStatusCardFeedUICJ3.f163843t = false;
            d listener = eVar.f277672t;
            o.g(listener, "listener");
            textStatusCardFeedUICJ3.f163837n.add(listener);
        }
        return f0.f319900a;
    }
}
