package vn2;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.SpannableString;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.view.crit.LivePkCritAnounceView;

/* loaded from: classes.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f385048d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f385049e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LivePkCritAnounceView f385050f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ SpannableString f385051g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f385052h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f385053i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(TextView textView, Bitmap bitmap, LivePkCritAnounceView livePkCritAnounceView, SpannableString spannableString, int i16, int i17) {
        super(0);
        this.f385048d = textView;
        this.f385049e = bitmap;
        this.f385050f = livePkCritAnounceView;
        this.f385051g = spannableString;
        this.f385052h = i16;
        this.f385053i = i17;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = this.f385048d;
        BitmapDrawable bitmapDrawable = new BitmapDrawable(textView.getContext().getResources(), this.f385049e);
        LivePkCritAnounceView livePkCritAnounceView = this.f385050f;
        bitmapDrawable.setBounds(0, 0, livePkCritAnounceView.getGIFT_ICON_SIZE(), livePkCritAnounceView.getGIFT_ICON_SIZE());
        y45.n nVar = new y45.n(bitmapDrawable, 1);
        SpannableString spannableString = this.f385051g;
        int i16 = this.f385052h;
        int i17 = this.f385053i;
        y45.n[] nVarArr = (y45.n[]) spannableString.getSpans(i16, i17, y45.n.class);
        if (nVarArr != null) {
            for (y45.n nVar2 : nVarArr) {
                spannableString.removeSpan(nVar2);
            }
        }
        spannableString.setSpan(nVar, i16, i17, 33);
        textView.setText(spannableString);
        textView.invalidate();
        return oh5.f0.f319900a;
    }
}
