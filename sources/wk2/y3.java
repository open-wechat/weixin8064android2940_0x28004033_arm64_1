package wk2;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class y3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f393148d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(View view) {
        super(0);
        this.f393148d = view;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f393148d.findViewById(R.id.tpc);
    }
}
