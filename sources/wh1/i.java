package wh1;

import android.view.View;
import com.tencent.mm.plugin.ball.model.BallInfo;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BallInfo f392031d;

    public i(b bVar, BallInfo ballInfo) {
        this.f392031d = ballInfo;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ball/adapter/FloatBallMenuAdapter$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.ball.service.s.E0().M0(this.f392031d);
        ie0.a.h(this, "com/tencent/mm/plugin/ball/adapter/FloatBallMenuAdapter$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
