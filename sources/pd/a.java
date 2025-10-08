package pd;

import android.view.View;

/* loaded from: classes12.dex */
public class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d f326612d;

    public a(d dVar) {
        this.f326612d = dVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View.OnClickListener onClickListener = this.f326612d.F;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }
}
