package r54;

import android.content.Intent;
import android.view.View;
import com.google.android.gms.common.Scopes;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f342521d;

    public h(k kVar) {
        this.f342521d = kVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/logic/BaseMiniStatusLoadLogic$init$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k kVar = this.f342521d;
        kVar.getClass();
        Intent intent = new Intent();
        intent.putExtra("Contact_User", kVar.f342539g);
        int i16 = kVar.f342536d.f351826g;
        intent.putExtra("CONTACT_INFO_UI_SOURCE", i16 == 2 ? 52 : i16 == 8 ? 59 : 51);
        oq4.l.n(kVar.c(), Scopes.PROFILE, ".ui.ContactInfoUI", intent, 213);
        f64.o oVar = f64.o.f226133a;
        f64.o.g(oVar, kVar.c(), 22L, null, kVar.H, 0L, 0L, 0L, 0L, null, null, 12L, 1012, null);
        b64.f fVar = kVar.H;
        String str = fVar != null ? fVar.field_IconID : null;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        String str3 = kVar.f342539g;
        String str4 = fVar != null ? ja0.i0.x(fVar, false, 1, null).f219268i : null;
        b64.f fVar2 = kVar.H;
        f64.o.h(oVar, 7L, str2, 0, str3, null, null, 0, 0L, 0L, str4, fVar2 != null ? Integer.valueOf(ja0.i0.x(fVar2, false, 1, null).f219275s) : null, null, null, null, 14836, null);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/logic/BaseMiniStatusLoadLogic$init$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
