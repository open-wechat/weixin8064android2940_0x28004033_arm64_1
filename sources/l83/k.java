package l83;

import android.graphics.Rect;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p f296627d;

    /* renamed from: e */
    public final /* synthetic */ Rect f296628e;

    public k(p pVar, Rect rect) {
        this.f296627d = pVar;
        this.f296628e = rect;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p pVar = this.f296627d;
        boolean z16 = pVar.f296663k;
        Rect rect = this.f296628e;
        if (z16) {
            boolean z17 = pVar.f296662j;
            pVar.b().setX((rect.right - pVar.b().getResources().getDimensionPixelSize(R.dimen.dv)) - pVar.b().getResources().getDimensionPixelSize(R.dimen.dr));
            pVar.b().setY((rect.bottom - pVar.b().getResources().getDimensionPixelSize(R.dimen.dv)) - pVar.b().getResources().getDimensionPixelSize(R.dimen.d1));
            pVar.b().setVisibility(z17 ? 0 : 4);
        }
        pVar.c().setVisibility(pVar.f296662j ? 0 : 4);
        if (pVar.f296662j) {
            pVar.d().setVisibility(0);
            TextView textViewD = pVar.d();
            ViewGroup.LayoutParams layoutParams = pVar.d().getLayoutParams();
            if (layoutParams != null) {
                int iWidth = rect.width() - pVar.a();
                pVar.d().setMaxWidth(iWidth);
                pVar.d().setWidth(iWidth);
                layoutParams.width = iWidth;
                layoutParams.height = pVar.d().getResources().getDimensionPixelSize(R.dimen.dd);
            } else {
                layoutParams = null;
            }
            textViewD.setLayoutParams(layoutParams);
        }
    }
}
