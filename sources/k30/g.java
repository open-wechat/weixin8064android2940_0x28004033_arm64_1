package k30;

import d30.o0;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class g {

    /* renamed from: a */
    public final String f285953a;

    /* renamed from: b */
    public int f285954b;

    /* renamed from: c */
    public final String f285955c;

    /* renamed from: d */
    public final String f285956d;

    /* renamed from: e */
    public final o0 f285957e;

    /* renamed from: f */
    public final String f285958f;

    /* renamed from: g */
    public int f285959g;

    /* renamed from: h */
    public final Map f285960h;

    /* renamed from: i */
    public String f285961i;

    public g(String imgPath, int i16, String fromUsername, String toUsername, o0 crossParams) {
        o.g(imgPath, "imgPath");
        o.g(fromUsername, "fromUsername");
        o.g(toUsername, "toUsername");
        o.g(crossParams, "crossParams");
        this.f285953a = imgPath;
        this.f285954b = i16;
        this.f285955c = fromUsername;
        this.f285956d = toUsername;
        this.f285957e = crossParams;
        String string = UUID.randomUUID().toString();
        o.f(string, "toString(...)");
        this.f285958f = string;
        this.f285960h = new HashMap();
        this.f285961i = "msg_raw_img_send";
    }
}
