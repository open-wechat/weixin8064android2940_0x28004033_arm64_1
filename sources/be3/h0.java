package be3;

import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f14750d;

    public h0(q0 q0Var) {
        this.f14750d = q0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q0 q0Var = this.f14750d;
        int circlePagWidth = (int) q0Var.E3().getCirclePagWidth();
        RelativeLayout relativeLayout = (RelativeLayout) ((oh5.n) q0Var.f14778e).getValue();
        if (relativeLayout != null) {
            ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
            layoutParams.width = circlePagWidth;
            layoutParams.height = circlePagWidth;
            relativeLayout.setLayoutParams(layoutParams);
            relativeLayout.setY(q0Var.E3().getCircleY() - ((int) (circlePagWidth * 0.5d)));
            m2.j("MicroMsg.PalmPrintPreviewUIC", "[setCircleStyle] circle pag y:" + relativeLayout.getY() + ", pagSize:" + circlePagWidth, null);
        }
        ViewGroup.LayoutParams layoutParams2 = q0Var.D3().getLayoutParams();
        int i16 = (int) (circlePagWidth * 0.4f);
        layoutParams2.width = i16;
        layoutParams2.height = i16;
        q0Var.D3().setLayoutParams(layoutParams2);
        RelativeLayout relativeLayout2 = (RelativeLayout) ((oh5.n) q0Var.f14777d).getValue();
        if (relativeLayout2 != null) {
            relativeLayout2.postDelayed(new i0(relativeLayout2, q0Var), 30L);
        }
    }
}
