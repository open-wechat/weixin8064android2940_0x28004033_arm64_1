package xb2;

import android.content.Context;
import android.widget.Toast;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.j1;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import tw4.u7;
import wq4.rv1;
import y62.kt;

/* loaded from: classes3.dex */
public final class b implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f422172a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f422173b;

    public b(d dVar, String str) {
        this.f422172a = dVar;
        this.f422173b = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        StringBuilder sb6 = new StringBuilder("reserve cgi: errCode=");
        sb6.append(fVar.f66521b);
        sb6.append(", errType=");
        sb6.append(fVar.f66520a);
        sb6.append(", noticeId=");
        d dVar = this.f422172a;
        sb6.append(dVar.f422176i.getString(4));
        sb6.append(", anchorUsername=");
        String str = this.f422173b;
        sb6.append(str);
        m2.j("LiveNoticeGuidePanel", sb6.toString(), null);
        int i16 = fVar.f66521b;
        Context context = dVar.f111732d;
        rv1 rv1Var = dVar.f422176i;
        if (i16 == 0 && fVar.f66520a == 0) {
            rv1Var.set(1, 0);
            j1 j1Var = j1.f102216a;
            String string = rv1Var.getString(4);
            if (string == null) {
                string = "";
            }
            rv1 rv1VarE = j1Var.e(str, string);
            if (rv1VarE != null) {
                rv1VarE.set(1, Integer.valueOf(rv1Var.getInteger(1)));
            } else {
                String string2 = rv1Var.getString(4);
                if (string2 != null) {
                    j1Var.a(str, string2, rv1Var);
                }
            }
            Toast toastMakeText = u7.makeText(context, context.getString(R.string.e0j), 0);
            toastMakeText.setGravity(17, 0, 0);
            toastMakeText.show();
        } else {
            u7.makeText(context, R.string.msg_net_error, 0).show();
        }
        String string3 = rv1Var.getString(4);
        dVar.w(2, 2, string3 != null ? string3 : "");
        dVar.a();
        ((kt) dVar.f422175h).a();
        return f0.f319900a;
    }
}
