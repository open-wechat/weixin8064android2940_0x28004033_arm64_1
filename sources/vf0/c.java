package vf0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class c extends b {

    /* renamed from: b, reason: collision with root package name */
    public static final c f381305b = new c();

    @Override // vf0.b
    public boolean a() {
        if (!(x8.O(qy1.d.g().j("clicfg_plugin_kara_behavior_collect_open", "1", false, true), 1) != 0)) {
            return false;
        }
        m2.j("Kara.EventCollector", "run", null);
        pg0.b.a();
        return true;
    }

    @Override // vf0.b
    public long b() {
        return 1800000L;
    }

    @Override // vf0.b
    public String c() {
        return "EventCollector";
    }
}
