package com.tencent.mm.plugin.appbrand.media.music;

import android.os.Parcel;
import android.os.Parcelable;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.jsapi.audio.n3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import f74.k8;
import iv0.n;
import vj.i9;

/* loaded from: classes8.dex */
class AppBrandMusicClientService$StopBackgroundMusicTask extends MainProcessTask {
    public static final Parcelable.Creator<AppBrandMusicClientService$StopBackgroundMusicTask> CREATOR = new c();

    /* renamed from: f, reason: collision with root package name */
    public String f80820f;

    public AppBrandMusicClientService$StopBackgroundMusicTask() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f80820f = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        boolean zD;
        m2.j("MicroMsg.AppBrandMusicClientService", "runInMainProcess", null);
        h hVar = f.f80824a;
        String str = hVar.f80825a;
        if (!x8.K0(str) && !str.equals(this.f80820f)) {
            m2.j("MicroMsg.AppBrandMusicClientService", "appid not match cannot operate, preAppId:%s, appId:%s", str, this.f80820f);
            c();
            return;
        }
        if (!hVar.c(this.f80820f)) {
            m2.j("MicroMsg.AppBrandMusicClientService", "appid not match cannot operate, can't not stop, preAppId:%s, appId:%s", str, this.f80820f);
            c();
            return;
        }
        if ((hVar.f80828d == null || hVar.f80829e == null) ? false : true) {
            ((n3) hVar.f80829e).getClass();
            zD = ((k8) ((i9) n0.c(i9.class))).Zb();
        } else {
            zD = n.d();
        }
        if (zD) {
            m2.j("MicroMsg.AppBrandMusicClientService", "stop music ok", null);
        } else {
            m2.e("MicroMsg.AppBrandMusicClientService", "stop music fail", null);
        }
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f80820f);
    }

    public AppBrandMusicClientService$StopBackgroundMusicTask(Parcel parcel) {
        q(parcel);
    }
}
