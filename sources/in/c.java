package in;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import h21.f5;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f271133d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ bn4.b f271134e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f271135f;

    public c(String str, bn4.b bVar, Context context) {
        this.f271133d = str;
        this.f271134e = bVar;
        this.f271135f = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String appId;
        zm4.e eVarR;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatting/viewfactory/ChattingAppBrandProfileView$onUpdateViewModel$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("key_username", this.f271133d);
        f5 f5Var = new f5();
        bn4.b bVar = this.f271134e;
        zm4.d dVar = (zm4.d) bVar.getCustom(bVar.f17155e + 38);
        if (dVar == null || (appId = dVar.getAppId()) == null) {
            appId = "";
        }
        f5Var.f258179a = appId;
        f5Var.f258188j = 6;
        zm4.d dVar2 = (zm4.d) bVar.getCustom(bVar.f17155e + 38);
        f5Var.f258186h = (dVar2 == null || (eVarR = dVar2.r()) == null) ? 0 : eVarR.getType();
        intent.putExtra("key_scene_exposed_params", f5Var.a());
        oq4.l.j(this.f271135f, "appbrand", ".ui.AppBrandProfileUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/chatting/viewfactory/ChattingAppBrandProfileView$onUpdateViewModel$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
