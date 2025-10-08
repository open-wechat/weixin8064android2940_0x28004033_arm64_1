package gq;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.storage.emotion.EmojiInfo;

/* loaded from: classes10.dex */
public class b0 extends r0 {

    /* renamed from: f */
    public final ImageView f255177f;

    /* renamed from: g */
    public final TextView f255178g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(View itemView, j0 j0Var) {
        super(itemView, j0Var);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.a50);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f255177f = (ImageView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.a51);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f255178g = (TextView) viewFindViewById2;
    }

    @Override // gq.r0
    public void h(dq.u0 item) {
        kotlin.jvm.internal.o.g(item, "item");
        super.h(item);
        dq.g gVar = (dq.g) this.f255256e;
        if (gVar != null) {
            ImageView imageView = this.f255177f;
            int i16 = gVar.f215332c;
            IEmojiInfo iEmojiInfo = gVar.f215331b;
            if (i16 != 3) {
                up.h hVar = up.h.f374649a;
                kotlin.jvm.internal.o.e(iEmojiInfo, "null cannot be cast to non-null type com.tencent.mm.storage.emotion.EmojiInfo");
                hVar.d((EmojiInfo) iEmojiInfo, imageView, null);
            } else {
                up.h.f374649a.b(imageView);
                imageView.setImageResource(R.drawable.emoji_download_icon);
            }
            TextView textView = this.f255178g;
            if (i16 == 2) {
                textView.setVisibility(0);
                String strU = ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).fa().u(iEmojiInfo.getMd5());
                textView.setText(strU);
                imageView.setContentDescription(strU);
            } else {
                if (iEmojiInfo.getMd5().equals("08f223fa83f1ca34e143d1e580252c7c")) {
                    imageView.setContentDescription(this.itemView.getContext().getString(R.string.bw0));
                } else if (iEmojiInfo.getMd5().equals("9bd1281af3a31710a45b84d736363691")) {
                    imageView.setContentDescription(this.itemView.getContext().getString(R.string.bwj));
                } else {
                    imageView.setContentDescription(((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).fa().u(iEmojiInfo.getMd5()));
                }
                textView.setVisibility(8);
            }
            if (ru1.m.j(iEmojiInfo)) {
                imageView.setContentDescription(this.itemView.getContext().getString(R.string.bvu));
            }
        }
    }
}
