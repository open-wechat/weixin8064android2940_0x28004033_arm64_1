package j72;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class w1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f278396d;

    /* renamed from: e */
    public final /* synthetic */ c2 f278397e;

    /* renamed from: f */
    public final /* synthetic */ d2 f278398f;

    /* renamed from: g */
    public final /* synthetic */ String f278399g;

    /* renamed from: h */
    public final /* synthetic */ TextView f278400h;

    /* renamed from: i */
    public final /* synthetic */ View f278401i;

    public w1(String str, c2 c2Var, d2 d2Var, String str2, TextView textView, View view) {
        this.f278396d = str;
        this.f278397e = c2Var;
        this.f278398f = d2Var;
        this.f278399g = str2;
        this.f278400h = textView;
        this.f278401i = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneVoteWidget$refreshVoteState$4$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t.f278342a.e(this.f278396d, 8, (28 & 4) != 0 ? null : null, (28 & 8) != 0 ? null : null, (28 & 16) != 0 ? null : null);
        c2 c2Var = this.f278397e;
        kotlinx.coroutines.x0 x0Var = c2Var.f278132b.f430651r;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, null, null, new v1(c2Var, this.f278398f, this.f278399g, this.f278400h, this.f278396d, this.f278401i, null), 3, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneVoteWidget$refreshVoteState$4$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
