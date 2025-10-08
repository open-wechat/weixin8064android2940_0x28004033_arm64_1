package bg3;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.ProfileNormalItemView;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class k extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProfileNormalItemView f15703d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(ProfileNormalItemView profileNormalItemView) {
        super(1);
        this.f15703d = profileNormalItemView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Context ctx = (Context) obj;
        kotlin.jvm.internal.o.g(ctx, "ctx");
        View viewInflate = LayoutInflater.from(ctx).inflate(R.layout.ea9, (ViewGroup) this.f15703d.f145019o, false);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type com.tencent.mm.ui.widget.MMRoundCornerImageView");
        return (MMRoundCornerImageView) viewInflate;
    }
}
