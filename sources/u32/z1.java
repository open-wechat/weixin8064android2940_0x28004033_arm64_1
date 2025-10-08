package u32;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class z1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w2 f369556d;

    /* renamed from: e */
    public final /* synthetic */ sf2.y0 f369557e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f369558f;

    public z1(w2 w2Var, sf2.y0 y0Var, c75.s0 s0Var) {
        this.f369556d = w2Var;
        this.f369557e = y0Var;
        this.f369558f = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$onBindViewHolder$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f369556d.q(this.f369557e, this.f369558f, true);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$onBindViewHolder$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
