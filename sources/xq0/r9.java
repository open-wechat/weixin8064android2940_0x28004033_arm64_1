package xq0;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final class r9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426690d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r9(ShootComposingPluginLayout shootComposingPluginLayout) {
        super(0);
        this.f426690d = shootComposingPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426690d;
        View viewFindViewById = shootComposingPluginLayout.findViewById(R.id.o1f);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = shootComposingPluginLayout.findViewById(R.id.tzr);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        return new ma((RecyclerView) viewFindViewById, (TextView) viewFindViewById2, shootComposingPluginLayout);
    }
}
