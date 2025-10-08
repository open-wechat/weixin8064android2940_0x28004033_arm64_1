package di1;

import android.content.res.Resources;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewRecommendV2;
import java.util.LinkedList;
import pa0.n3;
import vj.y8;
import wq4.c64;
import wq4.g54;
import wq4.y54;

/* loaded from: classes9.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AudioPanelTaskBarViewRecommendV2 f211662d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(AudioPanelTaskBarViewRecommendV2 audioPanelTaskBarViewRecommendV2) {
        super(0);
        this.f211662d = audioPanelTaskBarViewRecommendV2;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        LinkedList linkedList;
        c64 c64Var;
        LinkedList linkedList2;
        g54 g54Var;
        LinkedList linkedList3;
        AudioPanelTaskBarViewRecommendV2 audioPanelTaskBarViewRecommendV2 = this.f211662d;
        y54 y54Var = audioPanelTaskBarViewRecommendV2.f87599x;
        String string = y54Var != null ? y54Var.f414941f : null;
        TextView textView = audioPanelTaskBarViewRecommendV2.f87594s;
        if (textView == null) {
            kotlin.jvm.internal.o.o("recommendTitle");
            throw null;
        }
        boolean z16 = true;
        if (string == null || string.length() == 0) {
            string = textView.getResources().getString(R.string.hjd);
        }
        textView.setText(string);
        y54 y54Var2 = audioPanelTaskBarViewRecommendV2.f87599x;
        String string2 = y54Var2 != null ? y54Var2.f414942g : null;
        TextView textView2 = audioPanelTaskBarViewRecommendV2.f87595t;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("recommendDesc");
            throw null;
        }
        if (string2 == null || string2.length() == 0) {
            string2 = textView2.getResources().getString(R.string.hjc);
        }
        textView2.setText(string2);
        y8 y8Var = (y8) bv4.n0.c(y8.class);
        y54 y54Var3 = audioPanelTaskBarViewRecommendV2.f87599x;
        ((n3) y8Var).getClass();
        String str = (y54Var3 == null || (linkedList2 = y54Var3.f414944i) == null || (g54Var = (g54) ph5.n0.X(linkedList2)) == null || (linkedList3 = g54Var.f399633e) == null) ? null : (String) ph5.n0.X(linkedList3);
        if (str == null || str.length() == 0) {
            ImageView imageView = audioPanelTaskBarViewRecommendV2.f87592q;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("recommendCover");
                throw null;
            }
            imageView.setImageResource(R.raw.audio_panel_default_cover);
            audioPanelTaskBarViewRecommendV2.q();
        } else {
            qa0.t tVar = (qa0.t) bv4.n0.c(qa0.t.class);
            ImageView imageView2 = audioPanelTaskBarViewRecommendV2.f87592q;
            if (imageView2 == null) {
                kotlin.jvm.internal.o.o("recommendCover");
                throw null;
            }
            ((s74.m0) tVar).Fa(str, imageView2, 0, new k0(audioPanelTaskBarViewRecommendV2));
        }
        y8 y8Var2 = (y8) bv4.n0.c(y8.class);
        y54 y54Var4 = audioPanelTaskBarViewRecommendV2.f87599x;
        ((n3) y8Var2).getClass();
        String str2 = (y54Var4 == null || (linkedList = y54Var4.f414943h) == null || (c64Var = (c64) ph5.n0.X(linkedList)) == null) ? null : c64Var.f396198g;
        if (str2 != null && str2.length() != 0) {
            z16 = false;
        }
        if (z16) {
            ImageView imageView3 = audioPanelTaskBarViewRecommendV2.f87593r;
            if (imageView3 == null) {
                kotlin.jvm.internal.o.o("recommendUserAvatar");
                throw null;
            }
            imageView3.setVisibility(8);
        } else {
            ImageView imageView4 = audioPanelTaskBarViewRecommendV2.f87593r;
            if (imageView4 == null) {
                kotlin.jvm.internal.o.o("recommendUserAvatar");
                throw null;
            }
            imageView4.setVisibility(0);
            qa0.t tVar2 = (qa0.t) bv4.n0.c(qa0.t.class);
            ImageView imageView5 = audioPanelTaskBarViewRecommendV2.f87593r;
            if (imageView5 == null) {
                kotlin.jvm.internal.o.o("recommendUserAvatar");
                throw null;
            }
            ((s74.m0) tVar2).Fa(str2, imageView5, 0, new l0(audioPanelTaskBarViewRecommendV2));
        }
        return oh5.f0.f319900a;
    }
}
