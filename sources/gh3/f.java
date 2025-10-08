package gh3;

import android.content.Context;
import android.os.Message;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.r9;
import nt0.b2;
import nt0.w1;
import r53.i3;
import rg0.j1;
import s53.h0;
import tw4.e1;
import wq4.rw4;

/* loaded from: classes7.dex */
public class f extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f247162a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f247163b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r9 f247164c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f247165d;

    public f(h hVar, boolean z16, Context context, r9 r9Var) {
        this.f247165d = hVar;
        this.f247162a = z16;
        this.f247163b = context;
        this.f247164c = r9Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        int iO = w1.o();
        boolean z16 = this.f247162a;
        j1.u().d().w(34, Integer.valueOf(z16 ? iO & (-524289) : iO | 524288));
        rw4 rw4Var = new rw4();
        rw4Var.f409365d = 524288;
        rw4Var.f409366e = !z16 ? 1 : 0;
        ((lv0.b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new h0(39, rw4Var));
        if (z16) {
            h.a(true);
            b2.v0(this.f247165d.f247170f, true);
        } else {
            Context context = this.f247163b;
            fh3.d0.aa(new e(this, e1.P(context, "", context.getString(R.string.hrc), false, false, null)));
            h.a(false);
        }
        r9 r9Var = this.f247164c;
        if (r9Var != null) {
            r9Var.onNotifyChange(null, null);
        }
    }
}
