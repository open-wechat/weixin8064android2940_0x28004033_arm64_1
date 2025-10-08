package vn2;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.SpannableString;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.view.crit.LivePkCritDoingView;

/* loaded from: classes.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LivePkCritDoingView f385029d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f385030e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SpannableString f385031f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f385032g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f385033h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ TextView f385034i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(LivePkCritDoingView livePkCritDoingView, Bitmap bitmap, SpannableString spannableString, int i16, int i17, TextView textView) {
        super(0);
        this.f385029d = livePkCritDoingView;
        this.f385030e = bitmap;
        this.f385031f = spannableString;
        this.f385032g = i16;
        this.f385033h = i17;
        this.f385034i = textView;
    }

    @Override // di5.a
    public Object invoke() {
        LivePkCritDoingView livePkCritDoingView = this.f385029d;
        BitmapDrawable bitmapDrawable = new BitmapDrawable(livePkCritDoingView.getContext().getResources(), this.f385030e);
        bitmapDrawable.setBounds(0, 0, livePkCritDoingView.getGIFT_ICON_SIZE(), livePkCritDoingView.getGIFT_ICON_SIZE());
        y45.n nVar = new y45.n(bitmapDrawable, 1);
        SpannableString spannableString = this.f385031f;
        int i16 = this.f385032g;
        int i17 = this.f385033h;
        y45.n[] nVarArr = (y45.n[]) spannableString.getSpans(i16, i17, y45.n.class);
        if (nVarArr != null) {
            for (y45.n nVar2 : nVarArr) {
                spannableString.removeSpan(nVar2);
            }
        }
        spannableString.setSpan(nVar, i16, i17, 33);
        TextView textView = this.f385034i;
        textView.setText(spannableString);
        textView.invalidate();
        return oh5.f0.f319900a;
    }
}
