package at;

import android.view.MenuItem;
import com.tencent.mm.feature.appmsg.ui.RecordDetailUI;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordDetailUI f9015d;

    public a(RecordDetailUI recordDetailUI) {
        this.f9015d = recordDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        o.g(it, "it");
        this.f9015d.finish();
        return true;
    }
}
