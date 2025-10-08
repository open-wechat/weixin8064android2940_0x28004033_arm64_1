package fq;

import android.widget.Button;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.emoji.panel.SmileyPanelView;
import com.tencent.mm.sdk.platformtools.e4;
import kotlin.jvm.internal.q;
import lq.v;
import oh5.f0;

/* loaded from: classes10.dex */
public final class f extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SmileyPanelView f232687d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(SmileyPanelView smileyPanelView) {
        super(0);
        this.f232687d = smileyPanelView;
    }

    @Override // di5.a
    public Object invoke() {
        SmileyPanelView smileyPanelView = this.f232687d;
        dq.h config = smileyPanelView.getConfig();
        if (config != null) {
            boolean z16 = config.f215353q;
            Button button = smileyPanelView.f61817y;
            if (z16) {
                button.setVisibility(0);
                button.setEnabled(config.f215354r);
            } else {
                button.setVisibility(8);
            }
            smileyPanelView.f61816x.setEnabled(config.f215354r);
            boolean z17 = config.f215354r;
            ImageView imageView = smileyPanelView.f61815w;
            if (z17) {
                v.a(imageView, R.raw.icons_outlined_emoji_del, imageView.getContext().getResources().getColor(R.color.FG_0));
            } else {
                v.a(imageView, R.raw.icons_outlined_emoji_del, -3355444);
            }
            if (!config.f215354r) {
                i iVar = smileyPanelView.B;
                e4 e4Var = iVar.f232691d;
                if (e4Var != null) {
                    e4Var.d();
                }
                iVar.f232691d = null;
            }
            if (config.f215352p.length() > 0) {
                button.setText(config.f215352p);
            }
        }
        return f0.f319900a;
    }
}
