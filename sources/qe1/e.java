package qe1;

import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* loaded from: classes8.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f336017d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f336018e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageView f336019f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TextView f336020g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ RelativeLayout f336021h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ImageView f336022i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ t f336023m;

    public e(t tVar, boolean z16, TextView textView, ImageView imageView, TextView textView2, RelativeLayout relativeLayout, ImageView imageView2) {
        this.f336023m = tVar;
        this.f336017d = z16;
        this.f336018e = textView;
        this.f336019f = imageView;
        this.f336020g = textView2;
        this.f336021h = relativeLayout;
        this.f336022i = imageView2;
    }

    @Override // java.lang.Runnable
    public void run() {
        t tVar = this.f336023m;
        boolean z16 = this.f336017d;
        int iC = t.c(tVar.getContext(), z16 ? -12 : -8);
        int iC2 = t.c(tVar.getContext(), z16 ? -1 : -3);
        int measuredWidth = this.f336018e.getMeasuredWidth();
        ImageView imageView = this.f336019f;
        int measuredWidth2 = (measuredWidth - imageView.getMeasuredWidth()) >> 1;
        RelativeLayout relativeLayout = this.f336021h;
        ImageView imageView2 = this.f336022i;
        TextView textView = this.f336020g;
        if (measuredWidth2 <= 0 || imageView.getVisibility() == 8) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) textView.getLayoutParams();
            if (layoutParams.leftMargin != iC) {
                layoutParams.leftMargin = iC;
                relativeLayout.updateViewLayout(textView, layoutParams);
            }
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
            if (layoutParams2.rightMargin != iC2) {
                layoutParams2.rightMargin = iC2;
                relativeLayout.updateViewLayout(imageView2, layoutParams2);
                return;
            }
            return;
        }
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) textView.getLayoutParams();
        int i16 = iC - measuredWidth2;
        if (layoutParams3.leftMargin != i16) {
            layoutParams3.leftMargin = i16;
            relativeLayout.updateViewLayout(textView, layoutParams3);
        }
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        int i17 = iC2 + measuredWidth2;
        if (layoutParams4.rightMargin != i17) {
            layoutParams4.rightMargin = i17;
            relativeLayout.updateViewLayout(imageView2, layoutParams4);
        }
    }
}
