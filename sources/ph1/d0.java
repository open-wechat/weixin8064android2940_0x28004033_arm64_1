package ph1;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.tc;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f327169d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jh1.f0 f327170e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ih1.d f327171f;

    public d0(z0 z0Var, jh1.f0 f0Var, ih1.d dVar) {
        this.f327169d = z0Var;
        this.f327170e = f0Var;
        this.f327171f = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/component/BaseTaskStatusView$onDisconnectedError$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long j16 = this.f327170e.f279950i;
        z0 z0Var = this.f327169d;
        z0Var.getClass();
        ih1.d device = this.f327171f;
        kotlin.jvm.internal.o.g(device, "device");
        m2.j("MicroMsg.BaseTaskStatusView", "try to regenerate device path, device=" + device, null);
        Intent intentD = mh1.g.f304946a.d(ih1.d.a(device, null, null, null, null, "/", null, null, 111, null));
        Context context = z0Var.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
        ((tc) ((MMFragmentActivity) context).startActivityForResult(intentD)).f196675a = new x0(device, z0Var, j16);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/component/BaseTaskStatusView$onDisconnectedError$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
