package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.autogen.events.AddDownloadTaskEvent;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.util.HashMap;

/* loaded from: classes.dex */
class JsApiAddNativeDownloadTask$AddNativeDownloadTaskTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiAddNativeDownloadTask$AddNativeDownloadTaskTask> CREATOR = new w2();

    /* renamed from: f, reason: collision with root package name */
    public int f74078f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f74079g = 0;

    /* renamed from: h, reason: collision with root package name */
    public IListener f74080h;

    /* renamed from: i, reason: collision with root package name */
    public Runnable f74081i;

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f74078f = parcel.readInt();
        this.f74079g = parcel.readLong();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        Runnable runnable = this.f74081i;
        if (runnable != null) {
            ((v2) runnable).run();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAddNativeDownloadTask", "runInMainProcess flag:%d", Integer.valueOf(this.f74078f));
        IListener<AddDownloadTaskEvent> iListener = new IListener<AddDownloadTaskEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.appbrand.jsapi.JsApiAddNativeDownloadTask$AddNativeDownloadTaskTask.1
            {
                this.__eventId = 1058823164;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                AddDownloadTaskEvent addDownloadTaskEvent = (AddDownloadTaskEvent) iEvent;
                if (!(addDownloadTaskEvent instanceof AddDownloadTaskEvent)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiAddNativeDownloadTask", "mismatched event", null);
                    return false;
                }
                dl.j jVar = addDownloadTaskEvent.f51316g;
                if (jVar.f213203a != 1) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAddNativeDownloadTask", "not jsapi api callback", null);
                    return false;
                }
                boolean z16 = jVar.f213204b;
                JsApiAddNativeDownloadTask$AddNativeDownloadTaskTask jsApiAddNativeDownloadTask$AddNativeDownloadTaskTask = JsApiAddNativeDownloadTask$AddNativeDownloadTaskTask.this;
                if (z16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAddNativeDownloadTask", "AddNativeDownloadTaskTask callback, cancel", null);
                    jsApiAddNativeDownloadTask$AddNativeDownloadTaskTask.f74078f = 0;
                    jsApiAddNativeDownloadTask$AddNativeDownloadTaskTask.c();
                } else if (jVar.f213205c > 0) {
                    HashMap map = new HashMap();
                    dl.j jVar2 = addDownloadTaskEvent.f51316g;
                    map.put("download_id", Long.valueOf(jVar2.f213205c));
                    long j16 = jVar2.f213205c;
                    jsApiAddNativeDownloadTask$AddNativeDownloadTaskTask.f74079g = j16;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAddNativeDownloadTask", "AddNativeDownloadTaskTask callback, ok downloadId:%s", Long.valueOf(j16));
                    jsApiAddNativeDownloadTask$AddNativeDownloadTaskTask.f74078f = 2;
                    jsApiAddNativeDownloadTask$AddNativeDownloadTaskTask.c();
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAddNativeDownloadTask", "AddNativeDownloadTaskTask callback, failed", null);
                    jsApiAddNativeDownloadTask$AddNativeDownloadTaskTask.f74078f = 1;
                    jsApiAddNativeDownloadTask$AddNativeDownloadTaskTask.c();
                }
                jsApiAddNativeDownloadTask$AddNativeDownloadTaskTask.f74080h.dead();
                return true;
            }
        };
        this.f74080h = iListener;
        iListener.alive();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f74078f);
        parcel.writeLong(this.f74079g);
    }
}
