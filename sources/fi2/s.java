package fi2;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.ui.special.view.PlayTogetherActiveMsgLayout;

/* loaded from: classes7.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ PlayTogetherActiveMsgLayout f229581d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(PlayTogetherActiveMsgLayout playTogetherActiveMsgLayout) {
        super(0);
        this.f229581d = playTogetherActiveMsgLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f229581d.findViewById(R.id.gvq);
    }
}
