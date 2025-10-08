package bd4;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class l0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f14578d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f14579e;

    public l0(z0 z0Var, Intent intent) {
        this.f14578d = z0Var;
        this.f14579e = intent;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/voip/floatcard/VoipBaseFloatCardManager$initView$1$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("VoipBaseFloatCardManager", "initView: onAccept clicked", null);
        this.f14578d.k(this.f14579e);
        ie0.a.h(this, "com/tencent/mm/plugin/voip/floatcard/VoipBaseFloatCardManager$initView$1$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
