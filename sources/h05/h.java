package h05;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.contact.address.BaseAddressUIFragment;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.t3;

/* loaded from: classes9.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public int f257306d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f257307e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseAddressUIFragment f257308f;

    public h(BaseAddressUIFragment baseAddressUIFragment, View view) {
        this.f257308f = baseAddressUIFragment;
        this.f257307e = view;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException, ClassNotFoundException {
        BaseAddressUIFragment baseAddressUIFragment = this.f257308f;
        if (baseAddressUIFragment.getView() == null) {
            return;
        }
        int iA = nk.a(baseAddressUIFragment.getContext());
        int i16 = nk.i(baseAddressUIFragment.getContext(), -1);
        if (i16 <= 0) {
            if (this.f257306d < 2) {
                m2.j(baseAddressUIFragment.X(), "[trySetParentViewPadding] try getStatusHeight again!", null);
                baseAddressUIFragment.getView().post(this);
            } else {
                m2.e(baseAddressUIFragment.X(), "[trySetParentViewPadding] try getStatusHeight finally!", null);
            }
            this.f257306d++;
        } else {
            int i17 = BaseAddressUIFragment.f193664n;
            int iY = baseAddressUIFragment.Y();
            if (iY != baseAddressUIFragment.getView().getPaddingTop()) {
                m2.j(baseAddressUIFragment.X(), "[trySetParentViewPadding] now:%s old:%s", Integer.valueOf(iY), Integer.valueOf(baseAddressUIFragment.getView().getPaddingTop()));
                if (t3.f196665a.a(baseAddressUIFragment.thisActivity())) {
                    baseAddressUIFragment.getView().setPadding(0, iY, 0, 0);
                } else {
                    baseAddressUIFragment.getView().setPadding(0, iY, 0, this.f257307e.getHeight());
                }
            } else {
                m2.j(baseAddressUIFragment.X(), "[trySetParentViewPadding] has try more once! it's right! actionBarHeight:%s actionBarHeight:%s", Integer.valueOf(i16), Integer.valueOf(iA));
            }
        }
        m2.j(baseAddressUIFragment.X(), "[trySetParentViewPadding] tryCount:%s actionBarHeight:%s actionBarHeight:%s", Integer.valueOf(this.f257306d), Integer.valueOf(i16), Integer.valueOf(iA));
    }
}
