package og3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.widget.SayHiItemView;
import kotlin.jvm.internal.q;

/* loaded from: classes13.dex */
public final class a extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ c f319478d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar) {
        super(0);
        this.f319478d = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        return (SayHiItemView) this.f319478d.findViewById(R.id.tt4);
    }
}
