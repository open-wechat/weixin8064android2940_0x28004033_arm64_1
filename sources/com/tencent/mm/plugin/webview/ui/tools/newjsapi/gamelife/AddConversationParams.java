package com.tencent.mm.plugin.webview.ui.tools.newjsapi.gamelife;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/gamelife/AddConversationParams;", "Landroid/os/Parcelable;", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class AddConversationParams implements Parcelable {
    public static final Parcelable.Creator<AddConversationParams> CREATOR = new a();

    /* renamed from: d */
    public final String f175992d;

    /* renamed from: e */
    public final String f175993e;

    /* renamed from: f */
    public final String f175994f;

    public AddConversationParams(String sessionId, String selfUserName, String talker) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(selfUserName, "selfUserName");
        kotlin.jvm.internal.o.g(talker, "talker");
        this.f175992d = sessionId;
        this.f175993e = selfUserName;
        this.f175994f = talker;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f175992d);
        out.writeString(this.f175993e);
        out.writeString(this.f175994f);
    }
}
