package o80;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.ui.widget.dialog.r3;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import nt0.n8;
import s53.d0;
import s53.e0;
import s53.z;
import sn0.g0;
import tw4.u7;

/* loaded from: classes7.dex */
public final class j implements z {

    /* renamed from: d, reason: collision with root package name */
    public boolean f317299d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i8 f317300e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f317301f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f317302g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ WeakReference f317303h;

    public j(i8 i8Var, String str, String str2, WeakReference weakReference) {
        this.f317300e = i8Var;
        this.f317301f = str;
        this.f317302g = str2;
        this.f317303h = weakReference;
    }

    @Override // s53.z
    public void T0(e0 e0Var, d0 d0Var) {
        r3 r3Var;
        if (e0Var == null || d0Var == null || this.f317299d) {
            return;
        }
        ArrayList msgList = d0Var.f351946c;
        o.f(msgList, "msgList");
        Iterator it = msgList.iterator();
        while (it.hasNext()) {
            i8 i8Var = (i8) it.next();
            i8 i8Var2 = this.f317300e;
            if (i8Var2 != null && i8Var.getMsgId() == i8Var2.getMsgId()) {
                i8 i8VarN = g0.U0.n(i8Var.V0(), i8Var.getMsgId());
                StringBuilder sb6 = new StringBuilder("reqRevoke() onNotifyChange msgId=");
                sb6.append(i8VarN != null ? Long.valueOf(i8VarN.getMsgId()) : null);
                sb6.append(" status:");
                sb6.append(i8VarN != null ? Integer.valueOf(i8VarN.S0()) : null);
                m2.j("MMRevoke.RevokeMsgHandler", sb6.toString(), null);
                if (i8VarN != null && i8VarN.S0() == 2) {
                    m2.j("MMRevoke.RevokeMsgHandler", "reqRevoke() STATE_SENT msgId=" + i8Var2.getMsgId(), null);
                    this.f317299d = true;
                    ((k8) n8.b().v()).cb(this);
                    k.f317304a.a(i8VarN, this.f317301f, this.f317302g);
                    return;
                }
                if (i8VarN != null && i8VarN.S0() == 5) {
                    WeakReference weakReference = k.f317305b;
                    if (weakReference != null && (r3Var = (r3) weakReference.get()) != null) {
                        r3Var.dismiss();
                    }
                    nx4.c cVar = (nx4.c) this.f317303h.get();
                    StringBuilder sb7 = new StringBuilder("reqRevoke() STATE_FAILED msgId=");
                    sb7.append(i8Var2.getMsgId());
                    sb7.append(" chattingContext is null:");
                    sb7.append(cVar == null);
                    m2.j("MMRevoke.RevokeMsgHandler", sb7.toString(), null);
                    if (cVar != null) {
                        u7.i(cVar.g(), cVar.q().getString(R.string.b5r), R.raw.icons_filled_error);
                    }
                    this.f317299d = true;
                    ((k8) n8.b().v()).cb(this);
                    l.f317306a.a(i8VarN, 3);
                    return;
                }
            }
        }
    }
}
