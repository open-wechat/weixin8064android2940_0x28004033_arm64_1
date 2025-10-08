package sb2;

import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.finder.live.view.FinderLiveEmojiView;

/* loaded from: classes3.dex */
public final class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f354572d;

    /* renamed from: e */
    public final /* synthetic */ od2.b2 f354573e;

    /* renamed from: f */
    public final /* synthetic */ u f354574f;

    /* renamed from: g */
    public final /* synthetic */ FinderLiveEmojiView f354575g;

    /* renamed from: h */
    public final /* synthetic */ String f354576h;

    /* renamed from: i */
    public final /* synthetic */ com.tencent.mm.protobuf.g f354577i;

    public s(View view, od2.b2 b2Var, u uVar, FinderLiveEmojiView finderLiveEmojiView, String str, com.tencent.mm.protobuf.g gVar) {
        this.f354572d = view;
        this.f354573e = b2Var;
        this.f354574f = uVar;
        this.f354575g = finderLiveEmojiView;
        this.f354576h = str;
        this.f354577i = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View emojiViewContainer = this.f354572d;
        kotlin.jvm.internal.o.f(emojiViewContainer, "$emojiViewContainer");
        Rect rectQ = ah0.v.q(emojiViewContainer);
        od2.b2 b2Var = this.f354573e;
        Rect rectQ2 = ah0.v.q(b2Var.f318003f);
        u uVar = this.f354574f;
        String str = uVar.f354597i;
        StringBuilder sb6 = new StringBuilder("containerRect-right = ");
        sb6.append(rectQ.right);
        sb6.append(", bgRect-right = ");
        sb6.append(rectQ2.right);
        sb6.append(",containerRight = ");
        sb6.append(emojiViewContainer.getRight());
        sb6.append(", emojiRight = ");
        FinderLiveEmojiView finderLiveEmojiView = this.f354575g;
        sb6.append(finderLiveEmojiView.getRight());
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if (rectQ.right > rectQ2.right || emojiViewContainer.getRight() <= finderLiveEmojiView.getRight()) {
            FrameLayout frameLayout = b2Var.f318008n;
            kotlin.jvm.internal.o.f(emojiViewContainer, "$emojiViewContainer");
            if (frameLayout.indexOfChild(emojiViewContainer) != -1) {
                b2Var.f318008n.setVisibility(8);
                kotlin.jvm.internal.o.f(emojiViewContainer, "$emojiViewContainer");
                ah0.v.A(emojiViewContainer);
                b2Var.f318007m.addView(emojiViewContainer);
                b2Var.f318007m.setVisibility(0);
                if (finderLiveEmojiView.getStatus() != 1) {
                    com.tencent.mm.sdk.platformtools.m2.j(uVar.f354597i, "re-loadEmoji, case remove view before emoji load success", null);
                    kotlin.jvm.internal.o.f(emojiViewContainer, "$emojiViewContainer");
                    uVar.q(this.f354576h, this.f354577i, emojiViewContainer);
                }
                finderLiveEmojiView.requestLayout();
            }
        }
    }
}
