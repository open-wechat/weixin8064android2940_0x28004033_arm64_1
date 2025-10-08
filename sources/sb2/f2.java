package sb2;

import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.thumbplayer.utils.TPGlobalEventNofication;
import java.util.ArrayList;
import java.util.Collections;
import qb2.fd;

/* loaded from: classes3.dex */
public final class f2 extends r62.h {

    /* renamed from: i */
    public final String f354487i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(r62.a commentItemDependency) {
        super(commentItemDependency);
        kotlin.jvm.internal.o.g(commentItemDependency, "commentItemDependency");
        this.f354487i = "https://channels.weixin.qq.com/platform/live/liveBuild";
    }

    @Override // r62.h
    public di5.l b(fd msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        return new d2(this);
    }

    @Override // r62.h
    public void c(Context context, od2.b2 holder, fd msg, int i16) throws Exception {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(msg, "msg");
        super.c(context, holder, msg, i16);
        String strJ = msg.j();
        MMNeat7extView mMNeat7extView = holder.f318002e;
        mMNeat7extView.b(strJ);
        String string = context.getString(R.string.m6z);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = context.getString(R.string.m6y, string);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        SpannableString spannableString = new SpannableString(string2);
        int I = wk5.n0.I(string2, string, 0, false, 6, null);
        if (I >= 0 && string.length() + I <= string2.length()) {
            spannableString.setSpan(new e2(context, this), I, string.length() + I, 33);
        }
        mMNeat7extView.b(spannableString);
        View view = holder.f318004g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemShopMsgAnchorTips", "fillItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemShopMsgAnchorTips", "fillItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        holder.f318003f.setBackground(context.getResources().getDrawable(R.drawable.cu_));
    }

    @Override // r62.h
    public int m() {
        return TPGlobalEventNofication.EVENT_ID_UPC_CHANGED;
    }
}
