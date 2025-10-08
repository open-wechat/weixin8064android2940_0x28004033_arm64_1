package y62;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class wx implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ yx f432107d;

    public wx(yx yxVar) {
        this.f432107d = yxVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/VisitorCastScreenController$onViewMount$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).Db(yc2.j1.f434039f, 1);
        s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
        yx yxVar = this.f432107d;
        if (((com.tencent.mm.feature.finder.live.v4) x0Var).we(((zd2.x0) yxVar.business(zd2.x0.class)).f444317q)) {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            tw4.u7.m(context, context.getResources().getString(R.string.d8h));
        } else {
            d72.b.M3(yxVar, aj0.b.Q3, null, 2, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/VisitorCastScreenController$onViewMount$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
