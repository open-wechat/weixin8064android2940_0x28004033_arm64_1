package fu4;

import com.tencent.mm.sensitive.ui.PermissionDialogUI;
import oh5.f0;

/* loaded from: classes.dex */
public final class a extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ PermissionDialogUI f233657d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(PermissionDialogUI permissionDialogUI) {
        super(1);
        this.f233657d = permissionDialogUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        this.f233657d.finish();
        di5.l lVar = PermissionDialogUI.f182708e;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(zBooleanValue));
        }
        PermissionDialogUI.f182708e = null;
        return f0.f319900a;
    }
}
