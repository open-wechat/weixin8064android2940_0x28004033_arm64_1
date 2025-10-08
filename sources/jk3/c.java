package jk3;

import android.content.Context;
import com.tencent.mm.plugin.recordvideo.ui.editor.view.BehaviorStatusView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes7.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Context f280637d;

    /* renamed from: e */
    public final /* synthetic */ BehaviorStatusView f280638e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, BehaviorStatusView behaviorStatusView) {
        super(0);
        this.f280637d = context;
        this.f280638e = behaviorStatusView;
    }

    @Override // di5.a
    public Object invoke() {
        WeImageView weImageView = new WeImageView(this.f280637d);
        BehaviorStatusView behaviorStatusView = this.f280638e;
        weImageView.setImageResource(behaviorStatusView.f147127f.f280639a);
        weImageView.setIconColor(behaviorStatusView.f147127f.f280642d);
        return weImageView;
    }
}
