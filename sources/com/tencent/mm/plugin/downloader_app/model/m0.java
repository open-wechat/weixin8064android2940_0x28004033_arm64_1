package com.tencent.mm.plugin.downloader_app.model;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes9.dex */
public class m0 {

    /* renamed from: a */
    public final js1.b f91932a;

    /* renamed from: b */
    public final Map f91933b = new HashMap();

    /* renamed from: c */
    public final LinkedList f91934c = new LinkedList();

    /* renamed from: d */
    public js1.g f91935d;

    public m0(js1.b bVar) {
        if (bVar == null) {
            this.f91932a = new js1.b();
        } else {
            this.f91932a = bVar;
            a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a() {
        /*
            Method dump skipped, instructions count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.downloader_app.model.m0.a():void");
    }

    public m0(byte[] bArr) {
        js1.b bVar = new js1.b();
        this.f91932a = bVar;
        if (bArr == null || bArr.length == 0) {
            return;
        }
        try {
            bVar.parseFrom(bArr);
        } catch (IOException e16) {
            m2.e("MicroMsg.PBAppInfo", "Parsing Failed: %s", e16.getMessage());
        }
        a();
    }
}
