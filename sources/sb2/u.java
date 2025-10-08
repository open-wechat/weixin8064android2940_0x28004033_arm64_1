package sb2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.n6;
import com.tencent.mm.plugin.finder.live.view.FinderLiveEmojiView;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.wj;
import y62.me;

/* loaded from: classes3.dex */
public abstract class u extends r62.h {

    /* renamed from: i, reason: collision with root package name */
    public final String f354597i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(r62.a commentItemDependency) {
        super(commentItemDependency);
        kotlin.jvm.internal.o.g(commentItemDependency, "commentItemDependency");
        this.f354597i = "CommentItemBaseEmoji";
    }

    public void p(Context context, od2.b2 holder, String str, com.tencent.mm.protobuf.g gVar) {
        me meVar;
        me meVar2;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(holder, "holder");
        if (str == null || gVar == null) {
            return;
        }
        r62.a aVar = this.f342825a;
        com.tencent.mm.plugin.finder.live.view.k0 k0VarN = aVar.n();
        FrameLayout frameLayout = holder.f318007m;
        if (k0VarN != null && (meVar2 = (me) k0VarN.getController(me.class)) != null && meVar2.f431264x) {
            frameLayout = holder.f318008n;
        }
        boolean z16 = false;
        frameLayout.setVisibility(0);
        View viewInflate = ad.b(context).inflate(R.layout.f44965e45, (ViewGroup) null);
        frameLayout.addView(viewInflate);
        FinderLiveEmojiView finderLiveEmojiView = (FinderLiveEmojiView) viewInflate.findViewById(R.id.f41996td5);
        q(str, gVar, viewInflate);
        wj.d(viewInflate, context.getResources().getDimensionPixelOffset(R.dimen.f36464bn));
        com.tencent.mm.plugin.finder.live.view.k0 k0VarN2 = aVar.n();
        if (k0VarN2 != null && (meVar = (me) k0VarN2.getController(me.class)) != null && meVar.f431264x) {
            z16 = true;
        }
        if (z16) {
            holder.f318003f.post(new s(viewInflate, holder, this, finderLiveEmojiView, str, gVar));
        }
    }

    public final void q(String str, com.tencent.mm.protobuf.g gVar, View view) {
        me meVar;
        FinderLiveEmojiView finderLiveEmojiView = (FinderLiveEmojiView) view.findViewById(R.id.f41996td5);
        View viewFindViewById = view.findViewById(R.id.td6);
        View viewFindViewById2 = view.findViewById(R.id.tdd);
        View viewFindViewById3 = view.findViewById(R.id.tdb);
        View viewFindViewById4 = view.findViewById(R.id.tdc);
        com.tencent.mm.plugin.finder.live.view.k0 k0VarN = this.f342825a.n();
        if (k0VarN != null && (meVar = (me) k0VarN.getController(me.class)) != null) {
            Integer num = meVar.f431262v;
            if (num != null) {
                int iIntValue = num.intValue();
                finderLiveEmojiView.setEmojiMaxSize(iIntValue);
                viewFindViewById.getLayoutParams().width = iIntValue;
                viewFindViewById.getLayoutParams().height = iIntValue;
                viewFindViewById.requestLayout();
            }
            Integer num2 = meVar.f431263w;
            if (num2 != null) {
                finderLiveEmojiView.setEmojiMinSize(num2.intValue());
            }
        }
        IEmojiInfo iEmojiInfoFa = ((com.tencent.mm.feature.emoji.l2) ((n6) bv4.n0.c(n6.class))).fa(str, gVar);
        finderLiveEmojiView.setEmojiInfo(iEmojiInfoFa);
        finderLiveEmojiView.requestLayout();
        com.tencent.mm.sdk.platformtools.m2.j(this.f354597i, "[loadEmoji] md5=" + ((EmojiInfo) iEmojiInfoFa).getMd5(), null);
        finderLiveEmojiView.setStatusListener(new t(iEmojiInfoFa, viewFindViewById, this, viewFindViewById2, viewFindViewById3, viewFindViewById4));
    }
}
