package com.tencent.mm.plugin.webview.ui.tools.newjsapi.gamelife;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/gamelife/DeleteMsgParams;", "Landroid/os/Parcelable;", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class DeleteMsgParams implements Parcelable {
    public static final Parcelable.Creator<DeleteMsgParams> CREATOR = new b();

    /* renamed from: d */
    public final String f175995d;

    /* renamed from: e */
    public final String f175996e;

    /* renamed from: f */
    public final boolean f175997f;

    public DeleteMsgParams(String sessionId, String messageList, boolean z16) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(messageList, "messageList");
        this.f175995d = sessionId;
        this.f175996e = messageList;
        this.f175997f = z16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f175995d);
        out.writeString(this.f175996e);
        out.writeInt(this.f175997f ? 1 : 0);
    }
}
