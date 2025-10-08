package l30;

import d30.o0;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class g {

    /* renamed from: a */
    public final String f295486a;

    /* renamed from: b */
    public final String f295487b;

    /* renamed from: c */
    public final String f295488c;

    /* renamed from: d */
    public final String f295489d;

    /* renamed from: e */
    public final String f295490e;

    /* renamed from: f */
    public int f295491f;

    /* renamed from: g */
    public final o0 f295492g;

    /* renamed from: h */
    public final Map f295493h;

    /* renamed from: i */
    public boolean f295494i;

    /* renamed from: j */
    public WeakReference f295495j;

    /* renamed from: k */
    public WeakReference f295496k;

    /* renamed from: l */
    public WeakReference f295497l;

    public g(String uploadId, String imgXml, String fromUsername, String toUsername, String clientImgId, int i16, o0 crossParams, int i17, kotlin.jvm.internal.i iVar) {
        if ((i17 & 1) != 0) {
            uploadId = UUID.randomUUID().toString();
            o.f(uploadId, "toString(...)");
        }
        o.g(uploadId, "uploadId");
        o.g(imgXml, "imgXml");
        o.g(fromUsername, "fromUsername");
        o.g(toUsername, "toUsername");
        o.g(clientImgId, "clientImgId");
        o.g(crossParams, "crossParams");
        this.f295486a = uploadId;
        this.f295487b = imgXml;
        this.f295488c = fromUsername;
        this.f295489d = toUsername;
        this.f295490e = clientImgId;
        this.f295491f = i16;
        this.f295492g = crossParams;
        this.f295493h = new LinkedHashMap();
        this.f295494i = true;
    }

    public final boolean a() {
        return this.f295494i;
    }

    public final Map b() {
        return this.f295493h;
    }

    public final String c() {
        return this.f295489d;
    }

    public final String d() {
        return this.f295486a;
    }
}
