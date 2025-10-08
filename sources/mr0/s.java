package mr0;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.tencent.mm.R;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import g4.e1;
import g4.o1;
import g4.v2;
import java.util.WeakHashMap;

/* loaded from: classes6.dex */
public final class s {

    /* renamed from: a */
    public static final s f306316a = new s();

    public final View a(ViewGroup viewGroup, qo0.a operation, int i16, int i17, int i18, di5.l onOperationClickListener) {
        kotlin.jvm.internal.o.g(viewGroup, "<this>");
        kotlin.jvm.internal.o.g(operation, "operation");
        kotlin.jvm.internal.o.g(onOperationClickListener, "onOperationClickListener");
        String strR = is4.a.r(viewGroup.getContext(), i16);
        LinearLayoutCompat linearLayoutCompat = new LinearLayoutCompat(viewGroup.getContext(), null);
        linearLayoutCompat.setTag(operation);
        linearLayoutCompat.setOrientation(1);
        linearLayoutCompat.setGravity(17);
        LinearLayoutCompat.LayoutParams layoutParams = new LinearLayoutCompat.LayoutParams(linearLayoutCompat.getContext().getResources().getDimensionPixelSize(R.dimen.dj), -2);
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = i18;
        linearLayoutCompat.setLayoutParams(layoutParams);
        WeImageView weImageView = new WeImageView(linearLayoutCompat.getContext());
        weImageView.setTag("icon");
        weImageView.setImageResource(i17);
        weImageView.setEnableColorFilter(false);
        weImageView.setLayoutParams(new LinearLayoutCompat.LayoutParams(weImageView.getContext().getResources().getDimensionPixelSize(R.dimen.cz), weImageView.getContext().getResources().getDimensionPixelSize(R.dimen.cz)));
        weImageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        linearLayoutCompat.addView(weImageView);
        TextView textView = new TextView(linearLayoutCompat.getContext());
        LinearLayoutCompat.LayoutParams layoutParams2 = new LinearLayoutCompat.LayoutParams(-2, -2);
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = textView.getContext().getResources().getDimensionPixelSize(R.dimen.dv);
        textView.setLayoutParams(layoutParams2);
        textView.setText(strR);
        textView.setAlpha(0.5f);
        textView.setTextColor(-1);
        textView.setTextSize(1, 10.0f);
        linearLayoutCompat.addView(textView);
        linearLayoutCompat.setOnClickListener(new r(onOperationClickListener, operation));
        return linearLayoutCompat;
    }

    public final int b(View view) {
        kotlin.jvm.internal.o.g(view, "<this>");
        WeakHashMap weakHashMap = o1.f235921a;
        v2 v2VarA = e1.a(view);
        x3.d dVarA = v2VarA != null ? v2VarA.a(2) : null;
        return dVarA != null ? dVarA.f419671d - dVarA.f419669b : nk.c(view.getContext());
    }
}
