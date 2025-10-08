package li1;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.service.g;
import com.tencent.mm.plugin.ball.view.FloatBallRoundGradientFrameLayout;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import ji1.c0;
import ji1.e0;
import ji1.g0;
import kotlin.jvm.internal.o;
import oh5.f0;

/* loaded from: classes6.dex */
public final class b extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public ii1.a f298270d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f298271e;

    /* renamed from: f, reason: collision with root package name */
    public final FrameLayout f298272f;

    /* renamed from: g, reason: collision with root package name */
    public final WeImageView f298273g;

    /* renamed from: h, reason: collision with root package name */
    public final WeImageView f298274h;

    /* renamed from: i, reason: collision with root package name */
    public final WeImageView f298275i;

    /* renamed from: m, reason: collision with root package name */
    public final FloatBallRoundGradientFrameLayout f298276m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, ii1.a item) {
        super(context);
        o.g(context, "context");
        o.g(item, "item");
        this.f298270d = item;
        View.inflate(context, R.layout.e7f, this);
        setLayoutParams(new RelativeLayout.LayoutParams(c0.f280151c, c0.f280152d));
        View viewFindViewById = findViewById(R.id.t6_);
        o.f(viewFindViewById, "findViewById(...)");
        this.f298276m = (FloatBallRoundGradientFrameLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.sp7);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f298271e = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.sp6);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f298273g = (WeImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.ses);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f298272f = (FrameLayout) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.sp5);
        o.f(viewFindViewById5, "findViewById(...)");
        View viewFindViewById6 = findViewById(R.id.f42500tk3);
        o.f(viewFindViewById6, "findViewById(...)");
        WeImageView weImageView = (WeImageView) viewFindViewById6;
        this.f298274h = weImageView;
        View viewFindViewById7 = findViewById(R.id.f42501tk4);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f298275i = (WeImageView) viewFindViewById7;
        weImageView.setOnClickListener(new a(this));
        b(this.f298270d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BallInfo getBallInfo() {
        return this.f298270d.f270188d;
    }

    private final int getRealBallType() {
        return getBallInfo().f87634d == 20 ? getBallInfo().f87635e : getBallInfo().f87634d;
    }

    public final void b(ii1.a item) {
        f0 f0Var;
        o.g(item, "item");
        this.f298270d = item;
        this.f298272f.setVisibility(0);
        ImageView imageView = this.f298271e;
        imageView.setVisibility(0);
        int iA = e0.a(getResources().getDimensionPixelSize(R.dimen.f36464bn));
        int iD = is4.a.d(getContext(), R.color.aby);
        WeImageView weImageView = this.f298274h;
        weImageView.setContentDescription(weImageView.getResources().getString(R.string.f49074lg0));
        weImageView.setPadding(iA, iA, iA, iA);
        weImageView.setIconColor(iD);
        g0 g0Var = g0.f280179a;
        int iD2 = g0Var.d(getRealBallType());
        WeImageView weImageView2 = this.f298275i;
        weImageView2.setImageResource(iD2);
        weImageView2.setAlpha(0.5f);
        weImageView2.setIconColor(iD);
        weImageView2.setPadding(iA, iA, iA, iA);
        g gVar = g.f87734a;
        BallInfo info = getBallInfo();
        o.g(info, "info");
        String strE = info.e();
        o.f(strE, "generateHashKey(...)");
        Bitmap bitmapH = x.H(gVar.a(strE), 500, 500);
        WeImageView weImageView3 = this.f298273g;
        if (bitmapH != null) {
            imageView.setImageBitmap(bitmapH);
            weImageView3.setVisibility(8);
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            weImageView3.setImageResource(g0Var.d(getRealBallType()));
            weImageView3.setVisibility(0);
            imageView.setVisibility(8);
        }
        this.f298276m.setUseBottomGradient(true);
    }
}
