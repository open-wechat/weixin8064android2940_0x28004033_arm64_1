package uw0;

import android.view.View;
import com.tencent.mm.msgsubscription.voice.PlayVoiceData;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class i1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f376325d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p1 f376326e;

    public i1(a1 a1Var, p1 p1Var) {
        this.f376325d = a1Var;
        this.f376326e = p1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/msgsubscription/ui/SubscribeMsgRequestDialog$addSingleVoiceTmpMode$acceptWithVoiceView$1$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String url = this.f376325d.f376290e;
        kotlin.jvm.internal.o.g(url, "url");
        long jNanoTime = System.nanoTime();
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, new PlayVoiceData(jNanoTime, url, 0), xw0.e.class, xw0.a.f427947d);
        this.f376326e.f376351J = new h1(jNanoTime);
        ie0.a.h(this, "com/tencent/mm/msgsubscription/ui/SubscribeMsgRequestDialog$addSingleVoiceTmpMode$acceptWithVoiceView$1$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
