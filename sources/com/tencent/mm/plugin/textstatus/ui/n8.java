package com.tencent.mm.plugin.textstatus.ui;

import java.security.NoSuchAlgorithmException;

/* loaded from: classes7.dex */
public final class n8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f164197d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b64.f f164198e;

    public n8(TextStatusEditActivity textStatusEditActivity, b64.f fVar) {
        this.f164197d = textStatusEditActivity;
        this.f164198e = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws NoSuchAlgorithmException {
        TextStatusEditActivity textStatusEditActivity = this.f164197d;
        if (textStatusEditActivity.V6().f219017f != 1 || com.tencent.mm.vfs.w6.k(textStatusEditActivity.U6().f164108b)) {
            textStatusEditActivity.k7(textStatusEditActivity.U6().f164108b, textStatusEditActivity.U6().f164110d);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", "mediaFilePath not exist,rerun download", null);
        b64.f fVar = this.f164198e;
        textStatusEditActivity.m7(fVar != null ? fVar.field_MediaUrl : null, null);
    }
}
