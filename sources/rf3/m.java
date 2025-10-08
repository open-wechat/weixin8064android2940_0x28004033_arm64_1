package rf3;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import c75.s0;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import java.util.ArrayList;
import o55.r;

/* loaded from: classes.dex */
public final class m implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ Context f344956d;

    /* renamed from: e */
    public final /* synthetic */ MMRoundCornerImageView f344957e;

    /* renamed from: f */
    public final /* synthetic */ o f344958f;

    /* renamed from: g */
    public final /* synthetic */ h f344959g;

    /* renamed from: h */
    public final /* synthetic */ s0 f344960h;

    public m(Context context, MMRoundCornerImageView mMRoundCornerImageView, o oVar, h hVar, s0 s0Var) {
        this.f344956d = context;
        this.f344957e = mMRoundCornerImageView;
        this.f344958f = oVar;
        this.f344959g = hVar;
        this.f344960h = s0Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/half_screen/desc_image/DescImageItemConvert$onBindViewHolder$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        MMRoundCornerImageView mMRoundCornerImageView = this.f344957e;
        Context context = this.f344956d;
        r rVar = new r(context, mMRoundCornerImageView);
        rVar.f316747u = new k(context);
        rVar.f316750x = new l(this.f344958f, this.f344959g, this.f344960h);
        boolean zN = rVar.n(0, 0);
        ie0.a.i(zN, this, "com/tencent/mm/plugin/profile/half_screen/desc_image/DescImageItemConvert$onBindViewHolder$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return zN;
    }
}
