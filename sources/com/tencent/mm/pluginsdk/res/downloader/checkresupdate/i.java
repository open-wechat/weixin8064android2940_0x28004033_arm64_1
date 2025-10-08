package com.tencent.mm.pluginsdk.res.downloader.checkresupdate;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f179288d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f179289e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f179290f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f179291g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f179292h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p f179293i;

    public i(p pVar, int i16, int i17, String str, int i18, String str2) {
        this.f179293i = pVar;
        this.f179288d = i16;
        this.f179289e = i17;
        this.f179290f = str;
        this.f179291g = i18;
        this.f179292h = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f179288d;
        int i17 = this.f179289e;
        String str = this.f179290f;
        int i18 = this.f179291g;
        String str2 = this.f179292h;
        p pVar = this.f179293i;
        pVar.getClass();
        String strC = c0.c(i16, i17);
        com.tencent.mm.pluginsdk.res.downloader.model.l0 l0Var = com.tencent.mm.pluginsdk.res.downloader.model.j0.f179380a;
        com.tencent.mm.pluginsdk.res.downloader.model.n0 n0VarE = l0Var.e(strC);
        if (n0VarE == null) {
            return;
        }
        boolean z16 = n0VarE.field_fileUpdated;
        n0VarE.field_fileUpdated = false;
        l0Var.g(n0VarE, true);
        if (i18 != x8.O(n0VarE.field_fileVersion, 0)) {
            return;
        }
        q3 q3Var = l0Var.f179386d;
        if (q3Var == null) {
            m2.f("MicroMsg.ResDownloader.CheckResUpdateHelper", "sendEventFileCached: get null eventThread ", null);
        } else {
            q3Var.post(new j(pVar, i16, i17, str, i18, z16, str2));
        }
    }
}
