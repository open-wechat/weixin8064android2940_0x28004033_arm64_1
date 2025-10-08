package wh1;

import android.view.View;
import com.tencent.mm.plugin.ball.model.BallInfo;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class j implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BallInfo f392032d;

    /* renamed from: e */
    public final /* synthetic */ b f392033e;

    public j(b bVar, BallInfo ballInfo) {
        this.f392033e = bVar;
        this.f392032d = ballInfo;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ball/adapter/FloatBallMenuAdapter$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BallInfo ballInfo = this.f392032d;
        ballInfo.M.f87677m = 1;
        this.f392033e.f392013i.a(ballInfo);
        ie0.a.h(this, "com/tencent/mm/plugin/ball/adapter/FloatBallMenuAdapter$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
