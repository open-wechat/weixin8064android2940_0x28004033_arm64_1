package ig3;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.tab.list.BaseBizProfileFragment;

/* loaded from: classes7.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ BaseBizProfileFragment f269920d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(BaseBizProfileFragment baseBizProfileFragment) {
        super(0);
        this.f269920d = baseBizProfileFragment;
    }

    @Override // di5.a
    public Object invoke() {
        return LayoutInflater.from(this.f269920d.getContext()).inflate(R.layout.a25, (ViewGroup) null, false);
    }
}
