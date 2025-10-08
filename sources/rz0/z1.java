package rz0;

import android.widget.AbsListView;
import com.tencent.mm.plugin.account.friend.model.RecoverFriendPresenter;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class z1 implements AbsListView.OnScrollListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecoverFriendPresenter f351062d;

    public z1(RecoverFriendPresenter recoverFriendPresenter) {
        this.f351062d = recoverFriendPresenter;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i18));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/friend/model/RecoverFriendPresenter$1", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        if (i18 > 0 && i16 + i17 == i18) {
            m2.j("MicroMsg.RecoverFriendPresenter", "scroll to the end", null);
            this.f351062d.f();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/account/friend/model/RecoverFriendPresenter$1", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/friend/model/RecoverFriendPresenter$1", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/account/friend/model/RecoverFriendPresenter$1", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
