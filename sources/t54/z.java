package t54;

import android.content.res.Resources;
import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import e64.o1;
import ja0.i0;
import p64.g0;
import r44.f0;
import wk5.n0;

/* loaded from: classes9.dex */
public final class z extends r {

    /* renamed from: d, reason: collision with root package name */
    public final int f361667d;

    /* renamed from: e, reason: collision with root package name */
    public final s44.d f361668e;

    /* renamed from: f, reason: collision with root package name */
    public final s44.c f361669f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(String userName, TextView iconTV, int i16, s44.d iconType, s44.c iconScene) throws Resources.NotFoundException {
        super(iconTV, userName, null, 4, null);
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(iconTV, "iconTV");
        kotlin.jvm.internal.o.g(iconType, "iconType");
        kotlin.jvm.internal.o.g(iconScene, "iconScene");
        this.f361667d = i16;
        this.f361668e = iconType;
        this.f361669f = iconScene;
        b();
    }

    @Override // t54.r
    public void b() throws Resources.NotFoundException {
        String str;
        int color;
        Object obj = a().get();
        SpannableStringBuilder spannableStringBuilder = null;
        TextView textView = obj instanceof TextView ? (TextView) obj : null;
        if (textView == null) {
            return;
        }
        p64.i.a();
        CharSequence text = textView.getText();
        int i16 = this.f361667d;
        s44.d iconType = this.f361668e;
        kotlin.jvm.internal.o.g(iconType, "iconType");
        s44.c iconScene = this.f361669f;
        kotlin.jvm.internal.o.g(iconScene, "iconScene");
        String str2 = this.f361650a;
        boolean z16 = true;
        boolean z17 = false;
        if (!(str2 == null || n0.K(str2))) {
            if (!(text == null || text.length() == 0)) {
                b64.f fVarM = f0.f341985a.M(str2);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                if (fVarM != null) {
                    if (p64.i.a().J() || p64.i.a().F()) {
                        str = "";
                    } else {
                        str = " " + p64.i.a().m(i0.x(fVarM, false, 1, null));
                    }
                    String str3 = str;
                    ImageSpan imageSpanK = p64.i.a().k(textView, fVarM.field_IconID, iconType, fVarM.P0() ? s44.b.GREY : s44.b.DEFAULT, iconScene, i16, fVarM);
                    if (!n0.B(spannableStringBuilder2, '\u2007', false, 2, null)) {
                        spannableStringBuilder2.append('\u2007');
                    }
                    spannableStringBuilder2.append((CharSequence) str3);
                    spannableStringBuilder2.setSpan(imageSpanK, 0, spannableStringBuilder2.length() - str3.length(), 34);
                    o1 o1VarD = g0.d(p64.f0.f325335e, fVarM.field_IconID);
                    e64.g0 g0VarG = o1VarD != null ? g0.g(o1VarD) : null;
                    if (fVarM.P0()) {
                        color = a3.f181960a.getResources().getColor(R.color.BW_0_Alpha_0_2);
                    } else {
                        if (g0VarG != null && g0.j(g0VarG)) {
                            z17 = true;
                        }
                        if (z17) {
                            try {
                                color = Color.parseColor(g0VarG.f219099q);
                            } catch (Throwable th6) {
                                m2.s("MicroMsg.TextStatus.IStatusIconHelper", "hy: given color is incorrect.use default .e:" + th6, null);
                                color = a3.f181960a.getResources().getColor(R.color.f35387ah);
                            }
                        } else {
                            color = a3.f181960a.getResources().getColor(R.color.f35387ah);
                        }
                    }
                    spannableStringBuilder2.setSpan(new ForegroundColorSpan(color), spannableStringBuilder2.length() - str3.length(), spannableStringBuilder2.length(), 34);
                } else {
                    z16 = false;
                }
                if (z16) {
                    spannableStringBuilder = spannableStringBuilder2;
                }
            }
        }
        if (spannableStringBuilder == null || kotlin.jvm.internal.o.b(textView.getText(), spannableStringBuilder)) {
            return;
        }
        textView.setTextSize(10.0f);
        textView.setText(spannableStringBuilder);
        textView.requestLayout();
    }
}
