package dq;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;

/* loaded from: classes10.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final h f215375a;

    /* renamed from: b, reason: collision with root package name */
    public final n0 f215376b;

    /* renamed from: c, reason: collision with root package name */
    public q f215377c;

    /* renamed from: d, reason: collision with root package name */
    public q f215378d;

    /* renamed from: e, reason: collision with root package name */
    public androidx.recyclerview.widget.c0 f215379e;

    /* renamed from: f, reason: collision with root package name */
    public androidx.recyclerview.widget.c0 f215380f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f215381g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f215382h;

    public o(h config, n0 dataListener) {
        kotlin.jvm.internal.o.g(config, "config");
        kotlin.jvm.internal.o.g(dataListener, "dataListener");
        this.f215375a = config;
        this.f215376b = dataListener;
        this.f215377c = new q();
        this.f215378d = new q();
        new HashSet();
    }

    public final void a(r rVar) {
        int size = this.f215378d.f215386b.size();
        this.f215378d.f215386b.add(rVar);
        this.f215378d.f215387c.add(new y0(rVar, size));
    }

    public final void b() {
        synchronized (this) {
            m2.j("MicroMsg.EmojiPanelData", "postUpdate() delay: %s", 0L);
            if (this.f215381g) {
                this.f215382h = true;
                return;
            }
            m2.j("MicroMsg.EmojiPanelData", "updateData: start " + this.f215375a.f215339c + ", " + this.f215375a.f215340d + ", " + this.f215375a.f215343g + ", " + this.f215375a.f215345i, null);
            this.f215381g = true;
            ah0.v.P("EmojiPanelData_updateData", false, new n(this), 0L, 2, null);
        }
    }
}
