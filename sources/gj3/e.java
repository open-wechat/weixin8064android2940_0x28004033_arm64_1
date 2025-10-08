package gj3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class e extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h f247322d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h hVar) {
        super(0);
        this.f247322d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewA = this.f247322d.a();
        o.d(viewA);
        return (WeImageView) viewA.findViewById(R.id.gxz);
    }
}
