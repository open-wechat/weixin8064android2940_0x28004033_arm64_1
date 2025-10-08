package l83;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.ui.widget.avatar_view.MultitalkStatusIconLayout;

/* loaded from: classes12.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MultitalkStatusIconLayout f296626d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(MultitalkStatusIconLayout multitalkStatusIconLayout) {
        super(0);
        this.f296626d = multitalkStatusIconLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f296626d.findViewById(R.id.jw4);
    }
}
