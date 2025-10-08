package wk2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class s1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f393064d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(View view) {
        super(0);
        this.f393064d = view;
    }

    @Override // di5.a
    public Object invoke() {
        return (WeImageView) this.f393064d.findViewById(R.id.sul);
    }
}
