package y35;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.app.x;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f429410d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Integer f429411e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CharSequence f429412f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(h0 h0Var, Integer num, CharSequence charSequence) {
        super(0);
        this.f429410d = h0Var;
        this.f429411e = num;
        this.f429412f = charSequence;
    }

    @Override // di5.a
    public Object invoke() {
        Activity activity;
        WeakReference weakReferenceK = x.k();
        if (weakReferenceK == null || (activity = (Activity) weakReferenceK.get()) == null) {
            WeakReference weakReferenceJ = x.INSTANCE.j();
            activity = weakReferenceJ != null ? (Activity) weakReferenceJ.get() : null;
        }
        h0 h0Var = this.f429410d;
        h0Var.f292782d = activity;
        if (activity == null) {
            h0Var.f292782d = a3.f181960a;
        }
        m2.j("WeToastStarter", "msgReceiver topActivity:%s", h0Var.f292782d);
        Integer num = this.f429411e;
        o.d(num);
        int iIntValue = num.intValue();
        CharSequence charSequence = this.f429412f;
        if (iIntValue > 0 && charSequence != null) {
            Context context = (Context) h0Var.f292782d;
            int i16 = c4.f198366n;
            b4 b4Var = new b4(context);
            b4Var.f198353c = charSequence;
            b4Var.b(num.intValue());
            b4Var.c();
        } else if (charSequence != null) {
            Context context2 = (Context) h0Var.f292782d;
            int i17 = c4.f198366n;
            b4 b4Var2 = new b4(context2);
            b4Var2.f198353c = charSequence;
            b4Var2.c();
        }
        return f0.f319900a;
    }
}
