package com.tencent.qqmusic.mediaplayer.upstream;

import android.net.Uri;
import java.util.Map;

/* loaded from: classes13.dex */
public class StreamingRequest {
    public final Map<String, String> headers;
    public final Uri uri;

    public StreamingRequest(Uri uri, Map<String, String> map) {
        this.uri = uri;
        this.headers = map;
    }

    public String toString() {
        return "StreamingRequest{uri='" + this.uri + "', headers=" + this.headers + '}';
    }
}
