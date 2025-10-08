package c75;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public final class d1 implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerAdapter f20332d;

    public d1(WxRecyclerAdapter wxRecyclerAdapter) {
        this.f20332d = wxRecyclerAdapter;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) throws Resources.NotFoundException {
        String resourceEntryName;
        kotlin.jvm.internal.o.g(view, "view");
        WxRecyclerAdapter wxRecyclerAdapter = this.f20332d;
        if (wxRecyclerAdapter.f200366w) {
            StringBuilder sb6 = new StringBuilder("rvnotify-test-onViewAttachedToWindow-detachedFromWindow, id:");
            d dVar = d.f20330a;
            try {
                resourceEntryName = a3.f181960a.getResources().getResourceEntryName(view.getId());
                kotlin.jvm.internal.o.d(resourceEntryName);
            } catch (Exception unused) {
                resourceEntryName = "";
            }
            sb6.append(resourceEntryName);
            sb6.append(", parent:");
            sb6.append(dVar.a(view));
            sb6.append(", root:");
            sb6.append(dVar.b(view));
            m2.o("RecyclerViewAdapterEx", sb6.toString(), new Object[0]);
            wxRecyclerAdapter.notifyDataSetChanged();
            wxRecyclerAdapter.f200366w = false;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        StringBuilder sb6 = new StringBuilder("rvnotify-test-onViewDetachedFromWindow, clear scopeSet:");
        WxRecyclerAdapter wxRecyclerAdapter = this.f20332d;
        sb6.append(wxRecyclerAdapter.f200365v.size());
        m2.j("RecyclerViewAdapterEx", sb6.toString(), null);
        if (wxRecyclerAdapter.f200365v.size() > 0) {
            wxRecyclerAdapter.f200366w = true;
        }
        Iterator it = wxRecyclerAdapter.f200365v.entrySet().iterator();
        while (it.hasNext()) {
            kotlinx.coroutines.y0.e((kotlinx.coroutines.x0) ((Map.Entry) it.next()).getKey(), null, 1, null);
        }
        wxRecyclerAdapter.f200365v.clear();
    }
}
