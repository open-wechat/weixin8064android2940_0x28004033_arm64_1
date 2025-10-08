package ep1;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.view.animation.AnimationSet;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class x2 {

    /* renamed from: a */
    public boolean f222900a;

    /* renamed from: b */
    public final int f222901b;

    /* renamed from: c */
    public final Context f222902c;

    /* renamed from: d */
    public a3 f222903d;

    /* renamed from: e */
    public final b3 f222904e;

    /* renamed from: f */
    public final LinkedList f222905f = new LinkedList();

    /* renamed from: g */
    public final WalletCollectQrCodeUI f222906g;

    /* renamed from: h */
    public final int f222907h;

    /* renamed from: i */
    public final int f222908i;

    /* renamed from: j */
    public final int f222909j;

    /* renamed from: k */
    public final int f222910k;

    /* renamed from: l */
    public final int f222911l;

    public x2(int i16, Context context, a3 a3Var, b3 b3Var, WalletCollectQrCodeUI walletCollectQrCodeUI) {
        this.f222901b = i16;
        this.f222902c = context;
        this.f222903d = a3Var;
        this.f222904e = b3Var;
        this.f222906g = walletCollectQrCodeUI;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        this.f222907h = ((displayMetrics.widthPixels / 2) - is4.a.b(context, 8)) - is4.a.b(context, 16);
        this.f222909j = is4.a.b(context, 52);
        this.f222910k = is4.a.b(context, 35);
        this.f222911l = is4.a.b(context, 60);
        this.f222908i = is4.a.b(context, 64);
    }

    public void a(int i16) throws Throwable {
        int i17 = this.f222901b;
        int i18 = i16 == 0 ? i17 : i16;
        boolean z16 = this.f222900a;
        LinkedList linkedList = this.f222905f;
        if (z16) {
            linkedList.size();
            return;
        }
        if (linkedList.isEmpty()) {
            return;
        }
        b0 b0Var = (b0) linkedList.poll();
        if (i18 == 0) {
            i18 = i17;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ToastAnimationHelper", "[doAnimation]\uff0cneedRefreshType\uff1a%s", Integer.valueOf(i18));
        this.f222900a = true;
        b3 b3Var = this.f222904e;
        TextView textView = b3Var.f222692g0;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String str = b0Var.f222760n;
        float textSize = b3Var.f222692g0.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this.f222902c, str, textSize));
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) b3Var.f222680a0.getLayoutParams();
        if (b3Var.f222681b.getVisibility() == 0) {
            b3Var.f222682b0.setVisibility(0);
            layoutParams.height = b3Var.f222697k.getHeight() + b3Var.f222681b.getHeight();
        } else {
            b3Var.f222682b0.setVisibility(8);
            layoutParams.height = b3Var.f222697k.getHeight();
        }
        layoutParams.width = b3Var.f222697k.getWidth();
        b3Var.f222680a0.setLayoutParams(layoutParams);
        if (i17 == 2) {
            b3Var.f222690f0.setRoundCorner(true);
            b3Var.f222690f0.setRoundCornerRate(0.1f);
            b3Var.f222690f0.b(b0Var.f222764r, 0, 0, R.drawable.bhm);
        } else {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(b3Var.f222690f0, b0Var.f222753d);
        }
        b3Var.f222694h0.setText(com.tencent.mm.wallet_core.ui.r1.n(b0Var.f222755f, b0Var.f222756g));
        b3Var.f222680a0.setVisibility(0);
        b3Var.f222686d0.setRotation(270.0f);
        AnimationSet animationSet = new AnimationSet(false);
        animationSet.addAnimation(new ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f, 1, 0.5f, 1, 0.5f));
        int i19 = 0;
        for (int i26 = 0; i26 < ((LinkedList) this.f222903d.f222671w).size(); i26++) {
            if (((b0) ((LinkedList) this.f222903d.f222671w).get(i26)).f222754e.equals(b0Var.f222754e)) {
                i19 = i26;
            }
        }
        animationSet.addAnimation(new TranslateAnimation(0.0f, this.f222907h, 0.0f, (b3Var.f222681b.getVisibility() == 0 ? (b3Var.f222697k.getHeight() + this.f222908i) / 2 : b3Var.f222697k.getHeight() / 2) + 0 + this.f222911l + (i19 * this.f222909j) + this.f222910k));
        animationSet.setDuration(300L);
        animationSet.setInterpolator(new DecelerateInterpolator());
        animationSet.setAnimationListener(new v2(this, b0Var, i18));
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(300L);
        scaleAnimation.setInterpolator(new LinearInterpolator());
        scaleAnimation.setAnimationListener(new w2(this, animationSet));
        b3Var.f222680a0.startAnimation(scaleAnimation);
    }
}
