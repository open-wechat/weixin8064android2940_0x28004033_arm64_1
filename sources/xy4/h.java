package xy4;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class h extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f428423d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(View convertView, Context context) {
        super(convertView);
        kotlin.jvm.internal.o.g(convertView, "convertView");
        kotlin.jvm.internal.o.g(context, "context");
        View viewFindViewById = convertView.findViewById(R.id.gfy);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.f428423d = textView;
        textView.setTextColor(context.getResources().getColor(R.color.f35705jj));
        View viewFindViewById2 = convertView.findViewById(R.id.gfp);
        kotlin.jvm.internal.o.e(viewFindViewById2, "null cannot be cast to non-null type android.view.View");
        viewFindViewById2.setBackgroundColor(context.getResources().getColor(R.color.f35701jf));
    }
}
