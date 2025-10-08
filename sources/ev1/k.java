package ev1;

import android.content.Context;
import android.view.View;
import com.tencent.mm.feature.emoji.api.p6;
import com.tencent.mm.feature.emoji.t3;
import com.tencent.mm.plugin.emojicapture.ui.capture.CaptureContainer;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import wq4.dw3;
import wq4.zv4;

/* loaded from: classes10.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CaptureContainer f224176d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f224177e;

    public k(CaptureContainer captureContainer, Context context) {
        this.f224176d = captureContainer;
        this.f224177e = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        zv4 zv4Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emojicapture/ui/capture/CaptureContainer$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CaptureContainer captureContainer = this.f224176d;
        dw3 dw3Var = captureContainer.f93114v;
        if (dw3Var != null && (zv4Var = dw3Var.f397707g) != null) {
            vj.w wVar = new vj.w(zv4Var);
            p6 p6Var = (p6) bv4.n0.c(p6.class);
            if (p6Var == null) {
                m2.e(captureContainer.f93099d, "unable to get emoticon liteapp feature service", null);
            } else {
                ((t3) p6Var).aa(this.f224177e, wVar);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emojicapture/ui/capture/CaptureContainer$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
