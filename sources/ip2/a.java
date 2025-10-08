package ip2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;
import kotlin.jvm.internal.o;
import wq4.g1;

/* loaded from: classes9.dex */
public final class a extends Preference {
    public g1 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g1 config, Context context) {
        String string;
        super(context);
        o.g(config, "config");
        o.g(context, "context");
        this.G = R.layout.byv;
        this.K = config;
        String string2 = config.getString(2);
        String str = "";
        S(string2 == null ? "" : string2);
        g1 g1Var = this.K;
        J(String.valueOf(g1Var != null ? Integer.valueOf(g1Var.hashCode()) : null));
        g1 g1Var2 = this.K;
        if (g1Var2 != null && (string = g1Var2.getString(6)) != null) {
            str = string;
        }
        P(str);
    }
}
