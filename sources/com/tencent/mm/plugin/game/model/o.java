package com.tencent.mm.plugin.game.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;

/* loaded from: classes9.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f131953d;

    public o(q qVar) {
        this.f131953d = qVar;
    }

    @Override // java.lang.Runnable
    public void run() throws ProtocolException {
        q qVar = this.f131953d;
        if (qVar == null || x8.K0(qVar.f131973a) || x8.K0(qVar.f131974b)) {
            return;
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(qVar.f131974b).openConnection();
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setRequestMethod(qVar.f131973a.toUpperCase());
            httpURLConnection.setUseCaches(false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameControlCmdParser", "requestNet, method:%s, url:%s, responseCode:%d", qVar.f131973a, qVar.f131974b, Integer.valueOf(httpURLConnection.getResponseCode()));
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.GameControlCmdParser", e16, "", new Object[0]);
        }
    }
}
