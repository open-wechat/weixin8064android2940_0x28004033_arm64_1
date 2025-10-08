package pp4;

import com.tencent.mm.pluginsdk.permission.AbsRequestFloatWindowPermissionDialog;
import com.tencent.mm.pluginsdk.permission.RequestFloatWindowPermissionDialog;

/* loaded from: classes13.dex */
public class f0 implements a {

    /* renamed from: a */
    public a f329715a;

    public f0(a aVar) {
        this.f329715a = aVar;
    }

    @Override // pp4.a
    public void a(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        RequestFloatWindowPermissionDialog.F6(absRequestFloatWindowPermissionDialog);
        a aVar = this.f329715a;
        if (aVar != null) {
            aVar.a(absRequestFloatWindowPermissionDialog);
        }
    }

    @Override // pp4.a
    public void b(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        RequestFloatWindowPermissionDialog.F6(absRequestFloatWindowPermissionDialog);
        a aVar = this.f329715a;
        if (aVar != null) {
            aVar.b(absRequestFloatWindowPermissionDialog);
        }
    }

    @Override // pp4.a
    public void c(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        RequestFloatWindowPermissionDialog.F6(absRequestFloatWindowPermissionDialog);
        a aVar = this.f329715a;
        if (aVar != null) {
            aVar.c(absRequestFloatWindowPermissionDialog);
        }
    }

    public void d() {
        this.f329715a = null;
        RequestFloatWindowPermissionDialog.f179228m.clear();
        RequestFloatWindowPermissionDialog.f179226h = null;
    }
}
