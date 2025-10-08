package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.HashMap;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class i6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j6 f135075d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f135076e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f135077f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f135078g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.lite.api.o f135079h;

    public i6(j6 j6Var, kotlin.jvm.internal.h0 h0Var, String str, String str2, com.tencent.mm.plugin.lite.api.o oVar) {
        this.f135075d = j6Var;
        this.f135076e = h0Var;
        this.f135077f = str;
        this.f135078g = str2;
        this.f135079h = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        kotlin.jvm.internal.h0 h0Var = this.f135076e;
        this.f135075d.a((String) h0Var.f292782d, this.f135077f);
        HashMap map = new HashMap();
        map.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, h0Var.f292782d);
        map.put(gl.d4.COL_LOCALID, this.f135078g);
        map.put("err_msg", "sendFileMessage:ok");
        this.f135079h.c(map);
    }
}
