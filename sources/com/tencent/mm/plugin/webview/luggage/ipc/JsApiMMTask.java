package com.tencent.mm.plugin.webview.luggage.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.webview.luggage.jsapi.r5;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import lj4.l;
import lj4.m;
import org.json.JSONException;
import org.json.JSONObject;
import zc.a;
import zc.b;
import zc.d;

/* loaded from: classes6.dex */
public class JsApiMMTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiMMTask> CREATOR = new m();

    /* renamed from: f */
    public b f172198f;

    /* renamed from: g */
    public String f172199g;

    /* renamed from: h */
    public String f172200h;

    /* renamed from: i */
    public String f172201i;

    /* renamed from: m */
    public String f172202m;

    /* renamed from: n */
    public String f172203n;

    /* renamed from: o */
    public boolean f172204o;

    public /* synthetic */ JsApiMMTask(Parcel parcel, l lVar) {
        this(parcel);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f172199g = parcel.readString();
        this.f172200h = parcel.readString();
        this.f172201i = parcel.readString();
        this.f172202m = parcel.readString();
        this.f172203n = parcel.readString();
        this.f172204o = parcel.readInt() == 1;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        JSONObject jSONObject;
        if (!this.f172204o) {
            r();
        }
        if (this.f172198f != null) {
            try {
                jSONObject = TextUtils.isEmpty(this.f172202m) ? new JSONObject() : new JSONObject(this.f172202m);
            } catch (JSONException e16) {
                m2.n("MicroMsg.JsApiMMTask", e16, "runInClientProcess fail.", new Object[0]);
                jSONObject = null;
            }
            if (TextUtils.isEmpty(this.f172203n)) {
                this.f172198f.c(this.f172201i, jSONObject);
                return;
            }
            d dVar = this.f172198f.f443391a;
            if (dVar instanceof a) {
                ((a) dVar).getRuntime().b(this.f172203n, jSONObject);
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        try {
            ((r5) Class.forName(this.f172200h).newInstance()).d(a3.f181960a, this.f172199g, new l(this));
        } catch (Exception e16) {
            m2.n("MicroMsg.JsApiMMTask", e16, "runInMainProcess fail.", new Object[0]);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f172199g);
        parcel.writeString(this.f172200h);
        parcel.writeString(this.f172201i);
        parcel.writeString(this.f172202m);
        parcel.writeString(this.f172203n);
        parcel.writeInt(this.f172204o ? 1 : 0);
    }

    public JsApiMMTask() {
        this.f172204o = false;
    }

    private JsApiMMTask(Parcel parcel) {
        this.f172204o = false;
        q(parcel);
    }
}
