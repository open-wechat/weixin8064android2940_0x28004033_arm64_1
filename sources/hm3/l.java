package hm3;

import android.view.MenuItem;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.ringtone.ui.RingtoneSelectUI;
import pp2.f5;

/* loaded from: classes.dex */
public final class l implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ RingtoneSelectUI f263369d;

    public l(RingtoneSelectUI ringtoneSelectUI) {
        this.f263369d = ringtoneSelectUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        ((f5) n0.c(f5.class)).getClass();
        RingtoneSelectUI context = this.f263369d;
        kotlin.jvm.internal.o.g(context, "context");
        bv4.m mVarC = n0.c(j0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        j0.Oe((j0) mVarC, context, null, 2, null);
        return true;
    }
}
