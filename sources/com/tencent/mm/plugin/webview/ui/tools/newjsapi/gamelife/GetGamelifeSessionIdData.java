package com.tencent.mm.plugin.webview.ui.tools.newjsapi.gamelife;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/gamelife/GetGamelifeSessionIdData;", "Landroid/os/Parcelable;", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class GetGamelifeSessionIdData implements Parcelable {
    public static final Parcelable.Creator<GetGamelifeSessionIdData> CREATOR = new l();

    /* renamed from: d */
    public final String f176025d;

    /* renamed from: e */
    public final String f176026e;

    /* renamed from: f */
    public final boolean f176027f;

    public GetGamelifeSessionIdData(String sessionId, String errmsg, boolean z16) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(errmsg, "errmsg");
        this.f176025d = sessionId;
        this.f176026e = errmsg;
        this.f176027f = z16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f176025d);
        out.writeString(this.f176026e);
        out.writeInt(this.f176027f ? 1 : 0);
    }
}
