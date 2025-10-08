package com.tencent.mm.plugin.appbrand.jsapi.contact;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.sdk.platformtools.x8;
import nt0.w1;
import nt0.x1;

/* loaded from: classes8.dex */
class JsApiChooseWeChatContact$GetUserDataTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiChooseWeChatContact$GetUserDataTask> CREATOR = new u();

    /* renamed from: f, reason: collision with root package name */
    public String f75767f;

    /* renamed from: g, reason: collision with root package name */
    public String f75768g;

    /* renamed from: h, reason: collision with root package name */
    public String f75769h;

    /* renamed from: i, reason: collision with root package name */
    public String f75770i;

    /* renamed from: m, reason: collision with root package name */
    public String f75771m = "";

    public JsApiChooseWeChatContact$GetUserDataTask(String str) {
        this.f75768g = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f75767f = parcel.readString();
        this.f75768g = parcel.readString();
        this.f75769h = parcel.readString();
        this.f75770i = parcel.readString();
        this.f75771m = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        this.f75767f = w1.s();
        if (TextUtils.isEmpty(this.f75768g)) {
            return;
        }
        p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
        String str = this.f75768g;
        ((o53.a) u0Var).getClass();
        this.f75769h = x1.f(str);
        p53.u0 u0Var2 = (p53.u0) bv4.n0.c(p53.u0.class);
        String str2 = this.f75768g;
        ((o53.a) u0Var2).getClass();
        this.f75770i = x1.e(str2);
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.q0 q0VarQ0 = b1.ma().q0(this.f75768g);
        if (q0VarQ0 != null) {
            String strC = q0VarQ0.c();
            this.f75771m = strC;
            if (x8.K0(strC)) {
                this.f75771m = q0VarQ0.d();
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f75767f);
        parcel.writeString(this.f75768g);
        parcel.writeString(this.f75769h);
        parcel.writeString(this.f75770i);
        parcel.writeString(this.f75771m);
    }

    public JsApiChooseWeChatContact$GetUserDataTask(Parcel parcel) {
        q(parcel);
    }
}
