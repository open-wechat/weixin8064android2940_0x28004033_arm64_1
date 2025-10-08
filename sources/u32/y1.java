package u32;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class y1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w2 f369547d;

    /* renamed from: e */
    public final /* synthetic */ sf2.y0 f369548e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f369549f;

    public y1(w2 w2Var, sf2.y0 y0Var, c75.s0 s0Var) {
        this.f369547d = w2Var;
        this.f369548e = y0Var;
        this.f369549f = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$onBindViewHolder$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f369547d.q(this.f369548e, this.f369549f, false);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$onBindViewHolder$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
