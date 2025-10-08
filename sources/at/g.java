package at;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.feature.appmsg.ui.RecordDetailUI;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.widget.dialog.i1;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class g implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordDetailUI f9029d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i8 f9030e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f9031f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ rs.f f9032g;

    public g(RecordDetailUI recordDetailUI, i8 i8Var, boolean z16, rs.f fVar) {
        this.f9029d = recordDetailUI;
        this.f9030e = i8Var;
        this.f9031f = z16;
        this.f9032g = fVar;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        o.g(it, "it");
        RecordDetailUI recordDetailUI = this.f9029d;
        i1 i1Var = new i1((Context) recordDetailUI.getContext(), 1, false);
        boolean z16 = this.f9031f;
        i8 i8Var = this.f9030e;
        i1Var.f198461i = new d(i8Var, z16, recordDetailUI);
        i1Var.f198469q = new f(recordDetailUI, i8Var, this.f9032g);
        i1Var.u();
        return true;
    }
}
