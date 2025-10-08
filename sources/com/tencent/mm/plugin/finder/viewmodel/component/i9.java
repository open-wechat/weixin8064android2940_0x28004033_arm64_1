package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;
import com.tencent.mm.autogen.events.FinderSendMsgEvent;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes13.dex */
public final class i9 implements com.tencent.mm.ui.qc {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WXMediaMessage f126628d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f126629e;

    public i9(WXMediaMessage wXMediaMessage, String str) {
        this.f126628d = wXMediaMessage;
        this.f126629e = str;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        Collection collectionI0;
        if (i17 == -1) {
            String stringExtra = intent.getStringExtra("Select_Conv_User");
            kotlin.jvm.internal.o.d(stringExtra);
            List listE = new wk5.t(",").e(stringExtra, 0);
            if (listE.isEmpty()) {
                collectionI0 = ph5.p0.f327427d;
            } else {
                ListIterator listIterator = listE.listIterator(listE.size());
                while (listIterator.hasPrevious()) {
                    if (!(((String) listIterator.previous()).length() == 0)) {
                        collectionI0 = ph5.n0.I0(listE, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                collectionI0 = ph5.p0.f327427d;
            }
            ArrayList<String> arrayListP1 = com.tencent.mm.sdk.platformtools.x8.P1((String[]) collectionI0.toArray(new String[0]));
            kotlin.jvm.internal.o.d(arrayListP1);
            for (String str : arrayListP1) {
                FinderSendMsgEvent finderSendMsgEvent = new FinderSendMsgEvent();
                dl.ad adVar = finderSendMsgEvent.f51667g;
                adVar.f212300a = this.f126628d;
                adVar.f212301b = str;
                adVar.f212302c = 4;
                adVar.f212303d = this.f126629e;
                finderSendMsgEvent.e();
            }
        }
    }
}
