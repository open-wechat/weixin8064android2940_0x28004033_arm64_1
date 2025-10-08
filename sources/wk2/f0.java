package wk2;

import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i0 f392876d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(i0 i0Var) {
        super(0);
        this.f392876d = i0Var;
    }

    @Override // di5.a
    public Object invoke() {
        ImageView imageView = (ImageView) this.f392876d.f392913b.findViewById(R.id.p3k);
        h12.f fVar = h12.f.f257991a;
        kotlin.jvm.internal.o.d(imageView);
        fVar.j(imageView, 20.0f, 20.0f);
        return imageView;
    }
}
