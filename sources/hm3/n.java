package hm3;

import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.o3;

/* loaded from: classes.dex */
public final class n implements l3 {

    /* renamed from: a */
    public final /* synthetic */ o3 f263371a;

    public n(o3 o3Var) {
        this.f263371a = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        this.f263371a.z();
        r4 r4VarH = r4.H("mmkv_ringtone_info");
        kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
        r4VarH.putBoolean("ringtone_exclusive_has_been_educated", true);
    }
}
