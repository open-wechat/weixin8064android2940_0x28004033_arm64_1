package y35;

import ah0.v;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.matrix.lifecycle.owners.ProcessUIResumedStateOwner;
import com.tencent.mm.app.x;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.h0;
import y35.a;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final BroadcastReceiver f429413a = new BroadcastReceiver() { // from class: com.tencent.mm.ui.toast.WeToastStarter$msgReceiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Activity activity;
            if (intent != null) {
                CharSequence charSequenceExtra = intent.getCharSequenceExtra("toast_text");
                Integer numValueOf = Integer.valueOf(intent.getIntExtra("toast_icon", 0));
                if (ProcessUIResumedStateOwner.INSTANCE.isForeground()) {
                    h0 h0Var = new h0();
                    WeakReference weakReferenceK = x.k();
                    if (weakReferenceK == null || (activity = (Activity) weakReferenceK.get()) == null) {
                        WeakReference weakReferenceJ = x.f51230r.j();
                        activity = weakReferenceJ != null ? (Activity) weakReferenceJ.get() : null;
                    }
                    h0Var.f292782d = activity;
                    if (activity != null && (activity instanceof Activity) && activity.isFinishing()) {
                        if (intent.getBooleanExtra("toast_ignore", false)) {
                            m2.j("WeToastStarter", "msgReceiver ignoreFinishing!!", null);
                            return;
                        } else {
                            m2.j("WeToastStarter", "topActivity is finishing!!", null);
                            v.T(100L, new a(h0Var, numValueOf, charSequenceExtra));
                            return;
                        }
                    }
                    if (h0Var.f292782d == null) {
                        h0Var.f292782d = a3.f181960a;
                    }
                    m2.j("WeToastStarter", "msgReceiver topActivity:%s", h0Var.f292782d);
                    if (numValueOf.intValue() > 0 && charSequenceExtra != null) {
                        Context context2 = (Context) h0Var.f292782d;
                        int i16 = c4.f198366n;
                        b4 b4Var = new b4(context2);
                        b4Var.f198353c = charSequenceExtra;
                        b4Var.b(numValueOf.intValue());
                        b4Var.c();
                        return;
                    }
                    if (charSequenceExtra != null) {
                        Context context3 = (Context) h0Var.f292782d;
                        int i17 = c4.f198366n;
                        b4 b4Var2 = new b4(context3);
                        b4Var2.f198353c = charSequenceExtra;
                        b4Var2.c();
                    }
                }
            }
        }
    };
}
