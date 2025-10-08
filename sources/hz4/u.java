package hz4;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.k8;
import com.tencent.mm.ui.chatting.BaseChattingUIFragment;
import com.tencent.mm.ui.chatting.component.w3;
import com.tencent.mm.ui.chatting.view.MMChattingListView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import nt0.n8;

/* loaded from: classes7.dex */
public final class u extends e {

    /* renamed from: h, reason: collision with root package name */
    public final String f265953h;

    /* renamed from: i, reason: collision with root package name */
    public final String f265954i;

    /* renamed from: j, reason: collision with root package name */
    public int f265955j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(nx4.c chattingContext, hy4.q loader) {
        super(chattingContext, loader);
        kotlin.jvm.internal.o.g(chattingContext, "chattingContext");
        kotlin.jvm.internal.o.g(loader, "loader");
        BaseChattingUIFragment baseChattingUIFragment = chattingContext.f315264l;
        String stringExtra = baseChattingUIFragment.getStringExtra("key_template_msg_username");
        kotlin.jvm.internal.o.f(stringExtra, "getStringExtra(...)");
        this.f265953h = stringExtra;
        String stringExtra2 = baseChattingUIFragment.getStringExtra("key_template_msg_id");
        kotlin.jvm.internal.o.f(stringExtra2, "getStringExtra(...)");
        this.f265954i = stringExtra2;
    }

    @Override // hz4.e, hy4.j
    public void c(MMChattingListView mMChattingListView, hy4.p result) {
        boolean z16;
        kotlin.jvm.internal.o.g(result, "result");
        super.c(mMChattingListView, result);
        List list = result.f265748e;
        int size = ((LinkedList) result.f265746c).size();
        int i16 = result.f265749f;
        this.f265955j += size;
        boolean zIsEmpty = list.isEmpty();
        nx4.c cVar = this.f265891b;
        w3.d(cVar.f315264l, R.id.f43722qh1);
        View viewC = cVar.c(R.id.qeo);
        if (viewC == null) {
            z16 = false;
        } else {
            int i17 = zIsEmpty ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            Collections.reverse(arrayList);
            z16 = false;
            ie0.a.d(viewC, arrayList.toArray(), "com/tencent/mm/ui/chatting/source/presenter/ChattingTemplateMsgPresenter", "onEmptyViewShow", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewC.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewC, "com/tencent/mm/ui/chatting/source/presenter/ChattingTemplateMsgPresenter", "onEmptyViewShow", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (list.isEmpty()) {
            w3.d(cVar.f315264l, R.id.f43722qh1);
        }
        if (this.f265955j >= 10 || this.f265893d >= i16) {
            mMChattingListView.setIsTopShowAll(true);
        } else {
            a(hy4.m.ACTION_MORE_PAGE, z16, null);
        }
        if (result.f265745b == hy4.m.ACTION_ENTER) {
            cVar.J(z16);
        }
        mMChattingListView.setIsBottomShowAll(true);
    }

    @Override // hz4.e
    public fz4.n d(hy4.m mVar, Bundle bundle, hy4.p pVar) {
        k8 k8Var = (k8) n8.b().v();
        String str = this.f265953h;
        int iX8 = k8Var.X8(str, 318767153);
        int i16 = mVar == null ? -1 : t.f265952a[mVar.ordinal()];
        String str2 = this.f265954i;
        if (i16 == 1 || i16 == 2) {
            return new fz4.j(str, 10, iX8, str2);
        }
        if (i16 == 3) {
            return null;
        }
        if (i16 == 4) {
            return new fz4.j(str, this.f265955j + 10, iX8, str2);
        }
        m2.s("MicroMsg.ChattingTemplateMsgPresenter", "illegal action type.", null);
        return null;
    }
}
