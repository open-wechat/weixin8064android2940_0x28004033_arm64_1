package l53;

import android.os.Bundle;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.mediabasic.data.MediaSingleInfo;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final VideoTransPara f296032a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f296033b;

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f296034c;

    public e(VideoTransPara videoParams, ArrayList outputs, Bundle bundle, int i16, i iVar) {
        bundle = (i16 & 4) != 0 ? null : bundle;
        o.g(videoParams, "videoParams");
        o.g(outputs, "outputs");
        this.f296032a = videoParams;
        this.f296033b = outputs;
        this.f296034c = bundle;
    }

    public final String a() {
        Object next;
        Iterator it = this.f296033b.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((MediaSingleInfo) next).f139835d == a.f296028f) {
                break;
            }
        }
        MediaSingleInfo mediaSingleInfo = (MediaSingleInfo) next;
        if (mediaSingleInfo != null) {
            return mediaSingleInfo.f139836e;
        }
        return null;
    }

    public final String b() {
        Object next;
        Iterator it = this.f296033b.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((MediaSingleInfo) next).f139835d == a.f296026d) {
                break;
            }
        }
        MediaSingleInfo mediaSingleInfo = (MediaSingleInfo) next;
        if (mediaSingleInfo != null) {
            return mediaSingleInfo.f139836e;
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return o.b(this.f296032a, eVar.f296032a) && o.b(this.f296033b, eVar.f296033b) && o.b(this.f296034c, eVar.f296034c);
    }

    public int hashCode() {
        int iHashCode = ((this.f296032a.hashCode() * 31) + this.f296033b.hashCode()) * 31;
        Bundle bundle = this.f296034c;
        return iHashCode + (bundle == null ? 0 : bundle.hashCode());
    }

    public String toString() {
        return "MediaOutputInfo(videoParams=" + this.f296032a + ", outputs=" + this.f296033b + ", extra=" + this.f296034c + ')';
    }
}
