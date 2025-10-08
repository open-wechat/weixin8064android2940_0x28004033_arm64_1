package com.tencent.mm.plugin.webview.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/webview/model/AISummarySearchLogic$RequestParams", "Landroid/os/Parcelable;", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final /* data */ class AISummarySearchLogic$RequestParams implements Parcelable {
    public static final Parcelable.Creator<AISummarySearchLogic$RequestParams> CREATOR = new f();

    /* renamed from: d */
    public final int f172693d;

    /* renamed from: e */
    public final int f172694e;

    public AISummarySearchLogic$RequestParams(int i16, int i17) {
        this.f172693d = i16;
        this.f172694e = i17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AISummarySearchLogic$RequestParams)) {
            return false;
        }
        AISummarySearchLogic$RequestParams aISummarySearchLogic$RequestParams = (AISummarySearchLogic$RequestParams) obj;
        return this.f172693d == aISummarySearchLogic$RequestParams.f172693d && this.f172694e == aISummarySearchLogic$RequestParams.f172694e;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f172693d) * 31) + Integer.hashCode(this.f172694e);
    }

    public String toString() {
        return "RequestParams(scene=" + this.f172693d + ", type=" + this.f172694e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeInt(this.f172693d);
        out.writeInt(this.f172694e);
    }
}
