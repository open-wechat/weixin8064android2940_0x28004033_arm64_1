package com.tencent.mm.plugin.webview.ui.tools.fts;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.vfs.w6;

/* loaded from: classes10.dex */
public class p0 implements yp.p {

    /* renamed from: a */
    public final /* synthetic */ IEmojiInfo f174534a;

    /* renamed from: b */
    public final /* synthetic */ String f174535b;

    /* renamed from: c */
    public final /* synthetic */ String f174536c;

    /* renamed from: d */
    public final /* synthetic */ int f174537d;

    /* renamed from: e */
    public final /* synthetic */ String f174538e;

    /* renamed from: f */
    public final /* synthetic */ String f174539f;

    /* renamed from: g */
    public final /* synthetic */ q0 f174540g;

    public p0(q0 q0Var, IEmojiInfo iEmojiInfo, String str, String str2, int i16, String str3, String str4) {
        this.f174540g = q0Var;
        this.f174534a = iEmojiInfo;
        this.f174535b = str;
        this.f174536c = str2;
        this.f174537d = i16;
        this.f174538e = str3;
        this.f174539f = str4;
    }

    @Override // yp.p
    public void a(boolean z16) {
        String str = this.f174536c;
        String str2 = this.f174535b;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSearchWebViewUI", "loadFile %s %s fail", str2, str);
            return;
        }
        q0 q0Var = this.f174540g;
        String strL9 = BaseSearchWebViewUI.l9(q0Var.f174554b, this.f174534a);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSearchWebViewUI", "loadFile %s %s emojiPath %s exist %b", str2, str, strL9, Boolean.valueOf(w6.k(strL9)));
        q0Var.f174554b.e9().E(this.f174535b, this.f174536c, this.f174537d, !z16 ? 1 : 0, this.f174538e, this.f174539f);
    }
}
