package com.tencent.mm.plugin.ringtone.uic;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes9.dex */
public final class c3 extends UIComponent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final void B3(cm3.i desc, String username) {
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(username, "username");
        dm3.a.c(4L, ah0.v.t(desc.f25290o), 2, username, false, false, 48, null);
    }

    public final void C3(cm3.i desc, String str, boolean z16) {
        int i16;
        String strValueOf;
        kotlin.jvm.internal.o.g(desc, "desc");
        long j16 = desc.f25290o;
        if (j16 != 0) {
            i16 = 2;
        } else if (desc.f25292q == 0) {
            return;
        } else {
            i16 = 1;
        }
        if (i16 == 1) {
            strValueOf = String.valueOf(desc.f25292q);
        } else if (i16 != 2) {
            return;
        } else {
            strValueOf = ah0.v.t(j16);
        }
        dm3.a.b(2L, strValueOf, i16, str, desc.f25289n, z16);
    }

    public final void D3(cm3.i desc, String str, boolean z16) {
        String strT;
        int i16;
        kotlin.jvm.internal.o.g(desc, "desc");
        int i17 = desc.f25292q;
        if (i17 != 0) {
            strT = String.valueOf(i17);
            i16 = 1;
        } else {
            long j16 = desc.f25290o;
            if (j16 != 0) {
                strT = ah0.v.t(j16);
                i16 = 2;
            } else {
                strT = "0";
                i16 = 3;
            }
        }
        dm3.a.c(1L, strT, i16, str, false, z16, 16, null);
    }

    public final void E3(cm3.i iVar, String str, boolean z16) {
        int i16;
        String strValueOf;
        if (iVar == null) {
            return;
        }
        long j16 = iVar.f25290o;
        if (j16 != 0) {
            i16 = 2;
        } else if (iVar.f25292q == 0) {
            return;
        } else {
            i16 = 1;
        }
        if (i16 == 1) {
            strValueOf = String.valueOf(iVar.f25292q);
        } else if (i16 != 2) {
            return;
        } else {
            strValueOf = ah0.v.t(j16);
        }
        dm3.a.b(3L, strValueOf, i16, str, iVar.f25289n, z16);
    }
}
