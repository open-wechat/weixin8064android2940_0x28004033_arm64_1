package nd2;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.live.viewmodel.l3;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class q implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f310215d;

    public q(v vVar) {
        this.f310215d = vVar;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) throws JSONException {
        kotlin.jvm.internal.o.g(it, "it");
        v vVar = this.f310215d;
        new l3(vVar.f310242a, v.b(vVar), null, 4, null).u();
        return true;
    }
}
