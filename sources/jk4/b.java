package jk4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final JSONObject f280677a;

    /* renamed from: b, reason: collision with root package name */
    public final String f280678b;

    /* renamed from: c, reason: collision with root package name */
    public List f280679c;

    public b(JSONObject raw) {
        kotlin.jvm.internal.o.g(raw, "raw");
        this.f280677a = raw;
        this.f280678b = "";
        this.f280679c = new ArrayList();
        String strOptString = raw.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "");
        kotlin.jvm.internal.o.f(strOptString, "optString(...)");
        this.f280678b = strOptString;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && kotlin.jvm.internal.o.b(this.f280677a, ((b) obj).f280677a);
    }

    public int hashCode() {
        return this.f280677a.hashCode();
    }

    public String toString() {
        return "FTSHistoryBlock(raw=" + this.f280677a + ')';
    }
}
