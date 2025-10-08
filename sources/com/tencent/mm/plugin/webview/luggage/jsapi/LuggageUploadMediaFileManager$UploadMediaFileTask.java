package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;

/* loaded from: classes12.dex */
public class LuggageUploadMediaFileManager$UploadMediaFileTask extends MainProcessTask {
    public static final Parcelable.Creator<LuggageUploadMediaFileManager$UploadMediaFileTask> CREATOR = new k6();

    /* renamed from: f, reason: collision with root package name */
    public f6 f172210f;

    /* renamed from: g, reason: collision with root package name */
    public String f172211g;

    /* renamed from: h, reason: collision with root package name */
    public String f172212h;

    /* renamed from: i, reason: collision with root package name */
    public String f172213i;

    /* renamed from: m, reason: collision with root package name */
    public String f172214m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f172215n;

    /* renamed from: o, reason: collision with root package name */
    public Runnable f172216o;

    public /* synthetic */ LuggageUploadMediaFileManager$UploadMediaFileTask(Parcel parcel, u5 u5Var) {
        this(parcel);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f172211g = parcel.readString();
        this.f172212h = parcel.readString();
        this.f172213i = parcel.readString();
        this.f172214m = parcel.readString();
        this.f172215n = parcel.readByte() == 1;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        Runnable runnable = this.f172216o;
        if (runnable != null) {
            ((x5) runnable).run();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadMediaTask", "runInMainProcess", null);
        if (this.f172210f == null) {
            this.f172210f = new j6(this);
        }
        WebViewJSSDKFileItem webViewJSSDKFileItemB = com.tencent.mm.plugin.webview.modeltools.z.Ca().b(this.f172211g);
        if (webViewJSSDKFileItemB == null) {
            c();
            return;
        }
        int i16 = webViewJSSDKFileItemB.f172710n;
        if (i16 == 1) {
            l6.a(com.tencent.mm.sdk.platformtools.a3.f181960a, webViewJSSDKFileItemB, this.f172212h, this.f172211g, 20301, 202, 2, false, this.f172210f);
        } else if (i16 != 4) {
            l6.b(com.tencent.mm.sdk.platformtools.a3.f181960a, this.f172212h, this.f172211g, CdnLogic.kMediaTypeAppVideo, 202, 2, false, this.f172210f);
        } else {
            l6.b(com.tencent.mm.sdk.platformtools.a3.f181960a, this.f172212h, this.f172211g, CdnLogic.kMediaTypeAppVideo, 202, 2, false, this.f172210f);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f172211g);
        parcel.writeString(this.f172212h);
        parcel.writeString(this.f172213i);
        parcel.writeString(this.f172214m);
        parcel.writeByte(this.f172215n ? (byte) 1 : (byte) 0);
    }

    public LuggageUploadMediaFileManager$UploadMediaFileTask() {
    }

    private LuggageUploadMediaFileManager$UploadMediaFileTask(Parcel parcel) {
        q(parcel);
    }
}
