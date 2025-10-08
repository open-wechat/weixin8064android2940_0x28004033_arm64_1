package com.tencent.mm.plugin.luckymoney.ui;

import android.app.Dialog;
import android.content.Intent;
import android.content.res.Resources;
import com.tencent.mm.R;
import java.io.IOException;
import wq4.b50;
import wq4.em3;

/* loaded from: classes10.dex */
public class zk implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f139111a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyPickEnvelopeUI f139112b;

    public zk(LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI, String str) {
        this.f139112b = luckyMoneyPickEnvelopeUI;
        this.f139111a = str;
    }

    @Override // a65.a
    public Object call(Object obj) throws Resources.NotFoundException {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "do confirm errType: %s, errCode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI = this.f139112b;
        Dialog dialog = luckyMoneyPickEnvelopeUI.C;
        if (dialog != null) {
            dialog.dismiss();
        }
        if (fVar.f66520a != 0 || fVar.f66521b != 0) {
            com.tencent.mm.wallet_core.ui.r1.M(luckyMoneyPickEnvelopeUI.getContext(), fVar.f66522c);
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "retcode: %s", Integer.valueOf(((b50) fVar.f66523d).f395312d));
        com.tencent.mm.protobuf.f fVar2 = fVar.f66523d;
        if (fVar2 == null || ((b50) fVar2).f395312d != 0) {
            if (fVar2 == null || com.tencent.mm.sdk.platformtools.x8.K0(((b50) fVar2).f395313e)) {
                return null;
            }
            com.tencent.mm.wallet_core.ui.r1.O(luckyMoneyPickEnvelopeUI.getContext(), ((b50) fVar.f66523d).f395313e);
            return null;
        }
        Intent intent = new Intent();
        em3 em3VarL6 = LuckyMoneyPickEnvelopeUI.L6(luckyMoneyPickEnvelopeUI, this.f139111a);
        if (em3VarL6 != null) {
            try {
                intent.putExtra("key_envelope_source", em3VarL6.toByteArray());
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LuckyMoneyPickEnvelopeUI", e16, "", new Object[0]);
            }
        }
        luckyMoneyPickEnvelopeUI.setResult(-1, intent);
        if (com.tencent.mm.sdk.platformtools.x8.K0(luckyMoneyPickEnvelopeUI.M)) {
            luckyMoneyPickEnvelopeUI.finish();
            return null;
        }
        com.tencent.mm.ui.widget.snackbar.j.a(luckyMoneyPickEnvelopeUI.getContext(), luckyMoneyPickEnvelopeUI.findViewById(R.id.jlt), luckyMoneyPickEnvelopeUI.getContext().getString(R.string.gk_), new yk(this));
        return null;
    }
}
