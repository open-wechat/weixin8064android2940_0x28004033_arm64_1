package gq;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.emoji.view.EmojiStatusView;
import com.tencent.mm.storage.emotion.EmojiInfo;

/* loaded from: classes10.dex */
public class x0 extends r0 {

    /* renamed from: f, reason: collision with root package name */
    public boolean f255287f;

    /* renamed from: g, reason: collision with root package name */
    public final EmojiStatusView f255288g;

    /* renamed from: h, reason: collision with root package name */
    public final ProgressBar f255289h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f255290i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(View itemView, boolean z16, j0 j0Var) {
        super(itemView, j0Var);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f255287f = z16;
        View viewFindViewById = itemView.findViewById(R.id.f40001a50);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        EmojiStatusView emojiStatusView = (EmojiStatusView) viewFindViewById;
        this.f255288g = emojiStatusView;
        this.f255289h = (ProgressBar) itemView.findViewById(R.id.czj);
        View viewFindViewById2 = itemView.findViewById(R.id.f40002a51);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = itemView.findViewById(R.id.krb);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f255290i = (TextView) viewFindViewById3;
        emojiStatusView.setDefaultImageResource(0);
    }

    @Override // gq.r0
    public void h(dq.u0 item) {
        kotlin.jvm.internal.o.g(item, "item");
        super.h(item);
        dq.g gVar = (dq.g) this.f255256e;
        if (gVar != null) {
            ProgressBar progressBar = this.f255289h;
            EmojiStatusView emojiStatusView = this.f255288g;
            if (progressBar != null) {
                emojiStatusView.setStatusListener(new w0(this));
                emojiStatusView.setImageDrawable(null);
            }
            IEmojiInfo iEmojiInfo = gVar.f215331b;
            int iB0 = iEmojiInfo.B0();
            TextView textView = this.f255290i;
            if (iB0 == 1) {
                textView.setVisibility(0);
                emojiStatusView.setContentDescription(this.itemView.getContext().getString(R.string.bx6) + iEmojiInfo.E1());
            } else {
                textView.setVisibility(8);
                emojiStatusView.setContentDescription(iEmojiInfo.E1());
            }
            emojiStatusView.y();
            IEmojiInfo emojiInfo = emojiStatusView.getEmojiInfo();
            if (!kotlin.jvm.internal.o.b(emojiInfo != null ? emojiInfo.getMd5() : null, iEmojiInfo.getMd5())) {
                emojiStatusView.setImageDrawable(new ColorDrawable(emojiStatusView.getContext().getResources().getColor(R.color.f35333d)));
            }
            if (this.f255287f) {
                emojiStatusView.setEmojiInfo(iEmojiInfo);
                emojiStatusView.setContentDescription(iEmojiInfo.E1());
            } else {
                up.h hVar = up.h.f374649a;
                kotlin.jvm.internal.o.e(iEmojiInfo, "null cannot be cast to non-null type com.tencent.mm.storage.emotion.EmojiInfo");
                hVar.d((EmojiInfo) iEmojiInfo, emojiStatusView, new ColorDrawable(emojiStatusView.getContext().getResources().getColor(R.color.f35333d)));
            }
        }
    }
}
