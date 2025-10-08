package od2;

import android.view.View;
import com.tencent.mm.autogen.events.ResendFinderLiveShopMsgEvent;
import dl.tr;
import java.util.ArrayList;
import qb2.fd;

/* loaded from: classes3.dex */
public final class l8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fd f318374d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o8 f318375e;

    public l8(fd fdVar, o8 o8Var) {
        this.f318374d = fdVar;
        this.f318375e = o8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveShopMsgAdapter$_onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        fd fdVar = this.f318374d;
        String strJ = fdVar.j();
        com.tencent.mm.sdk.platformtools.m2.j(this.f318375e.f318448i, "resend msg: " + strJ, null);
        if (strJ != null) {
            ResendFinderLiveShopMsgEvent resendFinderLiveShopMsgEvent = new ResendFinderLiveShopMsgEvent();
            tr trVar = resendFinderLiveShopMsgEvent.f52050g;
            trVar.f214179a = strJ;
            trVar.f214180b = fdVar.t();
            resendFinderLiveShopMsgEvent.e();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveShopMsgAdapter$_onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
