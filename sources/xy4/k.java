package xy4;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public abstract class k extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f428427d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f428428e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f428429f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f428430g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f428431h;

    /* renamed from: i, reason: collision with root package name */
    public final View f428432i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(View convertView) {
        super(convertView);
        kotlin.jvm.internal.o.g(convertView, "convertView");
        this.f428427d = convertView;
        View viewFindViewById = convertView.findViewById(R.id.gfx);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f428428e = (ImageView) viewFindViewById;
        View viewFindViewById2 = convertView.findViewById(R.id.gfz);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f428429f = (TextView) viewFindViewById2;
        View viewFindViewById3 = convertView.findViewById(R.id.f41567gg0);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f428430g = (TextView) viewFindViewById3;
        View viewFindViewById4 = convertView.findViewById(R.id.gge);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById4;
        this.f428431h = textView;
        View viewFindViewById5 = convertView.findViewById(R.id.gft);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f428432i = viewFindViewById5;
        textView.setSingleLine(false);
        textView.setMaxLines(2);
    }

    public final void h(TextView view, String str) {
        kotlin.jvm.internal.o.g(view, "view");
        if (x8.K0(str)) {
            return;
        }
        view.setText(es2.q.c(view.getContext(), view.getText(), str));
    }
}
