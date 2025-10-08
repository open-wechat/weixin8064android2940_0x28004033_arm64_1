package c75;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class j1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerAdapter f20389d;

    public j1(WxRecyclerAdapter wxRecyclerAdapter) {
        this.f20389d = wxRecyclerAdapter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("onPause visibleExposeMap.size:");
        WxRecyclerAdapter wxRecyclerAdapter = this.f20389d;
        sb6.append(wxRecyclerAdapter.D.size());
        sb6.append(" sessionExposeMap.size:");
        sb6.append(wxRecyclerAdapter.C.size());
        m2.j("RecyclerViewAdapterEx", sb6.toString(), null);
        wxRecyclerAdapter.D.clear();
        wxRecyclerAdapter.C.clear();
    }
}
