package com.tencent.mm.plugin.webview.ui.tools.newjsapi.gamelife;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/gamelife/GetMsgParams;", "Landroid/os/Parcelable;", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class GetMsgParams implements Parcelable {
    public static final Parcelable.Creator<GetMsgParams> CREATOR = new n();

    /* renamed from: d */
    public final String f176031d;

    /* renamed from: e */
    public final long f176032e;

    /* renamed from: f */
    public final int f176033f;

    /* renamed from: g */
    public final boolean f176034g;

    public GetMsgParams(String sessionId, long j16, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        this.f176031d = sessionId;
        this.f176032e = j16;
        this.f176033f = i16;
        this.f176034g = z16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f176031d);
        out.writeLong(this.f176032e);
        out.writeInt(this.f176033f);
        out.writeInt(this.f176034g ? 1 : 0);
    }
}
