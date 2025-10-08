package com.tencent.mm.plugin.appbrand.config;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import h21.u2;
import h21.v2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/config/WeAppHalfScreenHeaderTipsListener;", "Landroid/os/Parcelable;", "h21/u2", "data-model_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public class WeAppHalfScreenHeaderTipsListener implements Parcelable {
    public static final Parcelable.Creator<WeAppHalfScreenHeaderTipsListener> CREATOR = new v2();

    /* renamed from: d, reason: collision with root package name */
    public final ResultReceiver f72973d;

    public WeAppHalfScreenHeaderTipsListener() {
        final Handler handler = new Handler(Looper.getMainLooper());
        this.f72973d = new ResultReceiver(handler) { // from class: com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenHeaderTipsListener$resultReceiver$1
            @Override // android.os.ResultReceiver
            public void onReceiveResult(int i16, Bundle bundle) {
                int i17 = bundle != null ? bundle.getInt("action", -1) : -1;
                u2[] u2VarArr = u2.f258382d;
                WeAppHalfScreenHeaderTipsListener weAppHalfScreenHeaderTipsListener = this.f72974d;
                if (i17 == 0) {
                    weAppHalfScreenHeaderTipsListener.d();
                    return;
                }
                u2[] u2VarArr2 = u2.f258382d;
                if (i17 == 1) {
                    weAppHalfScreenHeaderTipsListener.c();
                }
            }
        };
    }

    public final void a() {
        ResultReceiver resultReceiver = this.f72973d;
        if (resultReceiver != null) {
            Bundle bundle = new Bundle();
            u2[] u2VarArr = u2.f258382d;
            bundle.putInt("action", 1);
            resultReceiver.send(0, bundle);
        }
    }

    public final void b() {
        ResultReceiver resultReceiver = this.f72973d;
        if (resultReceiver != null) {
            Bundle bundle = new Bundle();
            u2[] u2VarArr = u2.f258382d;
            bundle.putInt("action", 0);
            resultReceiver.send(0, bundle);
        }
    }

    public void c() {
    }

    public void d() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        ResultReceiver resultReceiver = this.f72973d;
        if (resultReceiver != null) {
            resultReceiver.writeToParcel(dest, i16);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WeAppHalfScreenHeaderTipsListener(Parcel parcel) {
        this();
        kotlin.jvm.internal.o.g(parcel, "parcel");
        this.f72973d = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
    }
}
