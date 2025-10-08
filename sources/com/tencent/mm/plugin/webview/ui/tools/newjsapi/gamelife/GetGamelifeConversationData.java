package com.tencent.mm.plugin.webview.ui.tools.newjsapi.gamelife;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/gamelife/GetGamelifeConversationData;", "Landroid/os/Parcelable;", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class GetGamelifeConversationData implements Parcelable {
    public static final Parcelable.Creator<GetGamelifeConversationData> CREATOR = new k();

    /* renamed from: d */
    public final List f176022d;

    /* renamed from: e */
    public final String f176023e;

    /* renamed from: f */
    public final boolean f176024f;

    public GetGamelifeConversationData(List list, String errmsg, boolean z16) {
        kotlin.jvm.internal.o.g(errmsg, "errmsg");
        this.f176022d = list;
        this.f176023e = errmsg;
        this.f176024f = z16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        List list = this.f176022d;
        if (list == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((GamelifeConversationData) it.next()).writeToParcel(out, i16);
            }
        }
        out.writeString(this.f176023e);
        out.writeInt(this.f176024f ? 1 : 0);
    }
}
