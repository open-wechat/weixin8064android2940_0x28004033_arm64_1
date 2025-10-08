package h21;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes4.dex */
public final class k2 {

    /* renamed from: a */
    public static final k2 f258230a = new k2();

    /* renamed from: b */
    public static final CopyOnWriteArrayList f258231b = new CopyOnWriteArrayList(ph5.c0.d("wxfedb0854e2b1820d", "wx97b7aebac2183fd2", "wxa06c02b5c00ff39b", "wxf337cbaa27790d8e"));

    /* renamed from: c */
    public static final CopyOnWriteArrayList f258232c = new CopyOnWriteArrayList(ph5.c0.d("wxfedb0854e2b1820d", "wxa06c02b5c00ff39b", "wxf337cbaa27790d8e"));

    /* renamed from: d */
    public static final ConcurrentHashMap f258233d = new ConcurrentHashMap(ph5.c1.k(new oh5.l("wxfedb0854e2b1820d", "gh_a23053671f48@app"), new oh5.l("wx97b7aebac2183fd2", "gh_232f4c80080c@app"), new oh5.l("wxa06c02b5c00ff39b", "gh_f93dfd4799d3@app"), new oh5.l("wxf337cbaa27790d8e", "gh_c9d570035c3b@app")));

    /* renamed from: e */
    public static final ConcurrentHashMap f258234e = new ConcurrentHashMap(ph5.c1.k(new oh5.l("wxfedb0854e2b1820d", Integer.valueOf(y61.f.CTRL_INDEX)), new oh5.l("wx97b7aebac2183fd2", Integer.valueOf(y61.f.CTRL_INDEX)), new oh5.l("wxa06c02b5c00ff39b", Integer.valueOf(y61.f.CTRL_INDEX)), new oh5.l("wxf337cbaa27790d8e", Integer.valueOf(y61.f.CTRL_INDEX))));

    public final void a(String username, String appId, int i16) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(appId, "appId");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.NonStandardAppConstants", "register, username:" + username + ", appId:" + appId + ", scene:" + i16, null);
        f258231b.add(appId);
        f258233d.put(appId, username);
        f258234e.put(appId, Integer.valueOf(i16));
    }
}
