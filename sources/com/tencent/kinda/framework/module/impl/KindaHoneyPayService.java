package com.tencent.kinda.framework.module.impl;

import android.app.Activity;
import android.content.Intent;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.KindaContext;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.KHoneyPayService;
import com.tencent.kinda.gen.UseCaseCallback;
import com.tencent.kinda.gen.VoidStringCallback;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.contact.h5;
import com.tencent.mm.ui.v9;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dy2.h;
import gl.d4;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mq4.p;
import nt0.w1;
import oq4.l;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007\u00a2\u0006\u0004\b\u0012\u0010\u0013J&\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016J\u001a\u0010\u000b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016J\u001c\u0010\u000f\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u0010\u001a\u00020\u0006H\u0016J\b\u0010\u0011\u001a\u00020\u0006H\u0016\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/kinda/framework/module/impl/KindaHoneyPayService;", "Lcom/tencent/kinda/gen/KHoneyPayService;", "", "payMsgId", "msgContent", d4.COL_USERNAME, "Loh5/f0;", "updateBubbleMsg", "", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "bindSerial", "handleOfflineThings", FFmpegMetadataRetriever.METADATA_KEY_TITLE, "Lcom/tencent/kinda/gen/VoidStringCallback;", "resultCallback", "selectSingeContactImpl", "stopSelectSingleContact", "jumpToBankcardList", "<init>", "()V", "Companion", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class KindaHoneyPayService implements KHoneyPayService {
    public static final int REQUEST_SELECT_CONTACT = 101;

    @Override // com.tencent.kinda.gen.KHoneyPayService
    public void handleOfflineThings(int i16, String str) {
        h.e(i16, str);
    }

    @Override // com.tencent.kinda.gen.KHoneyPayService
    public void jumpToBankcardList() {
        m2.j("MicroMsg.KindaHoneyPayService", "isKindaBankCardManagerEnable", null);
        ((p) n0.c(p.class)).startUseCase("bankCard", ITransmitKvData.create(), new UseCaseCallback() { // from class: com.tencent.kinda.framework.module.impl.KindaHoneyPayService.jumpToBankcardList.1
            @Override // com.tencent.kinda.gen.UseCaseCallback
            public final void call(ITransmitKvData iTransmitKvData) {
            }
        });
    }

    @Override // com.tencent.kinda.gen.KHoneyPayService
    public void selectSingeContactImpl(String str, final VoidStringCallback voidStringCallback) {
        Intent intent = new Intent();
        intent.putExtra("list_attr", h5.g(16, 1, 2, 4, 16384));
        intent.putExtra("block_contact", w1.s());
        intent.putExtra("titile", str);
        Activity topOrUIPageFragmentActivity = KindaContext.getTopOrUIPageFragmentActivity();
        o.e(topOrUIPageFragmentActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) topOrUIPageFragmentActivity).mmSetOnActivityResultCallback(new v9() { // from class: com.tencent.kinda.framework.module.impl.KindaHoneyPayService.selectSingeContactImpl.1
            @Override // com.tencent.mm.ui.qc
            public final void mmOnActivityResult(int i16, int i17, Intent intent2) {
                if (i16 == 101 && i17 == -1) {
                    String stringExtra = intent2.getStringExtra("Select_Conv_User");
                    VoidStringCallback voidStringCallback2 = voidStringCallback;
                    if (voidStringCallback2 != null) {
                        voidStringCallback2.call(stringExtra);
                    }
                }
            }
        });
        l.v(topOrUIPageFragmentActivity, ".ui.contact.SelectContactUI", intent, 101);
    }

    @Override // com.tencent.kinda.gen.KHoneyPayService
    public void stopSelectSingleContact() {
    }

    @Override // com.tencent.kinda.gen.KHoneyPayService
    public void updateBubbleMsg(String str, String str2, String str3) {
        h.k(str, str2, str3, null);
    }
}
