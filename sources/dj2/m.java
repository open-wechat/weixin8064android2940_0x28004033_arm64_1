package dj2;

import ah0.v;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.x8;
import dm.n;
import kotlin.jvm.internal.o;
import oe2.p4;

/* loaded from: classes12.dex */
public final class m extends n implements Comparable {
    public final s64.b U1;
    public final p4 V1;
    public long W1;
    public l X1;
    public int Y1;
    public final String Z1;

    /* renamed from: a2, reason: collision with root package name */
    public final String f211931a2;

    /* renamed from: b2, reason: collision with root package name */
    public int f211932b2;

    /* renamed from: c2, reason: collision with root package name */
    public k f211933c2;

    static {
        new j(null);
    }

    public m(s64.b taskContext, p4 video) {
        o.g(taskContext, "taskContext");
        o.g(video, "video");
        this.U1 = taskContext;
        this.V1 = video;
        this.X1 = l.f211928e;
        this.Z1 = video.m();
        String string = video.f319079e.getString(9);
        this.f211931a2 = string == null ? "" : string;
        this.f211933c2 = k.f211923d;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        m other = (m) obj;
        o.g(other, "other");
        return o.i(other.Y1, this.Y1);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return o.b(this.Z1, mVar.Z1) && this.f211933c2 == mVar.f211933c2;
    }

    public int hashCode() {
        return this.Z1.hashCode();
    }

    public final String k() {
        String str = this.O1;
        if (str != null) {
            return str;
        }
        f40 f40Var = f40.f119621e;
        return "xV0";
    }

    @Override // dm.n
    public String toString() {
        int i16 = this.field_requestVideoFormat;
        String strSubstring = "";
        String str = i16 == 1 ? "H264" : i16 == 2 ? "H265" : "";
        StringBuilder sb6 = new StringBuilder("[");
        sb6.append(this.X1);
        sb6.append("] ");
        sb6.append(this.f211932b2);
        sb6.append('_');
        String mediaId = this.Z1;
        o.g(mediaId, "mediaId");
        if (!(mediaId.length() == 0)) {
            if (mediaId.length() <= 13) {
                strSubstring = mediaId;
            } else {
                int length = mediaId.length();
                if (length > 24) {
                    length = 24;
                }
                strSubstring = mediaId.substring(13, length);
                o.f(strSubstring, "substring(...)");
            }
        }
        sb6.append(strSubstring);
        sb6.append(' ');
        sb6.append(v.t(this.W1));
        sb6.append(' ');
        sb6.append(str);
        sb6.append(" percent=");
        sb6.append(this.M1);
        sb6.append("% minSize=");
        sb6.append(x8.e0(this.f214971x));
        sb6.append(" weight=");
        sb6.append(this.Y1);
        return sb6.toString();
    }
}
