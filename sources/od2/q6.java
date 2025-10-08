package od2;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;

/* loaded from: classes.dex */
public final class q6 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d */
    public final TextView f318487d;

    /* renamed from: e */
    public final TextView f318488e;

    /* renamed from: f */
    public final ImageView f318489f;

    /* renamed from: g */
    public final ImageView f318490g;

    /* renamed from: h */
    public final View f318491h;

    /* renamed from: i */
    public final TextView f318492i;

    /* renamed from: m */
    public final TextView f318493m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q6(u6 u6Var, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f318487d = (TextView) itemView.findViewById(R.id.fjg);
        this.f318488e = (TextView) itemView.findViewById(R.id.fjf);
        this.f318489f = (ImageView) itemView.findViewById(R.id.fjd);
        this.f318490g = (ImageView) itemView.findViewById(R.id.q11);
        this.f318491h = itemView.findViewById(R.id.fkd);
        this.f318492i = (TextView) itemView.findViewById(R.id.qyc);
        TextView textView = (TextView) itemView.findViewById(R.id.fke);
        kotlin.jvm.internal.o.d(textView);
        sj.a(textView);
        this.f318493m = textView;
    }
}
