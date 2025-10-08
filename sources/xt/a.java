package xt;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.net.URLEncoder;

@cv4.b
/* loaded from: classes.dex */
public class a extends bv4.w implements yt.h2 {
    public String aa(String str) {
        if (x8.K0(str) || !(str.startsWith("https://") || str.startsWith("http://"))) {
            m2.j("AppMsgBizHelperService", "imgSourceUrl not encode, which is " + str, null);
            return str;
        }
        try {
            return URLEncoder.encode(str, rv.f32703b);
        } catch (Exception e16) {
            m2.e("AppMsgBizHelperService", "encode img url error: " + e16, null);
            return str;
        }
    }
}
