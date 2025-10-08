package xd3;

import android.view.View;

/* loaded from: classes10.dex */
public class r implements yd3.a {

    /* renamed from: a */
    public final /* synthetic */ s f422816a;

    public r(s sVar) {
        this.f422816a = sVar;
    }

    @Override // yd3.a
    public void onClick(View view) {
        View.OnClickListener onClickListener = this.f422816a.R;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }
}
