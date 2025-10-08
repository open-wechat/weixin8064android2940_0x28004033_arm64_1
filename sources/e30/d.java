package e30;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class d {

    /* renamed from: a */
    public final boolean f218106a;

    /* renamed from: b */
    public final l30.c f218107b;

    /* renamed from: c */
    public final on4.d f218108c;

    /* renamed from: d */
    public final String f218109d;

    /* renamed from: e */
    public final String f218110e;

    /* renamed from: f */
    public final String f218111f;

    /* renamed from: g */
    public final String f218112g;

    /* renamed from: h */
    public final boolean f218113h;

    /* renamed from: i */
    public String f218114i;

    /* renamed from: j */
    public final HashMap f218115j;

    /* renamed from: k */
    public final Map f218116k;

    /* renamed from: l */
    public boolean f218117l;

    /* renamed from: m */
    public a f218118m;

    /* renamed from: n */
    public WeakReference f218119n;

    /* renamed from: o */
    public int f218120o;

    /* renamed from: p */
    public final long f218121p;

    public d(boolean z16, l30.c imgType, on4.d imgMsg, String imgUsername, String mediaId, String downloadPath) {
        o.g(imgType, "imgType");
        o.g(imgMsg, "imgMsg");
        o.g(imgUsername, "imgUsername");
        o.g(mediaId, "mediaId");
        o.g(downloadPath, "downloadPath");
        this.f218106a = z16;
        this.f218107b = imgType;
        this.f218108c = imgMsg;
        this.f218109d = imgUsername;
        this.f218110e = mediaId;
        this.f218111f = downloadPath;
        String string = UUID.randomUUID().toString();
        o.f(string, "toString(...)");
        this.f218112g = string;
        this.f218113h = true;
        this.f218114i = "MsgImgDownload";
        this.f218115j = new HashMap();
        this.f218116k = new LinkedHashMap();
        this.f218120o = 1;
        this.f218121p = 300000L;
    }
}
