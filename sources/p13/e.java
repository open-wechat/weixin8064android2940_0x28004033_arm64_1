package p13;

import android.widget.AbsListView;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.detail.WxaLuckyMoneyDetailUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class e implements AbsListView.OnScrollListener {

    /* renamed from: d, reason: collision with root package name */
    public boolean f323681d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f323682e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WxaLuckyMoneyDetailUI f323683f;

    public e(WxaLuckyMoneyDetailUI wxaLuckyMoneyDetailUI) {
        this.f323683f = wxaLuckyMoneyDetailUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0055  */
    @Override // android.widget.AbsListView.OnScrollListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onScroll(android.widget.AbsListView r7, int r8, int r9, int r10) throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            java.lang.String r0 = "com/tencent/mm/plugin/luckymoney/appbrand/ui/detail/WxaLuckyMoneyDetailUI$1"
            java.lang.String r1 = "android/widget/AbsListView$OnScrollListener"
            java.lang.String r2 = "onScroll"
            java.lang.String r3 = "(Landroid/widget/AbsListView;III)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r7)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r8)
            r4.add(r5)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r4.add(r9)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r10)
            r4.add(r9)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r6
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            java.lang.String r9 = "(Landroid/widget/AbsListView;III)V"
            java.lang.String r0 = "onScroll"
            java.lang.String r1 = "android/widget/AbsListView$OnScrollListener"
            java.lang.String r2 = "com/tencent/mm/plugin/luckymoney/appbrand/ui/detail/WxaLuckyMoneyDetailUI$1"
            if (r10 == 0) goto L9b
            boolean r10 = r6.f323681d
            if (r10 != 0) goto L3f
            goto L9b
        L3f:
            if (r8 <= 0) goto L42
            goto L55
        L42:
            android.view.View r7 = r7.getChildAt(r8)
            r8 = 0
            if (r7 == 0) goto L50
            int r7 = r7.getTop()
            int r7 = 0 - r7
            goto L51
        L50:
            r7 = r8
        L51:
            r10 = 100
            if (r7 <= r10) goto L56
        L55:
            r8 = 1
        L56:
            boolean r7 = r6.f323682e
            if (r7 == r8) goto L97
            com.tencent.mm.plugin.luckymoney.appbrand.ui.detail.WxaLuckyMoneyDetailUI r7 = r6.f323683f
            if (r8 == 0) goto L7f
            android.content.res.Resources r10 = r7.getResources()
            r3 = 2131234731(0x7f080fab, float:1.8085636E38)
            android.graphics.drawable.Drawable r10 = r10.getDrawable(r3)
            int r3 = com.tencent.mm.plugin.luckymoney.appbrand.ui.detail.WxaLuckyMoneyDetailUI.B
            o13.c r7 = r7.f136335e
            com.tencent.mm.ui.MMActivity r3 = r7.f138417a
            androidx.appcompat.app.b r3 = r3.getSupportActionBar()
            if (r3 == 0) goto L95
            com.tencent.mm.ui.MMActivity r7 = r7.f138417a
            androidx.appcompat.app.b r7 = r7.getSupportActionBar()
            r7.w(r10)
            goto L95
        L7f:
            int r10 = com.tencent.mm.plugin.luckymoney.appbrand.ui.detail.WxaLuckyMoneyDetailUI.B
            o13.c r7 = r7.f136335e
            com.tencent.mm.ui.MMActivity r10 = r7.f138417a
            androidx.appcompat.app.b r10 = r10.getSupportActionBar()
            if (r10 == 0) goto L95
            com.tencent.mm.ui.MMActivity r7 = r7.f138417a
            androidx.appcompat.app.b r7 = r7.getSupportActionBar()
            r10 = 0
            r7.w(r10)
        L95:
            r6.f323682e = r8
        L97:
            ie0.a.h(r6, r2, r1, r0, r9)
            return
        L9b:
            ie0.a.h(r6, r2, r1, r0, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p13.e.onScroll(android.widget.AbsListView, int, int, int):void");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/appbrand/ui/detail/WxaLuckyMoneyDetailUI$1", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        if (absListView.getCount() == 0) {
            ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/appbrand/ui/detail/WxaLuckyMoneyDetailUI$1", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
            return;
        }
        if (i16 == 0) {
            if (absListView.getLastVisiblePosition() == absListView.getCount() - 1) {
                a aVar = this.f323683f.f136348i;
                int count = absListView.getCount();
                i iVar = (i) aVar;
                if (iVar.f323688a == null) {
                    m2.j("MicroMsg.WxaLuckyMoneyLogicDetail", "loadNextPage ui == null", null);
                } else {
                    LinkedList linkedList = (LinkedList) iVar.f323693f;
                    if (count < linkedList.size()) {
                        m2.j("MicroMsg.WxaLuckyMoneyLogicDetail", "loadNextPage. offset = [%d], list.size() = [%d], skip load", Integer.valueOf(count), Integer.valueOf(linkedList.size()));
                    } else if (iVar.f323692e) {
                        m2.j("MicroMsg.WxaLuckyMoneyLogicDetail", "loadNextPage failed. is loading now...", null);
                    } else if (iVar.f323691d == 0) {
                        m2.j("MicroMsg.WxaLuckyMoneyLogicDetail", "loadNextPage failed. do not has more...", null);
                    } else {
                        m2.j("MicroMsg.WxaLuckyMoneyLogicDetail", "loadNextPage load", null);
                        iVar.f323692e = true;
                        iVar.b(count);
                    }
                }
            }
            this.f323681d = false;
        } else if (i16 == 1) {
            this.f323681d = true;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/appbrand/ui/detail/WxaLuckyMoneyDetailUI$1", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
