package ig3;

import android.view.View;

/* loaded from: classes.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f269992d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(View view) {
        super(0);
        this.f269992d = view;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f269992d;
        int iB = is4.a.B(view.getContext());
        int iK = is4.a.k(view.getContext());
        if (iB >= iK) {
            iB = iK;
        }
        return Integer.valueOf((int) ((iB - ((int) (is4.a.g(view.getContext()) * 24))) / 1.7777778f));
    }
}
