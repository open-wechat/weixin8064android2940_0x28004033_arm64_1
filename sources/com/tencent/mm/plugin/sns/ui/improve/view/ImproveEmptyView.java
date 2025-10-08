package com.tencent.mm.plugin.sns.ui.improve.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.gk;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.b2;
import wk5.n0;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/improve/view/ImproveEmptyView;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class ImproveEmptyView extends RelativeLayout {
    public ImproveEmptyView(Context context) throws Resources.NotFoundException {
        super(context);
        boolean zX = b2.X();
        ad.b(getContext()).inflate(R.layout.f45228dp3, (ViewGroup) this, true);
        TextView textView = (TextView) findViewById(R.id.rb8);
        if (!zX) {
            textView.setText(a.r(getContext(), R.string.f49017md3));
            return;
        }
        String strR = a.r(getContext(), R.string.f49016md2);
        o.d(strR);
        if (n0.y(strR, "@", false)) {
            SpannableString spannableString = new SpannableString(strR);
            Drawable drawableE = gk.e(getContext(), R.raw.icons_filled_camera, a.d(getContext(), R.color.BW_0_Alpha_0_3));
            int iH = a.h(getContext(), R.dimen.f36491ca);
            drawableE.setBounds(0, 0, (drawableE.getIntrinsicWidth() * iH) / drawableE.getIntrinsicHeight(), iH);
            ImageSpan imageSpan = new ImageSpan(drawableE, 2);
            int I = n0.I(strR, "@", 0, false, 6, null);
            spannableString.setSpan(imageSpan, I, I + 1, 33);
            textView.setText(spannableString);
        }
    }

    public ImproveEmptyView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        boolean zX = b2.X();
        ad.b(getContext()).inflate(R.layout.f45228dp3, (ViewGroup) this, true);
        TextView textView = (TextView) findViewById(R.id.rb8);
        if (zX) {
            String strR = a.r(getContext(), R.string.f49016md2);
            o.d(strR);
            if (n0.y(strR, "@", false)) {
                SpannableString spannableString = new SpannableString(strR);
                Drawable drawableE = gk.e(getContext(), R.raw.icons_filled_camera, a.d(getContext(), R.color.BW_0_Alpha_0_3));
                int iH = a.h(getContext(), R.dimen.f36491ca);
                drawableE.setBounds(0, 0, (drawableE.getIntrinsicWidth() * iH) / drawableE.getIntrinsicHeight(), iH);
                ImageSpan imageSpan = new ImageSpan(drawableE, 2);
                int I = n0.I(strR, "@", 0, false, 6, null);
                spannableString.setSpan(imageSpan, I, I + 1, 33);
                textView.setText(spannableString);
                return;
            }
            return;
        }
        textView.setText(a.r(getContext(), R.string.f49017md3));
    }

    public ImproveEmptyView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        boolean zX = b2.X();
        ad.b(getContext()).inflate(R.layout.f45228dp3, (ViewGroup) this, true);
        TextView textView = (TextView) findViewById(R.id.rb8);
        if (zX) {
            String strR = a.r(getContext(), R.string.f49016md2);
            o.d(strR);
            if (n0.y(strR, "@", false)) {
                SpannableString spannableString = new SpannableString(strR);
                Drawable drawableE = gk.e(getContext(), R.raw.icons_filled_camera, a.d(getContext(), R.color.BW_0_Alpha_0_3));
                int iH = a.h(getContext(), R.dimen.f36491ca);
                drawableE.setBounds(0, 0, (drawableE.getIntrinsicWidth() * iH) / drawableE.getIntrinsicHeight(), iH);
                ImageSpan imageSpan = new ImageSpan(drawableE, 2);
                int I = n0.I(strR, "@", 0, false, 6, null);
                spannableString.setSpan(imageSpan, I, I + 1, 33);
                textView.setText(spannableString);
                return;
            }
            return;
        }
        textView.setText(a.r(getContext(), R.string.f49017md3));
    }
}
