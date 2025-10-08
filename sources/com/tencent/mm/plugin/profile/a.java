package com.tencent.mm.plugin.profile;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DeleteProfileMsgEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.c4;
import dl.b4;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* loaded from: classes13.dex */
public final class a extends com.tencent.mm.sdk.event.n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws NumberFormatException {
        Object next;
        Context context;
        DeleteProfileMsgEvent event = (DeleteProfileMsgEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        b4 b4Var = event.f51435g;
        int iO0 = x8.o0(b4Var.f212370a, 0);
        int i16 = b4Var.f212371b;
        ig3.e eVar = ig3.f.f269925e;
        int i17 = b4Var.f212372c;
        eVar.getClass();
        Iterator it = ((ph5.h) ig3.f.f269931n).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((ig3.f) next).f269932d == i17) {
                break;
            }
        }
        ig3.f fVar = (ig3.f) next;
        if (fVar == null) {
            fVar = ig3.f.f269926f;
        }
        int i18 = b4Var.f212373d;
        boolean z16 = b4Var.f212374e;
        boolean z17 = b4Var.f212375f;
        WeakReference weakReferenceK = com.tencent.mm.app.x.k();
        if (weakReferenceK == null || (context = (Activity) weakReferenceK.get()) == null) {
            WeakReference weakReferenceJ = com.tencent.mm.app.x.INSTANCE.j();
            context = weakReferenceJ != null ? (Activity) weakReferenceJ.get() : null;
        }
        if (context == null) {
            context = a3.f181960a;
        }
        m2.j("MicroMsg.DeleteProfileMsgEventListener", "delete profile msg, appMsgId: " + iO0 + ", idx: " + i16 + ", itemStatus: " + fVar + ", infoSize: " + i18 + ", showSuccessToast: " + z16 + ", success: " + z17, null);
        if (z17) {
            kg3.t.f289346a.a(fVar, iO0, i16, Integer.valueOf(i18));
            if (z16) {
                int i19 = c4.f198366n;
                com.tencent.mm.ui.widget.dialog.b4 b4Var2 = new com.tencent.mm.ui.widget.dialog.b4(context);
                b4Var2.f198353c = a3.f181960a.getString(R.string.n9_);
                b4Var2.b(R.raw.check_mark_filled);
                b4Var2.c();
            }
        } else {
            int i26 = c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var3 = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var3.f198353c = a3.f181960a.getString(R.string.n99);
            b4Var3.b(R.raw.icons_filled_info);
            b4Var3.c();
        }
        return false;
    }
}
