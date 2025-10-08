package com.tencent.mm.plugin.webview.ui.tools.newjsapi.gamelife;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/gamelife/GetSessionIdParams;", "Landroid/os/Parcelable;", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class GetSessionIdParams implements Parcelable {
    public static final Parcelable.Creator<GetSessionIdParams> CREATOR = new o();

    /* renamed from: d */
    public final String f176035d;

    /* renamed from: e */
    public final String f176036e;

    /* renamed from: f */
    public final int f176037f;

    public GetSessionIdParams(String selfUserName, String talker, int i16) {
        kotlin.jvm.internal.o.g(selfUserName, "selfUserName");
        kotlin.jvm.internal.o.g(talker, "talker");
        this.f176035d = selfUserName;
        this.f176036e = talker;
        this.f176037f = i16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f176035d);
        out.writeString(this.f176036e);
        out.writeInt(this.f176037f);
    }
}
