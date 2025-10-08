package com.tencent.mm.plugin.scanner.ui;

import android.os.Bundle;
import com.tencent.mm.autogen.events.ScanPassportResultEvent;
import dl.ws;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class m1 implements com.tencent.mm.plugin.scanner.view.u {

    /* renamed from: a */
    public final /* synthetic */ ScanPassportUI f150252a;

    public m1(ScanPassportUI scanPassportUI) {
        this.f150252a = scanPassportUI;
    }

    public void a(long j16, Bundle bundle) {
        if (bundle != null && bundle.containsKey("param_card_bitmap")) {
            Serializable serializable = bundle.getSerializable("param_card_bitmap");
            ArrayList arrayList = serializable instanceof ArrayList ? (ArrayList) serializable : null;
            if (arrayList != null) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(com.tencent.mm.sdk.platformtools.x.C((byte[]) it.next()));
                }
                ScanPassportResultEvent scanPassportResultEvent = new ScanPassportResultEvent();
                ws wsVar = scanPassportResultEvent.f52079g;
                wsVar.f214495a = 1;
                wsVar.f214497c = arrayList2;
                scanPassportResultEvent.e();
                this.f150252a.finish();
            }
        }
    }
}
