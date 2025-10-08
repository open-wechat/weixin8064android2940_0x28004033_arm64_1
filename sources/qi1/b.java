package qi1;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.ui.widget.dialog.s1;

/* loaded from: classes8.dex */
public class b implements s1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r1 f337242a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f337243b;

    public b(r1 r1Var, Activity activity) {
        this.f337242a = r1Var;
        this.f337243b = activity;
    }

    @Override // com.tencent.mm.ui.widget.dialog.s1
    public void a(boolean z16, String str, boolean z17) {
        this.f337242a.f198589c.dismiss();
        if (z17) {
            this.f337243b.getSharedPreferences(a3.e(), 0).edit().putBoolean("no_more_show_add_short_cut_dialog", true).apply();
        }
    }
}
