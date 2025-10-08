package qi2;

import com.tencent.mm.plugin.finder.assist.r7;
import wq4.om2;

/* loaded from: classes7.dex */
public final class e0 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a */
    public final /* synthetic */ j0 f337305a;

    /* renamed from: b */
    public final /* synthetic */ om2 f337306b;

    /* renamed from: c */
    public final /* synthetic */ String f337307c;

    public e0(j0 j0Var, om2 om2Var, String str) {
        this.f337305a = j0Var;
        this.f337306b = om2Var;
        this.f337307c = str;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) {
        if (z16) {
            r7.f97042a.r(this.f337305a.getContext(), this.f337306b, true, true, this.f337307c, str);
        }
    }
}
