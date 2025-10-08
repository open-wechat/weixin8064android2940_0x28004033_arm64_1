package r54;

import android.view.View;
import com.tencent.rtmp.TXLiveConstants;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s44.h0 f342574d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f342575e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b64.f f342576f;

    public p(s44.h0 h0Var, a0 a0Var, b64.f fVar) {
        this.f342574d = h0Var;
        this.f342575e = a0Var;
        this.f342576f = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/logic/BaseProfileLoadLogic$handleAuthor$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a0 a0Var = this.f342575e;
        s44.h0 h0Var = this.f342574d;
        if (h0Var != null) {
            h0Var.b(a0Var.s());
        }
        f64.o.g(f64.o.f226133a, a0Var.s(), 61L, null, this.f342576f, 0L, 0L, 0L, 0L, null, null, 0L, TXLiveConstants.PLAY_WARNING_VIDEO_TIMESTAMP_ROLLBACK, null);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/logic/BaseProfileLoadLogic$handleAuthor$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
