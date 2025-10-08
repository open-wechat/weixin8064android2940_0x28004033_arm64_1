package com.tencent.mm.plugin.webview.emojistore;

import com.tencent.mm.plugin.webview.ui.tools.jsapi.h8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.security.NoSuchAlgorithmException;
import rj.k;
import yy0.j1;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a */
    public c f171997a;

    /* renamed from: b */
    public String f171998b;

    /* renamed from: c */
    public long f171999c;

    /* renamed from: d */
    public boolean f172000d;

    /* renamed from: e */
    public boolean f172001e;

    /* renamed from: f */
    public final /* synthetic */ b f172002f;

    public a(b bVar, EmojiStoreWebViewLogic$1 emojiStoreWebViewLogic$1) {
        this.f172002f = bVar;
    }

    public void a(int i16, String str, String str2, int i17, long j16) throws NoSuchAlgorithmException {
        if (x8.K0(str)) {
            Object[] objArr = new Object[3];
            objArr[0] = str;
            objArr[1] = Integer.valueOf(i16);
            objArr[2] = str2 == null ? "" : str2;
            m2.j("MicroMsg.emoji.EmojiStoreWebViewLogic", "error query:%s type:%d pagebuf:%s ", objArr);
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(i16);
        String strG = k.g(stringBuffer.toString().getBytes());
        if (!x8.K0(this.f171998b) && this.f171998b.equals(strG) && System.currentTimeMillis() - this.f171999c <= 8000 && x8.K0(str2)) {
            if (this.f172001e) {
                m2.j("MicroMsg.emoji.EmojiStoreWebViewLogic", "hit the search cache %s", str);
                h8.a(i17).x6(this.f171997a.K().f416063d, true, j1.f(this.f171997a.K().f416064e), this.f171997a.K().f416065f);
                return;
            } else {
                if (this.f172000d) {
                    c cVar = this.f171997a;
                    if (cVar != null) {
                        cVar.f172009i = i17;
                    }
                    m2.j("MicroMsg.emoji.EmojiStoreWebViewLogic", "wait the netscene running", null);
                    return;
                }
                m2.j("MicroMsg.emoji.EmojiStoreWebViewLogic", "netscene error try again", null);
            }
        }
        m2.j("MicroMsg.emoji.EmojiStoreWebViewLogic", "start New NetScene query:%s newMD5:%s webviewID:%d", str, strG, Integer.valueOf(i17));
        if (this.f171997a != null) {
            rg0.j1.d().d(this.f171997a);
        }
        this.f171998b = strG;
        this.f171999c = System.currentTimeMillis();
        this.f172000d = true;
        this.f172001e = false;
        rg0.j1.d().a(234, this.f172002f);
        this.f171997a = new c(i16, str, str2.getBytes(), i17, j16);
        rg0.j1.d().g(this.f171997a);
    }
}
