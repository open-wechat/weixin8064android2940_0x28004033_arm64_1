package g14;

import android.view.animation.Animation;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class k implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CharSequence f235122a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f235123b;

    public k(m mVar, CharSequence charSequence) {
        this.f235123b = mVar;
        this.f235122a = charSequence;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        m mVar = this.f235123b;
        mVar.f235129n.post(mVar.f235133r);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        m mVar = this.f235123b;
        mVar.f235128m.setImageResource(R.drawable.c5p);
        mVar.f235129n.setText(this.f235122a);
        TextView textView = mVar.f235129n;
        textView.setTextColor(textView.getResources().getColor(R.color.aa9));
        mVar.f235129n.removeCallbacks(mVar.f235133r);
    }
}
