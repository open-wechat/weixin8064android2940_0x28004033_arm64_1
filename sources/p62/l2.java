package p62;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.rz3;

/* loaded from: classes8.dex */
public final class l2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b3 f324910d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o2 f324911e;

    public l2(b3 b3Var, o2 o2Var) {
        this.f324910d = b3Var;
        this.f324911e = o2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        vh0.g gVar;
        rz3 rz3Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback$DeviceAdapter$onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b3 b3Var = this.f324910d;
        b2 b2Var = b3Var.f324634g;
        if (b2Var != null) {
            t21.h hVar = this.f324911e.f325008a;
            k2 k2Var = (k2) b2Var;
            tb2.e eVar = k2Var.f324877d;
            vh0.i iVar = ((zd2.x0) eVar.a(zd2.x0.class)).f444319s;
            String str = (iVar == null || (gVar = iVar.f381704b) == null || (rz3Var = gVar.f381695o) == null) ? null : rz3Var.f409457z;
            boolean z16 = str == null || str.length() == 0;
            String str2 = k2Var.f324878e;
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j(str2, "hlsUrl is nullOrNil!!, return", null);
            } else {
                ((h62.i) eVar.a(h62.i.class)).f259273f = hVar;
                t21.h hVar2 = ((h62.i) eVar.a(h62.i.class)).f259273f;
                if (hVar2 != null) {
                    hVar2.e(new h2(k2Var, str));
                }
                com.tencent.mm.sdk.platformtools.m2.j(str2, "selectDevice: " + eVar + ".business(LiveCastScreenSlice::class.java).selectedDevice", null);
            }
        }
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).Db(yc2.j1.f434041h, b3Var.a());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback$DeviceAdapter$onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
