package wh1;

import android.view.View;
import com.tencent.mm.plugin.ball.model.BallInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import zh1.c0;

/* loaded from: classes6.dex */
public class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BallInfo f392029d;

    public g(b bVar, BallInfo ballInfo) {
        this.f392029d = ballInfo;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ball/adapter/FloatBallMenuAdapter$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.ball.service.s sVarE0 = com.tencent.mm.plugin.ball.service.s.E0();
        BallInfo ballInfo = this.f392029d;
        synchronized (sVarE0.f87805d) {
            Set set = (Set) sVarE0.f87805d.get(ballInfo.f87634d);
            if (ji1.w.a(set)) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    ((c0) it.next()).a(ballInfo);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ball/adapter/FloatBallMenuAdapter$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
