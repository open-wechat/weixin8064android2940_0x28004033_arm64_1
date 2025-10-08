package ng3;

import android.widget.TextView;
import com.tencent.mm.plugin.profile.ui.tab.view.BizProfileFollowMoreView;
import oh5.f0;

/* loaded from: classes12.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizProfileFollowMoreView f311160d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f311161e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(BizProfileFollowMoreView bizProfileFollowMoreView, String str) {
        super(0);
        this.f311160d = bizProfileFollowMoreView;
        this.f311161e = str;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = this.f311160d.f145423f;
        if (textView == null) {
            kotlin.jvm.internal.o.o("moreTv");
            throw null;
        }
        String str = this.f311161e;
        textView.setVisibility(str == null || str.length() == 0 ? 8 : 0);
        return f0.f319900a;
    }
}
