package ps2;

import android.view.View;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import java.util.ArrayList;
import wq4.gk0;

/* loaded from: classes9.dex */
public final class v implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b0 f330560d;

    /* renamed from: e */
    public final /* synthetic */ String f330561e;

    /* renamed from: f */
    public final /* synthetic */ long f330562f;

    /* renamed from: g */
    public final /* synthetic */ gk0 f330563g;

    /* renamed from: h */
    public final /* synthetic */ int f330564h;

    /* renamed from: i */
    public final /* synthetic */ boolean f330565i;

    public v(b0 b0Var, String str, long j16, gk0 gk0Var, int i16, boolean z16) {
        this.f330560d = b0Var;
        this.f330561e = str;
        this.f330562f = j16;
        this.f330563g = gk0Var;
        this.f330564h = i16;
        this.f330565i = z16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ft4.f stateCenter;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fts/ui/hotsearch/uic/FTSRelevantSearchFooterUIC$buildRelevantFooter$1$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BaseMvvmActivity baseMvvmActivityC3 = this.f330560d.C3();
        if (baseMvvmActivityC3 != null && (stateCenter = baseMvvmActivityC3.getStateCenter()) != null) {
            stateCenter.v(new tc0.f(this.f330561e, this.f330562f, -1, this.f330563g, this.f330564h, 23, this.f330565i, false, 128, null));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fts/ui/hotsearch/uic/FTSRelevantSearchFooterUIC$buildRelevantFooter$1$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
