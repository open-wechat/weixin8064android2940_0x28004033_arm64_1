package bk2;

import android.content.res.Resources;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class v extends com.tencent.mm.plugin.finder.live.plugin.i {

    /* renamed from: p */
    public final oh5.g f16797p;

    /* renamed from: q */
    public final oh5.g f16798q;

    /* renamed from: r */
    public final oh5.g f16799r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f16797p = oh5.h.a(new s(root));
        this.f16798q = oh5.h.a(new r(root));
        this.f16799r = oh5.h.a(new t(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    public final void s1(String anchorUsername) {
        kotlin.jvm.internal.o.g(anchorUsername, "anchorUsername");
        b32.s1 s1VarB = b32.h.f11556a.b(anchorUsername);
        TextView textView = (TextView) ((oh5.n) this.f16797p).getValue();
        Resources resources = this.f3734d.getContext().getResources();
        Object[] objArr = new Object[1];
        objArr[0] = s1VarB != null ? s1VarB.J0() : "";
        textView.setText(resources.getString(R.string.ekv, objArr));
    }
}
