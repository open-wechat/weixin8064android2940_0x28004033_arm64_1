package pb3;

import com.tencent.mm.plugin.mvvmlist.MMSearchLiveList;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class e implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMSearchLiveList f326409d;

    public e(MMSearchLiveList mMSearchLiveList) {
        this.f326409d = mMSearchLiveList;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        ArrayList arrayList = ((qb3.d) obj).f335204c;
        MMSearchLiveList mMSearchLiveList = this.f326409d;
        MvvmList.v(mMSearchLiveList, arrayList, false, 2, null);
        mMSearchLiveList.B = null;
        return oh5.f0.f319900a;
    }
}
