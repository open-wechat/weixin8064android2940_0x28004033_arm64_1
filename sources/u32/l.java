package u32;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v f369379d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f369380e;

    /* renamed from: f */
    public final /* synthetic */ sf2.y0 f369381f;

    /* renamed from: g */
    public final /* synthetic */ FinderJumpInfo f369382g;

    public l(v vVar, c75.s0 s0Var, sf2.y0 y0Var, FinderJumpInfo finderJumpInfo) {
        this.f369379d = vVar;
        this.f369380e = s0Var;
        this.f369381f = y0Var;
        this.f369382g = finderJumpInfo;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/comment/FinderAdCommentConvert$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v.A(this.f369379d, this.f369380e, this.f369381f, this.f369382g, 2);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/comment/FinderAdCommentConvert$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
