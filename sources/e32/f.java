package e32;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import sf2.r1;
import tw4.u7;
import wq4.al2;
import wq4.sm;

/* loaded from: classes2.dex */
public final class f implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f218158a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r1 f218159b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ sm f218160c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f218161d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMFragmentActivity f218162e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ al2 f218163f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f218164g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f218165h;

    public f(View view, r1 r1Var, sm smVar, di5.a aVar, MMFragmentActivity mMFragmentActivity, al2 al2Var, boolean z16, int i16) {
        this.f218158a = view;
        this.f218159b = r1Var;
        this.f218160c = smVar;
        this.f218161d = aVar;
        this.f218162e = mMFragmentActivity;
        this.f218163f = al2Var;
        this.f218164g = z16;
        this.f218165h = i16;
    }

    @Override // a65.a
    public Object call(Object obj) throws JSONException {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        View view = this.f218158a;
        if (i16 == 0 && fVar.f66521b == 0) {
            u7.makeText(view.getContext(), R.string.gu8, 0).show();
            sm smVar = this.f218160c;
            long j16 = smVar.getLong(0);
            r1 r1Var = this.f218159b;
            ArrayList arrayList = (ArrayList) r1Var.f355563h;
            Iterator it = arrayList.iterator();
            int i17 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i17 = -1;
                    break;
                }
                if (((c) it.next()).f218146a.getLong(0) == j16) {
                    break;
                }
                i17++;
            }
            if (i17 > -1) {
                arrayList.remove(i17);
            }
            this.f218161d.invoke();
            y yVar = y.f218296a;
            MMFragmentActivity mMFragmentActivity = this.f218162e;
            al2 al2Var = this.f218163f;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("bs_id", ah0.v.t(smVar.getLong(0)));
            jSONObject.put("feedid", ah0.v.t(r1Var.getItemId()));
            yVar.a(mMFragmentActivity, al2Var, "already_delete_bullet_screen", false, jSONObject, this.f218164g, smVar.getInteger(6));
            yVar.c(this.f218162e, this.f218160c, this.f218159b, this.f218165h, false);
            yVar.d(this.f218158a, this.f218162e, this.f218160c, r1Var.getItemId(), this.f218165h, false);
        } else {
            u7.makeText(view.getContext(), R.string.gu7, 0).show();
        }
        return oh5.f0.f319900a;
    }
}
