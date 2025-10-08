package wk2;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i0 f393062d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(i0 i0Var) {
        super(0);
        this.f393062d = i0Var;
    }

    @Override // di5.a
    public Object invoke() {
        WeImageView weImageView = (WeImageView) this.f393062d.f392913b.findViewById(R.id.ewd);
        h12.f fVar = h12.f.f257991a;
        kotlin.jvm.internal.o.d(weImageView);
        fVar.j(weImageView, 20.0f, 20.0f);
        return weImageView;
    }
}
