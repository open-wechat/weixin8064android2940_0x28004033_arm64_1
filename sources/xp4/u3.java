package xp4;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class u3 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v3 f426156d;

    public u3(v3 v3Var) {
        this.f426156d = v3Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        d4 d4Var = this.f426156d.f426164d;
        if (d4Var.f425926h == null) {
            return false;
        }
        String strTrim = d4Var.f425927i.getText().toString().trim();
        Context context = d4Var.f425925g;
        d4Var.f425922d = tw4.e1.P(context, context.getString(R.string.f46545yv), d4Var.f425925g.getString(R.string.iin), true, true, new y3(d4Var));
        d4Var.f425932q = strTrim;
        if (d4Var.f425928m.size() == 1 && com.tencent.mm.storage.d3.d4((String) d4Var.f425928m.getFirst())) {
            d4Var.c();
            return false;
        }
        d4Var.b();
        return false;
    }
}
