package com.tencent.mm.plugin.webview.ui.tools.newjsapi.gamelife;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/gamelife/GameLifeMsg;", "Landroid/os/Parcelable;", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class GameLifeMsg implements Parcelable {
    public static final Parcelable.Creator<GameLifeMsg> CREATOR = new g();

    /* renamed from: d */
    public final String f175998d;

    /* renamed from: e */
    public final String f175999e;

    /* renamed from: f */
    public final double f176000f;

    /* renamed from: g */
    public final String f176001g;

    /* renamed from: h */
    public final int f176002h;

    /* renamed from: i */
    public final String f176003i;

    /* renamed from: m */
    public final int f176004m;

    /* renamed from: n */
    public final String f176005n;

    /* renamed from: o */
    public final String f176006o;

    /* renamed from: p */
    public final int f176007p;

    /* renamed from: q */
    public final int f176008q;

    public GameLifeMsg(String toUsername, String fromUsername, double d16, String content, int i16, String sessionId, int i17, String msgSource, String appId, int i18, int i19) {
        kotlin.jvm.internal.o.g(toUsername, "toUsername");
        kotlin.jvm.internal.o.g(fromUsername, "fromUsername");
        kotlin.jvm.internal.o.g(content, "content");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(msgSource, "msgSource");
        kotlin.jvm.internal.o.g(appId, "appId");
        this.f175998d = toUsername;
        this.f175999e = fromUsername;
        this.f176000f = d16;
        this.f176001g = content;
        this.f176002h = i16;
        this.f176003i = sessionId;
        this.f176004m = i17;
        this.f176005n = msgSource;
        this.f176006o = appId;
        this.f176007p = i18;
        this.f176008q = i19;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f175998d);
        out.writeString(this.f175999e);
        out.writeDouble(this.f176000f);
        out.writeString(this.f176001g);
        out.writeInt(this.f176002h);
        out.writeString(this.f176003i);
        out.writeInt(this.f176004m);
        out.writeString(this.f176005n);
        out.writeString(this.f176006o);
        out.writeInt(this.f176007p);
        out.writeInt(this.f176008q);
    }
}
