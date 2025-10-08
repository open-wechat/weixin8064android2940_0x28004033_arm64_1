package od2;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class k3 extends j3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f318325d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f318326e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f318327f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f318328g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f318329h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f318330i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(o3 o3Var, View itemView) {
        super(o3Var, itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        TextView textView = (TextView) itemView.findViewById(R.id.lia);
        this.f318325d = textView;
        TextView textView2 = (TextView) itemView.findViewById(R.id.kbf);
        this.f318326e = textView2;
        this.f318327f = (ImageView) itemView.findViewById(R.id.e5a);
        this.f318328g = (TextView) itemView.findViewById(R.id.dsm);
        TextView textView3 = (TextView) itemView.findViewById(R.id.bzt);
        this.f318329h = textView3;
        TextView textView4 = (TextView) itemView.findViewById(R.id.qic);
        this.f318330i = textView4;
        textView.setTextSize(1, 15.0f);
        textView2.setTextSize(1, 17.0f);
        textView3.setTextSize(1, 17.0f);
        textView4.setTextSize(1, 14.0f);
    }
}
