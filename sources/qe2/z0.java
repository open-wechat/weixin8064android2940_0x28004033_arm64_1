package qe2;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;

/* loaded from: classes.dex */
public final class z0 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f336326d;

    /* renamed from: e, reason: collision with root package name */
    public final RecyclerView f336327e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f336328f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f336329g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f336330h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f336331i;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f336332m;

    /* renamed from: n, reason: collision with root package name */
    public final TextView f336333n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(j1 j1Var, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        TextView textView = (TextView) itemView.findViewById(R.id.ir8);
        this.f336326d = textView;
        this.f336327e = (RecyclerView) itemView.findViewById(R.id.q87);
        this.f336328f = (TextView) itemView.findViewById(R.id.pms);
        this.f336329g = (TextView) itemView.findViewById(R.id.irh);
        this.f336330h = (TextView) itemView.findViewById(R.id.isn);
        TextView textView2 = (TextView) itemView.findViewById(R.id.isj);
        this.f336331i = textView2;
        this.f336332m = (ImageView) itemView.findViewById(R.id.f42748l74);
        this.f336333n = (TextView) itemView.findViewById(R.id.q6p);
        oj.o0(textView.getPaint(), 0.8f);
        oj.o0(textView2.getPaint(), 0.8f);
    }
}
