package com.tencent.mm.plugin.game.luggage.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.webview.model.j0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import fv2.a;
import fv2.b;
import kv2.i;

/* loaded from: classes6.dex */
public class AddShortcutTask extends MainProcessTask {
    public static final Parcelable.Creator<AddShortcutTask> CREATOR = new b();

    /* renamed from: f */
    public String f131156f;

    /* renamed from: g */
    public String f131157g;

    /* renamed from: h */
    public boolean f131158h;

    /* renamed from: i */
    public Runnable f131159i;

    public /* synthetic */ AddShortcutTask(Parcel parcel, a aVar) {
        this(parcel);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f131156f = parcel.readString();
        this.f131157g = parcel.readString();
        this.f131158h = parcel.readByte() == 1;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        Runnable runnable = this.f131159i;
        if (runnable != null) {
            ((i) runnable).run();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        if (!x8.K0(this.f131157g) && !x8.K0(this.f131156f)) {
            j0.a(a3.f181960a, this.f131156f, this.f131157g, new a(this));
        } else {
            m2.e("MicroMsg.AddShortcutTask", "appid or username is null", null);
            this.f131158h = false;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f131156f);
        parcel.writeString(this.f131157g);
        parcel.writeByte(this.f131158h ? (byte) 1 : (byte) 0);
    }

    public AddShortcutTask() {
    }

    private AddShortcutTask(Parcel parcel) {
        q(parcel);
    }
}
