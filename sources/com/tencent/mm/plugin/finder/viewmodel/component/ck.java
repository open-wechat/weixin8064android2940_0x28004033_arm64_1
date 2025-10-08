package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class ck implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fl f125987d;

    public ck(fl flVar) {
        this.f125987d = flVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        View viewFindViewById;
        fl flVar = this.f125987d;
        int color = flVar.getResources().getColor(R.color.f36076tz);
        AppCompatActivity activity = flVar.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        Iterator it = ((FinderHomeUIC) d05.z.f207384a.a(activity).a(FinderHomeUIC.class)).getFragments().iterator();
        while (it.hasNext()) {
            View view = ((FinderHomeTabFragment) it.next()).getView();
            if (view != null && (viewFindViewById = view.findViewById(R.id.mcf)) != null) {
                viewFindViewById.setBackgroundColor(color);
            }
        }
    }
}
