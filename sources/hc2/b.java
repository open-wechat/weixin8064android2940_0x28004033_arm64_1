package hc2;

import kotlin.jvm.internal.o;
import wq4.rz3;
import wq4.sz3;
import xh0.g0;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f260518a;

    /* renamed from: b, reason: collision with root package name */
    public final sz3 f260519b;

    /* renamed from: c, reason: collision with root package name */
    public final g0 f260520c;

    public b(String anchorUserName, sz3 channelParamsDesc, g0 playInfoData) {
        o.g(anchorUserName, "anchorUserName");
        o.g(channelParamsDesc, "channelParamsDesc");
        o.g(playInfoData, "playInfoData");
        this.f260518a = anchorUserName;
        this.f260519b = channelParamsDesc;
        this.f260520c = playInfoData;
    }

    public final String a() {
        String stream_id = this.f260519b.f410319e;
        o.f(stream_id, "stream_id");
        return stream_id;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f260518a, bVar.f260518a) && o.b(this.f260519b, bVar.f260519b) && o.b(this.f260520c, bVar.f260520c);
    }

    public int hashCode() {
        return (((this.f260518a.hashCode() * 31) + this.f260519b.hashCode()) * 31) + this.f260520c.hashCode();
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("anchorUserName: ");
        sb6.append(this.f260518a);
        sb6.append(" desc: ");
        sz3 sz3Var = this.f260519b;
        o.g(sz3Var, "<this>");
        StringBuilder sb7 = new StringBuilder("stream_id: ");
        sb7.append(sz3Var.f410319e);
        sb7.append(" view_desc: ");
        sb7.append(sz3Var.f410320f);
        sb7.append(" params: ");
        rz3 channel_params = sz3Var.f410318d;
        o.f(channel_params, "channel_params");
        sb7.append("streamId: " + channel_params.f409425e + " quality: " + channel_params.f409432n + " videoWidth: " + channel_params.V + " videoHeight: " + channel_params.W + " support_rotate: " + channel_params.f409441s + '}');
        sb6.append(sb7.toString());
        return sb6.toString();
    }
}
