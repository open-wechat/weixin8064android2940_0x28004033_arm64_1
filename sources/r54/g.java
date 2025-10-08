package r54;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.tencent.rtmp.TXLiveConstants;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f342519d;

    public g(k kVar) {
        this.f342519d = kVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/logic/BaseMiniStatusLoadLogic$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k kVar = this.f342519d;
        b64.f fVar = kVar.H;
        if (fVar != null) {
            s44.m0 m0Var = kVar.V;
            if (m0Var != null) {
                m0Var.a(4, null);
            }
            e64.o0 o0VarX = ja0.i0.x(fVar, false, 1, null);
            String str = kVar.f342539g;
            Bundle bundle = new Bundle();
            bundle.putString("userName", str);
            bundle.putInt("STATUS_EXPOSED_SCENE", kVar.f342536d.f351826g);
            Context contextC = kVar.c();
            n54.a.d(o0VarX);
            s44.h0 h0VarK = kVar.k();
            if (h0VarK != null) {
                h0VarK.d(contextC, bundle);
            }
            f64.o.g(f64.o.f226133a, kVar.c(), 23L, null, kVar.H, 0L, 0L, 0L, 0L, null, null, 0L, TXLiveConstants.PLAY_WARNING_VIDEO_TIMESTAMP_ROLLBACK, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/logic/BaseMiniStatusLoadLogic$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
