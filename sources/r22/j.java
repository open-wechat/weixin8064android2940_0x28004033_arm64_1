package r22;

import android.view.MenuItem;
import com.tencent.mm.protocal.protobuf.FinderContact;
import tw4.t4;

/* loaded from: classes2.dex */
public final class j implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f341528d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderContact f341529e;

    public j(t tVar, FinderContact finderContact) {
        this.f341528d = tVar;
        this.f341529e = finderContact;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 10001) {
            t tVar = this.f341528d;
            tVar.L3(this.f341529e, false);
            tVar.f341547i = null;
        }
    }
}
