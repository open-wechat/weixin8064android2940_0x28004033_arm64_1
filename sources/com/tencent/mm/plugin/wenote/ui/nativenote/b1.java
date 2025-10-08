package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.p2;

/* loaded from: classes4.dex */
public class b1 implements i40.f0 {
    @Override // i40.f0
    public void fail() {
        m2.j("MicroMsg.Note.NoteEditorUI", "OpenLiteApp fail", null);
        Intent intent = new Intent();
        intent.putExtra("showShare", false);
        intent.putExtra("rawUrl", String.format(p2.f196340a, 57));
        oq4.l.j(a3.f181960a, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    @Override // i40.f0
    public void success() {
        m2.j("MicroMsg.Note.NoteEditorUI", "OpenLiteApp success", null);
    }
}
