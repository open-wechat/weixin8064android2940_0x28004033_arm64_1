package rs2;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class p0 extends js2.g {
    public static final boolean A = qy1.d.g().l("clicfg_android_fts_enable_multi_msg_show_details", true, true, true);

    /* renamed from: q, reason: collision with root package name */
    public fs2.w f349119q;

    /* renamed from: r, reason: collision with root package name */
    public int f349120r;

    /* renamed from: s, reason: collision with root package name */
    public String f349121s;

    /* renamed from: t, reason: collision with root package name */
    public CharSequence f349122t;

    /* renamed from: u, reason: collision with root package name */
    public CharSequence f349123u;

    /* renamed from: v, reason: collision with root package name */
    public CharSequence f349124v;

    /* renamed from: w, reason: collision with root package name */
    public CharSequence f349125w;

    /* renamed from: x, reason: collision with root package name */
    public String f349126x;

    /* renamed from: y, reason: collision with root package name */
    public final o0 f349127y;

    /* renamed from: z, reason: collision with root package name */
    public final n0 f349128z;

    public p0(int i16) {
        super(5, i16);
        this.f349127y = new o0(this);
        this.f349128z = new n0(this);
    }

    @Override // js2.g
    public void a(Context context, js2.e eVar, Object... objArr) {
        n0 n0Var = (n0) eVar;
        this.f349121s = this.f349119q.f233145e;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String strD = es2.n.d(this.f349121s);
        float textSize = n0Var.f349104d.getTextSize();
        ((w90.e) xVar).getClass();
        this.f349122t = com.tencent.mm.pluginsdk.ui.span.a0.n(context, strD, textSize);
        Object obj = this.f349119q.f233155o;
        if (obj instanceof Integer) {
            this.f349120r = ((Integer) obj).intValue();
        }
        if (!A) {
            int i16 = this.f349120r;
            if (i16 > 1) {
                this.f349123u = context.getResources().getString(R.string.idj, Integer.valueOf(this.f349120r));
                return;
            } else {
                if (i16 == 1) {
                    m(context);
                    return;
                }
                return;
            }
        }
        m2.j("FTSMessageDataItem", "fts multi_msg_show_details enabled", null);
        m(context);
        if (this.f349120r <= 1) {
            View view = n0Var.f349102b;
            if (view != null) {
                view.setMinimumHeight(context.getResources().getDimensionPixelSize(R.dimen.amk));
                n0Var.f349106f.setVisibility(8);
                return;
            }
            return;
        }
        this.f349124v = context.getResources().getString(R.string.o6e, Integer.valueOf(this.f349120r));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f349124v);
        this.f349124v = spannableStringBuilder;
        int i17 = 0;
        while (true) {
            if (i17 >= spannableStringBuilder.length()) {
                i17 = -1;
                break;
            } else if (Character.isDigit(spannableStringBuilder.charAt(i17))) {
                break;
            } else {
                i17++;
            }
        }
        if (i17 != -1) {
            ((SpannableStringBuilder) this.f349124v).setSpan(new ForegroundColorSpan(a3.f181960a.getResources().getColor(R.color.f35342m)), i17, ((int) Math.log10(this.f349120r)) + i17 + 1, 33);
        }
        View view2 = n0Var.f349102b;
        if (view2 != null) {
            view2.setMinimumHeight(context.getResources().getDimensionPixelSize(R.dimen.amh));
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) n0Var.f349103c.getLayoutParams();
            marginLayoutParams.topMargin = context.getResources().getDimensionPixelSize(R.dimen.amg);
            n0Var.f349103c.setLayoutParams(marginLayoutParams);
        }
    }

    @Override // js2.g
    public int f() {
        return this.f349120r < 2 ? 0 : 1;
    }

    @Override // js2.g
    public int h() {
        return this.f349119q.f233158r;
    }

    @Override // js2.g
    public js2.f i() {
        return this.f349127y;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m(android.content.Context r11) {
        /*
            Method dump skipped, instructions count: 890
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rs2.p0.m(android.content.Context):void");
    }
}
