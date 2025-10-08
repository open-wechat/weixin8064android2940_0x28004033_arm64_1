package com.tencent.mm.plugin.appbrand.jsapi.scanner;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelsimple.j0;

/* loaded from: classes8.dex */
public class n implements h3 {

    /* renamed from: d */
    public final /* synthetic */ q20.k f78067d;

    /* renamed from: e */
    public final /* synthetic */ JsApiScanCode$GetA8KeyTask f78068e;

    public n(JsApiScanCode$GetA8KeyTask jsApiScanCode$GetA8KeyTask, q20.k kVar) {
        this.f78068e = jsApiScanCode$GetA8KeyTask;
        this.f78067d = kVar;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
        JsApiScanCode$GetA8KeyTask jsApiScanCode$GetA8KeyTask = this.f78068e;
        if (i16 != 0 || i17 != 0) {
            jsApiScanCode$GetA8KeyTask.f78035g = -1;
            jsApiScanCode$GetA8KeyTask.c();
            return 0;
        }
        q20.k kVar = this.f78067d;
        jsApiScanCode$GetA8KeyTask.f78035g = ((j0) kVar).N();
        if (jsApiScanCode$GetA8KeyTask.f78035g != 26) {
            jsApiScanCode$GetA8KeyTask.f78036h = "";
        } else {
            jsApiScanCode$GetA8KeyTask.f78036h = ((j0) kVar).S();
        }
        jsApiScanCode$GetA8KeyTask.c();
        return 0;
    }
}
