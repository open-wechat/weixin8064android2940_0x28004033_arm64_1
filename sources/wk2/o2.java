package wk2;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class o2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f393007d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(View view) {
        super(0);
        this.f393007d = view;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f393007d;
        TextView textView = (TextView) view.findViewById(R.id.l7n);
        h12.f fVar = h12.f.f257991a;
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        h12.f.a(fVar, context, textView, 10.0f, 0.0f, 8, null);
        return textView;
    }
}
