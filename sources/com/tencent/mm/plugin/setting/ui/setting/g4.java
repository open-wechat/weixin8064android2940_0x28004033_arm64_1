package com.tencent.mm.plugin.setting.ui.setting;

import android.os.FileObserver;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes6.dex */
public class g4 extends FileObserver {

    /* renamed from: a */
    public final MMActivity f151594a;

    /* renamed from: b */
    public String f151595b;

    /* renamed from: c */
    public final /* synthetic */ SelfQRCodeUI f151596c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g4(SelfQRCodeUI selfQRCodeUI, MMActivity mMActivity) {
        super(SelfQRCodeUI.D, 8);
        this.f151596c = selfQRCodeUI;
        this.f151594a = mMActivity;
    }

    @Override // android.os.FileObserver
    public void onEvent(int i16, String str) {
        if (str == null || i16 != 8) {
            return;
        }
        String str2 = this.f151595b;
        if (str2 == null || !str.equalsIgnoreCase(str2)) {
            this.f151595b = str;
            com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(SelfQRCodeUI.D + str);
            SelfQRCodeUI selfQRCodeUI = this.f151596c;
            com.tencent.mm.sdk.platformtools.i1.b(selfQRCodeUI.getContext(), r6Var);
            selfQRCodeUI.getClass();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(219L, 14L, 1L, true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelfQRCodeNewUI$ScreenshotObserver", "Send event to listener.", null);
        }
    }
}
