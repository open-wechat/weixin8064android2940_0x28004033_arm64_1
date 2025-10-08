package com.tencent.mm.plugin.webview.ui.tools.newjsapi.gamelife;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/gamelife/GamelifeGeneralReturnParam;", "Landroid/os/Parcelable;", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class GamelifeGeneralReturnParam implements Parcelable {
    public static final Parcelable.Creator<GamelifeGeneralReturnParam> CREATOR = new i();

    /* renamed from: d */
    public final boolean f176017d;

    /* renamed from: e */
    public final String f176018e;

    public GamelifeGeneralReturnParam(boolean z16, String errmsg) {
        kotlin.jvm.internal.o.g(errmsg, "errmsg");
        this.f176017d = z16;
        this.f176018e = errmsg;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeInt(this.f176017d ? 1 : 0);
        out.writeString(this.f176018e);
    }
}
