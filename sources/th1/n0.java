package th1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import hl.r2;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class n0 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public r2 f364501d;

    /* renamed from: e, reason: collision with root package name */
    public List f364502e;

    /* renamed from: f, reason: collision with root package name */
    public k0 f364503f;

    /* renamed from: g, reason: collision with root package name */
    public ft4.f f364504g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        String[] stringArrayExtra;
        super.onActivityResult(i16, i17, intent);
        if (intent == null || i16 != 126 || i17 != -1 || (stringArrayExtra = intent.getStringArrayExtra("Select_Contact")) == null) {
            return;
        }
        HashSet hashSet = new HashSet(ph5.b1.c(stringArrayExtra.length));
        ph5.z.p0(stringArrayExtra, hashSet);
        ft4.f fVarD3 = this.f364504g;
        if (fVarD3 == null) {
            fVarD3 = D3();
            this.f364504g = fVarD3;
        }
        if (fVarD3 == null) {
            return;
        }
        b2 b2Var = (b2) fVarD3.getState();
        if (hashSet.size() == b2Var.f364427n.size()) {
            return;
        }
        if (hashSet.isEmpty()) {
            fVarD3.v(new f2(false, null, 2, null));
            return;
        }
        List<z> list = b2Var.f364426m;
        HashMap map = new HashMap();
        for (z zVar : list) {
            map.put(zVar.f364565a, zVar);
        }
        Iterator it = ph5.q1.e(b2Var.f364427n, hashSet).iterator();
        while (it.hasNext()) {
            Object obj = map.get((String) it.next());
            kotlin.jvm.internal.o.d(obj);
            fVarD3.v(new g2(false, (z) obj, null, 4, null));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        this.f364501d = new r2(getRootView());
        ft4.f fVarD3 = this.f364504g;
        if (fVarD3 == null) {
            fVarD3 = D3();
            this.f364504g = fVarD3;
        }
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new l0(this));
        }
        r2 r2Var = this.f364501d;
        if (r2Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        if (r2Var.f262910i == null) {
            r2Var.f262910i = (ImageView) r2Var.f262902a.findViewById(R.id.seo);
        }
        r2Var.f262910i.setOnClickListener(new m0(this));
    }
}
