package ig3;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.tab.list.BaseBizProfileFragment;

/* loaded from: classes13.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ BaseBizProfileFragment f269918d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(BaseBizProfileFragment baseBizProfileFragment) {
        super(0);
        this.f269918d = baseBizProfileFragment;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f269918d.N().findViewById(R.id.an6);
    }
}
