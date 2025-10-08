package com.tencent.mm.plugin.webview.luggage;

import android.os.Bundle;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;

/* loaded from: classes6.dex */
public class k3 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w3 f172516d;

    public k3(w3 w3Var) {
        this.f172516d = w3Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        w3 w3Var = this.f172516d;
        w3Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuggageWebViewLongClickHelper", "onFetchQrCodeResp", null);
        ((ScanCodeSheetItemLogic) w3Var.f172636i).o(bundle.getInt("key_resp_ret", -1), bundle.getByteArray("key_resp_item_bytes"));
    }
}
