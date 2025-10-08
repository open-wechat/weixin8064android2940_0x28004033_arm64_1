package wh1;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import ki1.i2;
import ki1.v1;

/* loaded from: classes13.dex */
public class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BallInfo f392020d;

    /* renamed from: e */
    public final /* synthetic */ k f392021e;

    /* renamed from: f */
    public final /* synthetic */ b f392022f;

    public d(b bVar, BallInfo ballInfo, k kVar) {
        this.f392022f = bVar;
        this.f392020d = ballInfo;
        this.f392021e = kVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ball/adapter/FloatBallMenuAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p pVar = o.f392050a;
        Context context = view.getContext();
        BallInfo ballInfo = this.f392020d;
        if (pVar.a(context, ballInfo)) {
            m2.j("MicroMsg.FloatBallMenuAdapter", "onFloatBallListCloseBtn delegate intercept", null);
            ie0.a.h(this, "com/tencent/mm/plugin/ball/adapter/FloatBallMenuAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        b bVar = this.f392022f;
        boolean z16 = bVar.f392015n;
        k kVar = this.f392021e;
        if (z16) {
            int i16 = kVar.f392035e;
            List list = bVar.f392012h;
            if (list != null) {
                boolean z17 = false;
                if (list.size() > 1) {
                    int i17 = kVar.f392035e;
                    if (i17 >= 0 && i17 < bVar.f392012h.size()) {
                        z17 = true;
                    }
                    if (z17) {
                        bVar.f392012h.remove(kVar.f392035e);
                        bVar.notifyItemRemoved(kVar.f392035e);
                    }
                } else if (bVar.f392012h.size() == 1) {
                    int i18 = kVar.f392035e;
                    if (i18 >= 0 && i18 < bVar.f392012h.size()) {
                        z17 = true;
                    }
                    if (z17) {
                        bVar.f392012h.remove(kVar.f392035e);
                        i2 i2Var = bVar.f392016o;
                        if (i2Var != null) {
                            ((v1) i2Var).a(kVar, new e(bVar, kVar));
                        }
                    }
                }
            }
        } else {
            fi1.e eVar = bVar.f392013i;
            if (eVar != null) {
                eVar.b(ballInfo, kVar.getAdapterPosition());
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ball/adapter/FloatBallMenuAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
