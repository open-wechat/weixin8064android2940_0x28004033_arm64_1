package et2;

import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import wq4.c2;
import wq4.d2;
import wq4.h2;

/* loaded from: classes4.dex */
public final class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f223870d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c2 f223871e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h2 f223872f;

    public s(x xVar, c2 c2Var, h2 h2Var) {
        this.f223870d = xVar;
        this.f223871e = c2Var;
        this.f223872f = h2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h2 h2Var;
        x xVar;
        int i16;
        x xVar2 = this.f223870d;
        AppCompatActivity activity = xVar2.f223884d.getActivity();
        if (!((activity.isFinishing() || activity.isDestroyed()) ? false : true)) {
            m2.j("MicroMsg.MJTemplateUI", "checkShowActivityTemplateTip: state failed", null);
            return;
        }
        c2 c2Var = this.f223871e;
        o oVar = xVar2.f223884d;
        AppCompatActivity activity2 = oVar.getActivity();
        ((ps0.f) xVar2.a()).getClass();
        d2 d2Var = new d2();
        d2Var.f396975d = R.layout.dm8;
        d2Var.f396976e = Color.parseColor("#C49600");
        d2Var.f396977f = Color.parseColor("#FBF2D1");
        d2Var.f396978g = d2Var.f396976e;
        dt2.m mVar = new dt2.m(activity2, c2Var, d2Var, 0, new p(xVar2), new q(xVar2), 8, null);
        mVar.f366975h = -is4.a.h(oVar.getActivity(), R.dimen.f36490c9);
        mVar.f366974g = true;
        xVar2.f223898u = mVar;
        h2 h2Var2 = this.f223872f;
        LinearLayout linearLayout = xVar2.f223886f;
        if (linearLayout == null) {
            xVar = xVar2;
            h2Var = h2Var2;
        } else {
            mVar.getContentView().measure(0, 0);
            int measuredWidth = mVar.getContentView().getMeasuredWidth();
            int measuredHeight = mVar.getContentView().getMeasuredHeight();
            int[] iArr = new int[2];
            linearLayout.getLocationInWindow(iArr);
            Rect rect = mVar.f366973f;
            linearLayout.getGlobalVisibleRect(rect);
            int iWidth = rect.width();
            int i17 = (iArr[1] - mVar.f366975h) - measuredHeight;
            int i18 = mVar.f366974g ? (iArr[0] + (iWidth / 2)) - (measuredWidth / 2) : iArr[0];
            int iH = nk.h(a3.f181960a);
            Point pointB = nk.b(a3.f181960a);
            int iC = nk.c(a3.f181960a);
            h2Var = h2Var2;
            StringBuilder sb6 = new StringBuilder("showWithTop: [");
            sb6.append(i18);
            sb6.append(", ");
            sb6.append(i17);
            xVar = xVar2;
            sb6.append("], ");
            sb6.append(mVar.f366974g);
            sb6.append(", bottomMargin=");
            sb6.append(mVar.f366975h);
            sb6.append(", pop size=[");
            sb6.append(measuredWidth);
            sb6.append(", ");
            sb6.append(measuredHeight);
            sb6.append("], anchorWidth=");
            sb6.append(iWidth);
            sb6.append(", loc=[");
            sb6.append(iArr[0]);
            sb6.append(',');
            sb6.append(iArr[1]);
            sb6.append("], rect=");
            sb6.append(rect);
            sb6.append(", screen=[");
            sb6.append(pointB.x);
            sb6.append(',');
            sb6.append(pointB.y);
            sb6.append("], statusBarHeight=");
            sb6.append(iH);
            sb6.append(", navHeight=");
            sb6.append(iC);
            m2.j("MicroMsg.MaasAlbumTipPopup", sb6.toString(), null);
            mVar.setAnimationStyle(R.style.f50135y3);
            mVar.f366977j = 200L;
            if (mVar.getBackground() == null) {
                i16 = 0;
                mVar.setBackgroundDrawable(new ColorDrawable(0));
            } else {
                i16 = 0;
            }
            mVar.showAtLocation(linearLayout, i16, i18, i17);
            mVar.b();
        }
        long j16 = mVar.f366977j;
        long j17 = this.f223871e.f396093m;
        x xVar3 = xVar;
        x0 x0Var = xVar3.f223895r;
        o0 o0Var = p1.f293214a;
        kotlinx.coroutines.l.d(x0Var, b0.f293133a, null, new w(j16, xVar3, h2Var, j17, null), 2, null);
    }
}
