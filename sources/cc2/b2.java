package cc2;

import android.view.View;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.nv1;
import wq4.sv1;

/* loaded from: classes.dex */
public final class b2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f22089d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sv1 f22090e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ nv1 f22091f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f22092g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.view.w2 f22093h;

    public b2(MMActivity mMActivity, sv1 sv1Var, nv1 nv1Var, boolean z16, com.tencent.mm.plugin.finder.view.w2 w2Var) {
        this.f22089d = mMActivity;
        this.f22090e = sv1Var;
        this.f22091f = nv1Var;
        this.f22092g = z16;
        this.f22093h = w2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/moreaction/AnchorMoreLiveNoticeOption$Companion$showNoticeEmptyPanel$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g2.f22260l.a(this.f22089d, this.f22090e, "onItemClicked", this.f22091f, this.f22092g);
        this.f22093h.h();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/moreaction/AnchorMoreLiveNoticeOption$Companion$showNoticeEmptyPanel$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
