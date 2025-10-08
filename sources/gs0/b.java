package gs0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.m3;
import di5.l;

/* loaded from: classes3.dex */
public final class b implements m3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f255577a;

    public b(l lVar) {
        this.f255577a = lVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m3
    public final void dismiss() {
        m2.j("MaasPermissionCheckHelp", "requestPermission cancel", null);
        this.f255577a.invoke(Boolean.TRUE);
    }
}
