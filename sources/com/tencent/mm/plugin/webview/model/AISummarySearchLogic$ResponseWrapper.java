package com.tencent.mm.plugin.webview.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/webview/model/AISummarySearchLogic$ResponseWrapper", "Landroid/os/Parcelable;", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final /* data */ class AISummarySearchLogic$ResponseWrapper implements Parcelable {
    public static final Parcelable.Creator<AISummarySearchLogic$ResponseWrapper> CREATOR = new g();

    /* renamed from: d */
    public final Map f172695d;

    public AISummarySearchLogic$ResponseWrapper(Map urlParams) {
        kotlin.jvm.internal.o.g(urlParams, "urlParams");
        this.f172695d = urlParams;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AISummarySearchLogic$ResponseWrapper) && kotlin.jvm.internal.o.b(this.f172695d, ((AISummarySearchLogic$ResponseWrapper) obj).f172695d);
    }

    public int hashCode() {
        return this.f172695d.hashCode();
    }

    public String toString() {
        return "ResponseWrapper(urlParams=" + this.f172695d + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        Map map = this.f172695d;
        out.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            out.writeString((String) entry.getKey());
            out.writeString((String) entry.getValue());
        }
    }
}
