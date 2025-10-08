package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.wcdb.FileUtils;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.zc2;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class u1 {

    /* renamed from: d, reason: collision with root package name */
    public static final q1 f127963d = new q1(null);

    /* renamed from: e, reason: collision with root package name */
    public static final List f127964e = ph5.c0.i(18, 20);

    /* renamed from: f, reason: collision with root package name */
    public static final oh5.g f127965f = oh5.h.a(p1.f127337d);

    /* renamed from: b, reason: collision with root package name */
    public r1 f127967b;

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f127966a = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final Set f127968c = new LinkedHashSet();

    public u1(kotlin.jvm.internal.i iVar) {
    }

    public final void a(int i16, String str) throws JSONException {
        zc2 zc2Var;
        ConcurrentHashMap concurrentHashMap = this.f127966a;
        for (Map.Entry entry : new HashMap(concurrentHashMap).entrySet()) {
            if (((s1) entry.getKey()).f127718b == i16) {
                r1 r1Var = (r1) entry.getValue();
                if (r1Var.f127591f < 2) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.AdTraceMgr", "onFeedLoaderConsumeEnd unconsumed feed: " + r1Var + ", source: " + str, null);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("dispatchFeed", r1Var.a());
                    jSONObject.put("checkTime", System.currentTimeMillis());
                    r42.b bVar = r42.b.f341954a;
                    FinderObject finderObject = r1Var.f127586a;
                    long id6 = finderObject.getId();
                    zd2 object_extend = finderObject.getObject_extend();
                    long j16 = (object_extend == null || (zc2Var = (zc2) object_extend.getCustom(4)) == null) ? 0L : zc2Var.getLong(1);
                    String string = jSONObject.toString();
                    kotlin.jvm.internal.o.f(string, "toString(...)");
                    r42.b.a(bVar, 5, id6, i16, j16, false, "unconsume", 0, 0, false, string, FileUtils.S_IRWXU, null);
                    this.f127968c.remove(Long.valueOf(((s1) entry.getKey()).f127717a));
                    concurrentHashMap.remove(entry.getKey());
                }
            }
        }
    }

    public final void b(r1 dispatchInfo) throws JSONException {
        zc2 zc2Var;
        kotlin.jvm.internal.o.g(dispatchInfo, "dispatchInfo");
        int i16 = dispatchInfo.f127587b;
        if (f127964e.contains(Integer.valueOf(i16))) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.AdTraceMgr", "onStreamCgiBack " + dispatchInfo, null);
            FinderObject finderObject = dispatchInfo.f127586a;
            s1 s1Var = new s1(finderObject.getId(), i16);
            ConcurrentHashMap concurrentHashMap = this.f127966a;
            r1 r1Var = (r1) concurrentHashMap.get(s1Var);
            if (r1Var != null) {
                if (r1Var.f127591f < 2) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.AdTraceMgr", "onStreamCgiBack prev=" + r1Var + " new=" + dispatchInfo, null);
                }
                this.f127968c.remove(Long.valueOf(r1Var.f127586a.getId()));
            }
            r1 r1Var2 = this.f127967b;
            long j16 = 0;
            long j17 = r1Var2 != null ? r1Var2.f127592g : 0L;
            if (r1Var2 != null && dispatchInfo.f127592g - j17 < 5000) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.AdTraceMgr", "onStreamCgiBack dispatch time too similar, lastDispatch=" + this.f127967b + " nowDispatch=" + dispatchInfo, null);
                r1 r1Var3 = this.f127967b;
                kotlin.jvm.internal.o.d(r1Var3);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("new", dispatchInfo.a());
                jSONObject.put("old", r1Var3.a());
                r42.b bVar = r42.b.f341954a;
                long id6 = finderObject.getId();
                int i17 = dispatchInfo.f127587b;
                zd2 object_extend = finderObject.getObject_extend();
                if (object_extend != null && (zc2Var = (zc2) object_extend.getCustom(4)) != null) {
                    j16 = zc2Var.getLong(1);
                }
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                r42.b.a(bVar, 5, id6, i17, j16, false, "multidispatch", 0, 0, false, string, FileUtils.S_IRWXU, null);
            }
            concurrentHashMap.put(s1Var, dispatchInfo);
            this.f127967b = dispatchInfo;
        }
    }
}
