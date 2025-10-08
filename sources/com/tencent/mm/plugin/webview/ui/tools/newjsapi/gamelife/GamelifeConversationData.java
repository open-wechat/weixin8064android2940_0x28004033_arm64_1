package com.tencent.mm.plugin.webview.ui.tools.newjsapi.gamelife;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/gamelife/GamelifeConversationData;", "Landroid/os/Parcelable;", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class GamelifeConversationData implements Parcelable {
    public static final Parcelable.Creator<GamelifeConversationData> CREATOR = new h();

    /* renamed from: d */
    public final String f176009d;

    /* renamed from: e */
    public final int f176010e;

    /* renamed from: f */
    public final int f176011f;

    /* renamed from: g */
    public final String f176012g;

    /* renamed from: h */
    public final int f176013h;

    /* renamed from: i */
    public final String f176014i;

    /* renamed from: m */
    public final String f176015m;

    /* renamed from: n */
    public final String f176016n;

    public GamelifeConversationData(String sessionId, int i16, int i17, String draftMsg, int i18, String selfUsername, String talker, String digest) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(draftMsg, "draftMsg");
        kotlin.jvm.internal.o.g(selfUsername, "selfUsername");
        kotlin.jvm.internal.o.g(talker, "talker");
        kotlin.jvm.internal.o.g(digest, "digest");
        this.f176009d = sessionId;
        this.f176010e = i16;
        this.f176011f = i17;
        this.f176012g = draftMsg;
        this.f176013h = i18;
        this.f176014i = selfUsername;
        this.f176015m = talker;
        this.f176016n = digest;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f176009d);
        out.writeInt(this.f176010e);
        out.writeInt(this.f176011f);
        out.writeString(this.f176012g);
        out.writeInt(this.f176013h);
        out.writeString(this.f176014i);
        out.writeString(this.f176015m);
        out.writeString(this.f176016n);
    }
}
