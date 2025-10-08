package xm2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes2.dex */
public final class f8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderVideoLayout f424909d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m7 f424910e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f8(FinderVideoLayout finderVideoLayout, m7 m7Var) {
        super(1);
        this.f424909d = finderVideoLayout;
        this.f424910e = m7Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        fk2.o0 o0VarN3;
        o9 o9Var = (o9) obj;
        if (o9Var != null) {
            FinderVideoLayout finderVideoLayout = this.f424909d;
            finderVideoLayout.setVideoView(o9Var);
            m7 m7Var = this.f424910e;
            oe2.p4 p4Var = m7Var.f425063c;
            FeedData feedData = m7Var.f425061a;
            feedData.getExpectId();
            if (!kotlin.jvm.internal.o.b(o9Var.getVideoMediaId(), m7Var.f425063c.m())) {
                n9 seekBarLayout = finderVideoLayout.getSeekBarLayout();
                if (seekBarLayout != null) {
                    seekBarLayout.setVisibility(0);
                }
                o9Var.setAlpha(0.0f);
                finderVideoLayout.S(o9Var, p4Var, m7Var.f425066f, feedData);
            }
            if (o9Var instanceof FinderThumbPlayerProxy) {
                Context context = finderVideoLayout.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
                if (jzVar != null && (o0VarN3 = jzVar.N3(-1)) != null && (o0VarN3 instanceof fk2.a4)) {
                    ((FinderThumbPlayerProxy) o9Var).setCommentScene(o0VarN3.f230518h.getInteger(5));
                }
            }
            o9Var.setLoop(finderVideoLayout.isLoop);
            o9Var.D();
            com.tencent.mm.sdk.platformtools.m2.j(finderVideoLayout.getFTPPTag(), "[FinderVideoLayout#prepareToPlay] layout=[" + finderVideoLayout.getWidth() + ':' + finderVideoLayout.getHeight() + "] videoView=[" + o9Var.getWidth() + ':' + o9Var.getHeight() + "] video=[" + p4Var.f319079e.getFloat(4) + ':' + p4Var.f319079e.getFloat(5) + "] " + finderVideoLayout.d0() + " media=" + p4Var + ' ', null);
        }
        return oh5.f0.f319900a;
    }
}
