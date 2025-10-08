package po2;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public abstract class c extends k {

    /* renamed from: k, reason: collision with root package name */
    public View f329193k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(CharSequence title) {
        super(title);
        kotlin.jvm.internal.o.g(title, "title");
    }

    @Override // po2.k, po2.i
    public void c(ViewGroup viewGroup) {
        super.c(viewGroup);
        if (viewGroup != null) {
            Object parent = viewGroup.getParent();
            kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
            this.f329193k = (View) parent;
            viewGroup.setTag(this);
        }
    }

    public View l() {
        return null;
    }

    public View m() {
        return this.f329215j;
    }

    public int[] n() {
        return new int[]{0, 0};
    }

    public View o() {
        return this.f329215j;
    }
}
