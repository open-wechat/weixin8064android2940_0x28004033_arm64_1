package xu2;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.plugin.game.chatroom.view.flow.FlowView;
import com.tencent.mm.plugin.game.media.FixAspectRatioRelativeLayout;
import com.tencent.mm.plugin.game.media.preview.GameVideoView;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;

/* loaded from: classes13.dex */
public final class b implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final RoundCornerRelativeLayout f427675a;

    /* renamed from: b, reason: collision with root package name */
    public final Button f427676b;

    /* renamed from: c, reason: collision with root package name */
    public final ImageView f427677c;

    /* renamed from: d, reason: collision with root package name */
    public final GameVideoView f427678d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f427679e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f427680f;

    /* renamed from: g, reason: collision with root package name */
    public final FlowView f427681g;

    public b(RoundCornerRelativeLayout roundCornerRelativeLayout, Button button, ImageView imageView, GameVideoView gameVideoView, FixAspectRatioRelativeLayout fixAspectRatioRelativeLayout, TextView textView, TextView textView2, FlowView flowView) {
        this.f427675a = roundCornerRelativeLayout;
        this.f427676b = button;
        this.f427677c = imageView;
        this.f427678d = gameVideoView;
        this.f427679e = textView;
        this.f427680f = textView2;
        this.f427681g = flowView;
    }

    @Override // q5.a
    public View h() {
        return this.f427675a;
    }
}
