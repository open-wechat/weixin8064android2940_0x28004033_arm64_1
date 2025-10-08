package l83;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f296682d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(i0 i0Var) {
        super(0);
        this.f296682d = i0Var;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = (TextView) this.f296682d.findViewById(R.id.a__);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        textView.setVisibility(vs4.c.a() ? 0 : 8);
        return textView;
    }
}
