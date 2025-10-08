package fl3;

import android.content.ContentValues;
import android.view.View;
import com.tencent.mm.sdk.storage.mvvm.MvvmStorage;
import java.util.ArrayList;
import nt0.kc;

/* loaded from: classes4.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f231310d;

    public a(j jVar) {
        this.f231310d = jVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/DemoConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ug0.i iVar = ug0.k.f372754h;
        k kVar = (k) ((d) iVar.a(d.class)).C3(k.class);
        ContentValues contentValues = new ContentValues();
        contentValues.put(gl.d4.COL_ID, this.f231310d.f231393d.y0());
        o oVar = (o) kVar.G3(contentValues, kotlin.jvm.internal.i0.a(o.class));
        if (oVar != null) {
            oVar.P0(kc.c());
            MvvmStorage.K3(((d) iVar.a(d.class)).C3(k.class), oVar, false, false, 6, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/DemoConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
