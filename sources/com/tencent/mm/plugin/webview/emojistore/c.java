package com.tencent.mm.plugin.webview.emojistore;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.nh5;
import wq4.yj5;
import wq4.zj5;
import yy0.j1;

/* loaded from: classes.dex */
public class c extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final o f172004d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f172005e;

    /* renamed from: f, reason: collision with root package name */
    public final int f172006f;

    /* renamed from: g, reason: collision with root package name */
    public final String f172007g;

    /* renamed from: h, reason: collision with root package name */
    public final byte[] f172008h;

    /* renamed from: i, reason: collision with root package name */
    public int f172009i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f172010m = true;

    /* renamed from: n, reason: collision with root package name */
    public final long f172011n;

    public c(int i16, String str, byte[] bArr, int i17, long j16) {
        this.f172008h = null;
        this.f172009i = -1;
        this.f172011n = 0L;
        l lVar = new l();
        lVar.f66574a = new yj5();
        lVar.f66575b = new zj5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmsearchemotion";
        lVar.f66577d = 234;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f172004d = lVar.a();
        this.f172006f = i16;
        this.f172007g = str;
        this.f172008h = bArr;
        this.f172009i = i17;
        this.f172011n = j16;
    }

    public zj5 K() {
        o oVar = this.f172004d;
        if (oVar == null) {
            return null;
        }
        return (zj5) oVar.f66621b.f66604a;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f172005e = u0Var;
        o oVar = this.f172004d;
        yj5 yj5Var = (yj5) oVar.f66620a.f66594a;
        byte[] bArr = this.f172008h;
        if (x8.M0(bArr)) {
            yj5Var.f415278f = new nh5();
            this.f172010m = true;
        } else {
            yj5Var.f415278f = j1.a(bArr);
            this.f172010m = false;
            yj5Var.f415279g = this.f172011n;
        }
        nh5 nh5Var = yj5Var.f415278f;
        if (nh5Var != null) {
            nh5Var.toString();
        }
        yj5Var.f415276d = this.f172006f;
        yj5Var.f415277e = this.f172007g;
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 234;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.emoji.NetSceneSearchEmotion", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f172005e.onSceneEnd(i17, i18, str, this);
    }
}
