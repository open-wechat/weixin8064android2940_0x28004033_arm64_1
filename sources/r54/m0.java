package r54;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.google.android.gms.common.Scopes;
import com.tencent.rtmp.TXLiveConstants;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class m0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f342562d;

    public m0(e1 e1Var) {
        this.f342562d = e1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogic$init$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e1 e1Var = this.f342562d;
        int i16 = e1Var.f342486d.f351826g;
        int i17 = i16 == 2 ? 52 : i16 == 8 ? 59 : 51;
        ja0.k0 k0Var = (ja0.k0) bv4.n0.c(ja0.k0.class);
        Context contextS = e1Var.s();
        String str = e1Var.f342490h;
        ((ia0.f1) k0Var).getClass();
        Intent intent = new Intent();
        intent.putExtra("Contact_User", str);
        intent.putExtra("CONTACT_INFO_UI_SOURCE", i17);
        oq4.l.n(contextS, Scopes.PROFILE, ".ui.ContactInfoUI", intent, 213);
        f64.o.g(f64.o.f226133a, e1Var.s(), 22L, null, e1Var.Q, 0L, 0L, 0L, 0L, null, null, 0L, TXLiveConstants.PLAY_WARNING_VIDEO_TIMESTAMP_ROLLBACK, null);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogic$init$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
