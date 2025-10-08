package hj3;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h f262156d;

    /* renamed from: e */
    public final /* synthetic */ Context f262157e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h hVar, Context context) {
        super(0);
        this.f262156d = hVar;
        this.f262157e = context;
    }

    @Override // di5.a
    public Object invoke() {
        h hVar = this.f262156d;
        LinearLayout linearLayout = (LinearLayout) hVar.findViewById(R.id.b6_);
        TextView textView = (TextView) linearLayout.findViewById(R.id.b6a);
        Context context = this.f262157e;
        textView.setText(is4.a.r(context, R.string.k6l));
        TextView textView2 = (TextView) linearLayout.findViewById(R.id.b69);
        textView2.setText(is4.a.r(context, R.string.k6i));
        textView2.setOnClickListener(new c(hVar));
        return linearLayout;
    }
}
