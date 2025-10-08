package com.tencent.mm.plugin.webview.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.z9;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class SendDataToH5Event extends IEvent implements Parcelable {
    public static final Parcelable.Creator<SendDataToH5Event> CREATOR = new k3();

    /* renamed from: g, reason: collision with root package name */
    public final int f172696g;

    /* renamed from: h, reason: collision with root package name */
    public final String f172697h;

    /* renamed from: i, reason: collision with root package name */
    public final JSONObject f172698i;

    public static final class a implements com.tencent.mm.ipcinvoker.i<SendDataToH5Event, IPCVoid> {
        private a() {
        }

        @Override // com.tencent.mm.ipcinvoker.j
        public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
            SendDataToH5Event sendDataToH5Event = (SendDataToH5Event) obj;
            if (sendDataToH5Event != null) {
                sendDataToH5Event.e();
            }
        }
    }

    public SendDataToH5Event(int i16, String str, JSONObject jSONObject) {
        this.f172696g = i16;
        this.f172697h = str;
        this.f172698i = jSONObject;
    }

    public static void f(SendDataToH5Event sendDataToH5Event) {
        String str = com.tencent.mm.pluginsdk.model.t3.a() ? z9.f182649a : z9.f182651c;
        if (str.equals(com.tencent.mm.app.z.f51272c)) {
            sendDataToH5Event.e();
        } else {
            com.tencent.mm.ipcinvoker.d0.d(str, sendDataToH5Event, a.class, null);
        }
    }

    public static void g(SendDataToH5Event sendDataToH5Event) {
        String str = com.tencent.mm.pluginsdk.model.t3.b() ? z9.f182649a : z9.f182651c;
        if (str.equals(com.tencent.mm.app.z.f51272c)) {
            sendDataToH5Event.e();
        } else {
            com.tencent.mm.ipcinvoker.d0.d(str, sendDataToH5Event, a.class, null);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f172696g);
        parcel.writeString(this.f172697h);
        parcel.writeString(this.f172698i.toString());
    }

    public SendDataToH5Event(Parcel parcel) {
        JSONObject jSONObject;
        this.f172696g = parcel.readInt();
        this.f172697h = parcel.readString();
        String string = parcel.readString();
        try {
            jSONObject = new JSONObject(string);
        } catch (JSONException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SendDataToH5Event", "json exception %s", string);
            jSONObject = new JSONObject();
        }
        this.f172698i = jSONObject;
    }
}
