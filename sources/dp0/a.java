package dp0;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f215252d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(View view) {
        super(0);
        this.f215252d = view;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f215252d.findViewById(R.id.q7n);
    }
}
