package y62;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.SpannableString;
import android.widget.TextView;

/* loaded from: classes3.dex */
public final class g7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f430709d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j7 f430710e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SpannableString f430711f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f430712g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f430713h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ TextView f430714i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f430715m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f430716n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g7(Bitmap bitmap, j7 j7Var, SpannableString spannableString, int i16, int i17, TextView textView, long j16, boolean z16) {
        super(0);
        this.f430709d = bitmap;
        this.f430710e = j7Var;
        this.f430711f = spannableString;
        this.f430712g = i16;
        this.f430713h = i17;
        this.f430714i = textView;
        this.f430715m = j16;
        this.f430716n = z16;
    }

    @Override // di5.a
    public Object invoke() {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources(), this.f430709d);
        j7 j7Var = this.f430710e;
        bitmapDrawable.setBounds(0, 0, ((Number) ((oh5.n) j7Var.f430987v1).getValue()).intValue(), ((Number) ((oh5.n) j7Var.f430987v1).getValue()).intValue());
        y45.n nVar = new y45.n(bitmapDrawable, 1);
        String str = j7Var.f430977q1;
        int length = str.length();
        int i16 = this.f430713h;
        SpannableString spannableString = this.f430711f;
        int i17 = this.f430712g;
        y45.n[] nVarArr = (y45.n[]) spannableString.getSpans(i17, length + i16, y45.n.class);
        if (nVarArr != null) {
            for (y45.n nVar2 : nVarArr) {
                spannableString.removeSpan(nVar2);
            }
        }
        spannableString.setSpan(nVar, i17, i16 + str.length(), 33);
        TextView textView = this.f430714i;
        textView.setText(spannableString);
        textView.invalidate();
        long j16 = this.f430715m;
        boolean z16 = this.f430716n;
        TextView textView2 = j7Var.E;
        if (textView2 != null) {
            textView2.invalidate();
            textView2.post(new g6(textView2, j7Var, j16, z16));
        }
        return oh5.f0.f319900a;
    }
}
