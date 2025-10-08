package u32;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class m implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f369391d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f369392e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f369393f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderJumpInfo f369394g;

    public m(v vVar, c75.s0 s0Var, sf2.y0 y0Var, FinderJumpInfo finderJumpInfo) {
        this.f369391d = vVar;
        this.f369392e = s0Var;
        this.f369393f = y0Var;
        this.f369394g = finderJumpInfo;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/comment/FinderAdCommentConvert$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v.A(this.f369391d, this.f369392e, this.f369393f, this.f369394g, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/comment/FinderAdCommentConvert$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
