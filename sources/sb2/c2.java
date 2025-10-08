package sb2;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMNeat7extView;
import md2.k4;
import qb2.fd;
import qb2.k8;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class c2 extends w1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(r62.a commentItemDependency) {
        super(commentItemDependency);
        kotlin.jvm.internal.o.g(commentItemDependency, "commentItemDependency");
    }

    @Override // r62.h
    public void c(Context context, od2.b2 holder, fd msg, int i16) throws Exception {
        String string;
        SpannableString spannableString;
        String str;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(msg, "msg");
        boolean z16 = true;
        boolean z17 = false;
        boolean z18 = x8.D0(msg.a(), nt0.w1.s()) || x8.D0(msg.a(), np2.c.e(context));
        Drawable drawable = context.getResources().getDrawable(R.drawable.c4d);
        drawable.setBounds(0, 0, ((Number) ((oh5.n) this.f342827c).getValue()).intValue(), ((Number) ((oh5.n) this.f342828d).getValue()).intValue());
        y45.n nVar = new y45.n(drawable, 1);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("  ");
        spannableStringBuilder.setSpan(nVar, 0, 1, 33);
        if (z18) {
            string = context.getResources().getString(R.string.dsx);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            z16 = false;
        } else {
            string = kotlin.jvm.internal.o.b(this.f342825a.s(), msg.a()) ? context.getString(R.string.dsj) : k4.G0(k4.f304092a, msg.a(), msg.i(), false, 4, null);
            kotlin.jvm.internal.o.d(string);
        }
        String string2 = context.getResources().getString(R.string.dsi);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        if (kotlin.jvm.internal.o.b(string, context.getResources().getString(R.string.dsx))) {
            spannableString = new SpannableString(context.getResources().getString(R.string.dsw, string2));
        } else {
            z17 = z16;
            spannableString = new SpannableString(context.getResources().getString(R.string.dsv, string, string2));
        }
        MMNeat7extView mMNeat7extView = holder.f318002e;
        mMNeat7extView.setTag(R.id.f40979e65, spannableString);
        mMNeat7extView.setTag(R.id.e68, string2);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(mMNeat7extView, "finder_live_comment_red_packet");
        if (msg instanceof k8) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(mMNeat7extView, 8, 25561);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(mMNeat7extView, new a2(msg));
        }
        if (z17) {
            str = string2;
            int I = wk5.n0.I(spannableString, string, 0, false, 6, null);
            if (I >= 0 && string.length() + I <= spannableString.length()) {
                spannableString.setSpan(new ForegroundColorSpan(context.getResources().getColor(R.color.f36052ta)), I, string.length() + I, 33);
            }
        } else {
            str = string2;
        }
        int I2 = wk5.n0.I(spannableString, str, 0, false, 6, null);
        if (I2 >= 0 && str.length() + I2 <= spannableString.length()) {
            spannableString.setSpan(new b2(msg, this, context), I2, str.length() + I2, 33);
        }
        spannableStringBuilder.append((CharSequence) spannableString);
        mMNeat7extView.b(spannableStringBuilder);
        mMNeat7extView.setTextSize(this.f342832h);
        holder.f318003f.setBackground(context.getResources().getDrawable(R.drawable.a1k));
    }

    @Override // r62.h
    public fd d(xa1 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        return new k8(msg);
    }

    @Override // r62.h
    public int m() {
        return 20019;
    }
}
