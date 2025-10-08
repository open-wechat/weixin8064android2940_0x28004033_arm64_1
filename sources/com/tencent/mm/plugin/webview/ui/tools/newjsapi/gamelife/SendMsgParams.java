package com.tencent.mm.plugin.webview.ui.tools.newjsapi.gamelife;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/gamelife/SendMsgParams;", "Landroid/os/Parcelable;", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class SendMsgParams implements Parcelable {
    public static final Parcelable.Creator<SendMsgParams> CREATOR = new n0();

    /* renamed from: d */
    public final String f176038d;

    /* renamed from: e */
    public final String f176039e;

    /* renamed from: f */
    public final String f176040f;

    /* renamed from: g */
    public final String f176041g;

    /* renamed from: h */
    public final int f176042h;

    public SendMsgParams(String sessionId, String content, String selfUserName, String talker, int i16) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(content, "content");
        kotlin.jvm.internal.o.g(selfUserName, "selfUserName");
        kotlin.jvm.internal.o.g(talker, "talker");
        this.f176038d = sessionId;
        this.f176039e = content;
        this.f176040f = selfUserName;
        this.f176041g = talker;
        this.f176042h = i16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f176038d);
        out.writeString(this.f176039e);
        out.writeString(this.f176040f);
        out.writeString(this.f176041g);
        out.writeInt(this.f176042h);
    }
}
