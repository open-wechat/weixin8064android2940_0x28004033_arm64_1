package ji1;

import android.content.Context;
import android.widget.ImageView;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import ph5.n0;

/* loaded from: classes13.dex */
public final class l implements zh1.b0 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f280191d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f280192e;

    /* renamed from: f, reason: collision with root package name */
    public BallInfo f280193f;

    public l(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f280191d = context;
    }

    @Override // zh1.b0
    public void D(List ballInfoList, BallInfo ballInfo) {
        String str;
        boolean z16;
        boolean z17;
        int i16;
        kotlin.jvm.internal.o.g(ballInfoList, "ballInfoList");
        boolean z18 = false;
        BallInfo ballInfo2 = (BallInfo) n0.Y(w.c(ballInfoList), 0);
        if (ballInfo2 == null) {
            str = "";
        } else {
            str = ballInfo2.f87637g + ',' + ballInfo2.f87634d + ',' + ballInfo2.f87645r + ',' + ballInfo2.f87648u;
        }
        if (kotlin.jvm.internal.o.b(null, str)) {
            m2.s("MicroMsg.FloatBallContentViewHelper", "onFloatBallInfoChanged key not changed", null);
            return;
        }
        this.f280193f = ballInfo2;
        if (ballInfo2 == null) {
            m2.e("MicroMsg.FloatBallContentViewHelper", "loadImage currentBall is null", null);
            ImageView imageView = this.f280192e;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = this.f280192e;
            if (imageView2 != null) {
                imageView2.setImageBitmap(null);
                return;
            }
            return;
        }
        try {
            i16 = ballInfo2.f87648u;
        } catch (Exception e16) {
            m2.n("MicroMsg.FloatBallContentViewHelper", e16, "loadResource exception", new Object[0]);
        }
        if (i16 != -1) {
            ImageView imageView3 = this.f280192e;
            if (imageView3 != null) {
                imageView3.setVisibility(0);
            }
            ImageView imageView4 = this.f280192e;
            if (imageView4 != null) {
                imageView4.setImageResource(i16);
            }
            z16 = true;
        } else {
            z16 = false;
        }
        if (z16) {
            return;
        }
        String str2 = ballInfo2.f87645r;
        String str3 = str2 != null ? str2 : "";
        if (str3.length() == 0) {
            z17 = false;
        } else {
            wt0.d0.f417016a.m(new k(this, str3), str3, null);
            z17 = true;
        }
        if (z17) {
            return;
        }
        int iN = w.n(ballInfo2);
        if (iN != -1) {
            ImageView imageView5 = this.f280192e;
            if (imageView5 != null) {
                imageView5.setVisibility(0);
            }
            ImageView imageView6 = this.f280192e;
            if (imageView6 != null) {
                imageView6.setImageResource(iN);
            }
            z18 = true;
        }
        if (z18) {
            return;
        }
        ImageView imageView7 = this.f280192e;
        if (imageView7 != null) {
            imageView7.setVisibility(8);
        }
        ImageView imageView8 = this.f280192e;
        if (imageView8 != null) {
            imageView8.setImageBitmap(null);
        }
    }
}
