package com.tencent.mm.plugin.appbrand.media.record;

import com.tencent.mm.plugin.appbrand.jsapi.audio.y2;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static wk.b f80863a;

    /* renamed from: b, reason: collision with root package name */
    public static String f80864b;

    /* renamed from: c, reason: collision with root package name */
    public static c f80865c;

    /* renamed from: d, reason: collision with root package name */
    public static e4 f80866d;

    public static void a(int i16) {
        m2.j("MicroMsg.Record.AudioRecorder", "stopRecord what:%d", Integer.valueOf(i16));
        if (x8.K0(f80864b)) {
            return;
        }
        wk.b bVar = f80863a;
        if (bVar == null) {
            m2.j("MicroMsg.Record.AudioRecorder", "sRecorder is null,err", null);
            return;
        }
        ((wk.t) bVar).h();
        ((wk.t) f80863a).d();
        f80863a = null;
        e4 e4Var = f80866d;
        if (e4Var != null) {
            e4Var.d();
        }
        f80866d = null;
        f80864b = null;
        c cVar = f80865c;
        if (cVar != null) {
            ((y2) cVar).a(i16);
        }
        f80865c = null;
    }
}
