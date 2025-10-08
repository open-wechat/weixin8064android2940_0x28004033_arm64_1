package sb2;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import qb2.fd;
import qb2.n4;
import wq4.th1;
import wq4.xa1;

/* loaded from: classes3.dex */
public class o1 extends r62.h {

    /* renamed from: i, reason: collision with root package name */
    public final r62.a f354549i;

    /* renamed from: j, reason: collision with root package name */
    public final oh5.g f354550j;

    /* renamed from: k, reason: collision with root package name */
    public final String f354551k;

    /* renamed from: l, reason: collision with root package name */
    public final oh5.g f354552l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(r62.a liveBuContext) {
        super(liveBuContext);
        kotlin.jvm.internal.o.g(liveBuContext, "liveBuContext");
        this.f354549i = liveBuContext;
        this.f354550j = oh5.h.a(k1.f354508d);
        this.f354551k = "(.*?)<_wc_custom_img_.+?src\\s*=\\s*[\"|']\\s*(.+?)\\s*[\"|']\\s*.*?/>(.*?)";
        this.f354552l = oh5.h.a(new n1(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x013b  */
    @Override // r62.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(android.content.Context r25, od2.b2 r26, qb2.fd r27, int r28) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 711
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sb2.o1.c(android.content.Context, od2.b2, qb2.fd, int):void");
    }

    @Override // r62.h
    public fd d(xa1 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        return new n4(msg);
    }

    @Override // r62.h
    public int m() {
        return 20074;
    }

    @Override // r62.h
    public void o(Context context, od2.b2 holder, fd msg, int i16, List payloads) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(payloads, "payloads");
    }

    public final void p(Context context, od2.b2 b2Var, fd fdVar, boolean z16) throws Exception {
        View view = b2Var.itemView;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemNotify", "specialBindNotifyMsg", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemNotify", "specialBindNotifyMsg", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        th1 th1VarP = fdVar.p();
        LinkedList list = th1VarP != null ? th1VarP.getList(11) : null;
        StringBuilder sb6 = new StringBuilder("badgeInfo size = ");
        sb6.append(list != null ? list.size() : 0);
        com.tencent.mm.sdk.platformtools.m2.j("CommentItemNotify", sb6.toString(), null);
        ((i2) ((oh5.n) this.f354552l).getValue()).q(fdVar, context, b2Var, fdVar.j(), z16 ? list : null);
    }
}
