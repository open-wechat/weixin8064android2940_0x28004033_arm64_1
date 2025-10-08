package androidx.preference;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.TextUtils;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public class c extends Preference {
    public final long R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, List list, long j16) {
        super(context, null);
        CharSequence string = null;
        this.f7422J = R.layout.a_m;
        Object obj = u3.j.f369215a;
        Context context2 = this.f7423d;
        Drawable drawableB = u3.e.b(context2, R.drawable.agz);
        if ((drawableB == null && this.f7433q != null) || (drawableB != null && this.f7433q != drawableB)) {
            this.f7433q = drawableB;
            this.f7432p = 0;
            n();
        }
        this.f7432p = R.drawable.agz;
        String string2 = context2.getString(R.string.c5w);
        if ((string2 == null && this.f7430n != null) || (string2 != null && !string2.equals(this.f7430n))) {
            this.f7430n = string2;
            n();
        }
        if (999 != this.f7429m) {
            this.f7429m = 999;
            n nVar = this.L;
            if (nVar != null) {
                x xVar = (x) nVar;
                Runnable runnable = xVar.f7529n;
                Handler handler = xVar.f7527i;
                handler.removeCallbacks(runnable);
                handler.post(runnable);
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Preference preference = (Preference) it.next();
            CharSequence charSequence = preference.f7430n;
            boolean z16 = preference instanceof PreferenceGroup;
            if (z16 && !TextUtils.isEmpty(charSequence)) {
                arrayList.add((PreferenceGroup) preference);
            }
            if (arrayList.contains(preference.N)) {
                if (z16) {
                    arrayList.add((PreferenceGroup) preference);
                }
            } else if (!TextUtils.isEmpty(charSequence)) {
                if (string == null) {
                    string = charSequence;
                } else {
                    string = this.f7423d.getString(R.string.jnn, string, charSequence);
                }
            }
        }
        F(string);
        this.R = j16 + 1000000;
    }

    @Override // androidx.preference.Preference
    public long i() {
        return this.R;
    }

    @Override // androidx.preference.Preference
    public void r(f0 f0Var) {
        super.r(f0Var);
        f0Var.f7489e = false;
    }
}
