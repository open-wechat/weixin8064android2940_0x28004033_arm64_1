package fu4;

import com.tencent.mm.sensitive.ui.SysPermissionDialogUI;
import java.util.ArrayList;
import java.util.Iterator;
import oh5.f0;
import yt4.h0;

/* loaded from: classes8.dex */
public final class u extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ SysPermissionDialogUI f233733d;

    /* renamed from: e */
    public final /* synthetic */ String[] f233734e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(SysPermissionDialogUI sysPermissionDialogUI, String[] strArr) {
        super(1);
        this.f233733d = sysPermissionDialogUI;
        this.f233734e = strArr;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String[] strArr = this.f233734e;
        SysPermissionDialogUI sysPermissionDialogUI = this.f233733d;
        if (zBooleanValue) {
            sysPermissionDialogUI.getIntent().putExtra("IS_FROM_DELEGATE", true);
            ArrayList arrayList = sysPermissionDialogUI.f182711f;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    eu4.h.b(eu4.h.f224079a, 151L, Long.valueOf(((h0) it.next()).f439633e), null, null, 12, null);
                }
            }
            s3.h.d(sysPermissionDialogUI, strArr, sysPermissionDialogUI.f182713h);
        } else {
            int length = strArr.length;
            int[] iArr = new int[length];
            for (int i16 = 0; i16 < length; i16++) {
                iArr[i16] = -1;
            }
            di5.q qVar = SysPermissionDialogUI.f182709i;
            if (qVar != null) {
                qVar.invoke(Integer.valueOf(sysPermissionDialogUI.f182713h), strArr, iArr);
            }
            di5.q qVar2 = SysPermissionDialogUI.f182709i;
            if ((qVar2 != null ? qVar2.hashCode() : 0) == sysPermissionDialogUI.f182710e) {
                SysPermissionDialogUI.f182709i = null;
            }
            sysPermissionDialogUI.finish();
        }
        return f0.f319900a;
    }
}
