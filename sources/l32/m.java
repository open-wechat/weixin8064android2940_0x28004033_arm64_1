package l32;

import com.tencent.mm.plugin.finder.assist.r7;
import wq4.om2;

/* loaded from: classes7.dex */
public final class m implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a */
    public final /* synthetic */ w f295576a;

    /* renamed from: b */
    public final /* synthetic */ om2 f295577b;

    /* renamed from: c */
    public final /* synthetic */ String f295578c;

    public m(w wVar, om2 om2Var, String str) {
        this.f295576a = wVar;
        this.f295577b = om2Var;
        this.f295578c = str;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) {
        if (z16) {
            r7.f97042a.r(this.f295576a.getContext(), this.f295577b, false, true, this.f295578c, str);
        }
    }
}
