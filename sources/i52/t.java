package i52;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.w5;
import com.tencent.mm.plugin.finder.view.FinderEmojiView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.ArrayList;
import java.util.Collections;
import sf2.y0;

/* loaded from: classes10.dex */
public final class t implements mq.b {

    /* renamed from: a */
    public final /* synthetic */ ViewGroup f267113a;

    /* renamed from: b */
    public final /* synthetic */ y0 f267114b;

    /* renamed from: c */
    public final /* synthetic */ View f267115c;

    /* renamed from: d */
    public final /* synthetic */ View f267116d;

    /* renamed from: e */
    public final /* synthetic */ FinderEmojiView f267117e;

    /* renamed from: f */
    public final /* synthetic */ ImageView f267118f;

    public t(ViewGroup viewGroup, y0 y0Var, View view, View view2, FinderEmojiView finderEmojiView, ImageView imageView) {
        this.f267113a = viewGroup;
        this.f267114b = y0Var;
        this.f267115c = view;
        this.f267116d = view2;
        this.f267117e = finderEmojiView;
        this.f267118f = imageView;
    }

    @Override // mq.b
    public void a(int i16) {
        ViewGroup viewGroup = this.f267113a;
        y0 y0Var = this.f267114b;
        if (i16 == 1) {
            viewGroup.setVisibility(8);
            IEmojiInfo iEmojiInfo = y0Var.f355670r;
            if (iEmojiInfo != null) {
                w5 w5Var = (w5) bv4.n0.c(w5.class);
                s sVar = new s(this.f267117e, this.f267118f);
                ((com.tencent.mm.feature.emoji.m0) w5Var).getClass();
                up.h.f374649a.c((EmojiInfo) iEmojiInfo, sVar);
                return;
            }
            return;
        }
        if (i16 != 0 && i16 != -1) {
            IEmojiInfo iEmojiInfo2 = y0Var.f355670r;
            if ((iEmojiInfo2 == null || iEmojiInfo2.H0()) ? false : true) {
                Object[] objArr = new Object[3];
                objArr[0] = ah0.v.t(y0Var.f355659d.y0());
                objArr[1] = Integer.valueOf(i16);
                IEmojiInfo iEmojiInfo3 = y0Var.f355670r;
                String md52 = iEmojiInfo3 != null ? iEmojiInfo3.getMd5() : null;
                objArr[2] = md52 != null ? md52 : "";
                m2.j("FinderCommentShareDialogFragment", "commendId %s emojiStatus %d md5 %s not Exist", objArr);
                return;
            }
            return;
        }
        viewGroup.setVisibility(0);
        View view = this.f267115c;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/fragment/FinderCommentShareDialogFragment$setCommentEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/fragment/FinderCommentShareDialogFragment$setCommentEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f267116d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/fragment/FinderCommentShareDialogFragment$setCommentEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/feed/ui/fragment/FinderCommentShareDialogFragment$setCommentEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Object[] objArr2 = new Object[3];
        objArr2[0] = ah0.v.t(y0Var.f355659d.y0());
        objArr2[1] = Integer.valueOf(i16);
        IEmojiInfo iEmojiInfo4 = y0Var.f355670r;
        String md53 = iEmojiInfo4 != null ? iEmojiInfo4.getMd5() : null;
        objArr2[2] = md53 != null ? md53 : "";
        m2.j("FinderCommentShareDialogFragment", "commendId %s emojiStatus %d md5 %s", objArr2);
    }
}
