package l83;

import android.content.res.Resources;
import android.text.TextUtils;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ p f296652d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar) {
        super(0);
        this.f296652d = pVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        TextView textView = new TextView(this.f296652d.f296653a);
        int dimensionPixelSize = textView.getResources().getDimensionPixelSize(R.dimen.dv);
        textView.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
        textView.setGravity(8388627);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 17.0f);
        textView.setTextColor(textView.getResources().getColor(R.color.BW_100_Alpha_0_9));
        textView.setVisibility(4);
        return textView;
    }
}
