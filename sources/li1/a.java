package li1;

import android.view.View;
import com.tencent.mm.plugin.ball.service.s;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f298269d;

    public a(b bVar) {
        this.f298269d = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ball/view/item/FloatBallViewNormalItem$setOnDeleteListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("onViewDeleteButtonClick ");
        b bVar = this.f298269d;
        sb6.append(bVar.f298270d.f270188d.f87637g);
        m2.j("MicroMsg.FloatBallViewNormalItem", sb6.toString(), null);
        s.E0().P(bVar.getBallInfo());
        ie0.a.h(this, "com/tencent/mm/plugin/ball/view/item/FloatBallViewNormalItem$setOnDeleteListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
