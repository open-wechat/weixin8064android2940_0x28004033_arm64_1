package com.tencent.mm.plugin.webview.ui.tools.newjsapi.gamelife;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.LinkedList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/gamelife/GetGamelifeContactData;", "Landroid/os/Parcelable;", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class GetGamelifeContactData implements Parcelable {
    public static final Parcelable.Creator<GetGamelifeContactData> CREATOR = new j();

    /* renamed from: d */
    public final LinkedList f176019d;

    /* renamed from: e */
    public final String f176020e;

    /* renamed from: f */
    public final boolean f176021f;

    public GetGamelifeContactData(LinkedList linkedList, String errmsg, boolean z16) {
        kotlin.jvm.internal.o.g(errmsg, "errmsg");
        this.f176019d = linkedList;
        this.f176020e = errmsg;
        this.f176021f = z16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeSerializable(this.f176019d);
        out.writeString(this.f176020e);
        out.writeInt(this.f176021f ? 1 : 0);
    }
}
