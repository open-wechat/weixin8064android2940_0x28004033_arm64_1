package wk2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f393042d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(View view) {
        super(0);
        this.f393042d = view;
    }

    @Override // di5.a
    public Object invoke() {
        return (WeImageView) this.f393042d.findViewById(R.id.suj);
    }
}
