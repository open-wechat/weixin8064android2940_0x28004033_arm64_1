package com.tencent.mm.plugin.webview.ui.tools.newjsapi.gamelife;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/gamelife/GetMsgList;", "Landroid/os/Parcelable;", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class GetMsgList implements Parcelable {
    public static final Parcelable.Creator<GetMsgList> CREATOR = new m();

    /* renamed from: d */
    public final List f176028d;

    /* renamed from: e */
    public final boolean f176029e;

    /* renamed from: f */
    public final String f176030f;

    public GetMsgList(List list, boolean z16, String errmsg) {
        kotlin.jvm.internal.o.g(errmsg, "errmsg");
        this.f176028d = list;
        this.f176029e = z16;
        this.f176030f = errmsg;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        List list = this.f176028d;
        if (list == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((GameLifeMsg) it.next()).writeToParcel(out, i16);
            }
        }
        out.writeInt(this.f176029e ? 1 : 0);
        out.writeString(this.f176030f);
    }
}
