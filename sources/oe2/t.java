package oe2;

import com.tencent.mm.plugin.finder.storage.a20;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final t f319103d = new t();

    public t() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        try {
            return new JSONObject(a20.f118939a.g()).optString(oa.b.ORIGIN, "0");
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderAvatar", "originSizeUrl:", th6);
            return "";
        }
    }
}
