package qv2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class q {

    /* renamed from: a, reason: collision with root package name */
    public final zc.g f340490a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f340491b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f340492c;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f340493d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f340494e = new LinkedList();

    public q(zc.g gVar) {
        this.f340490a = gVar;
    }

    public void a(zc.e eVar) {
        m2.j("MicroMsg.Page2JsCoreMsgDispatch", "dispatchEvent, hasDestroyed = %b, hasReady = %b", Boolean.valueOf(this.f340492c), Boolean.valueOf(this.f340491b));
        if (this.f340492c) {
            return;
        }
        if (this.f340491b) {
            this.f340490a.c(eVar);
        } else {
            this.f340493d.add(eVar);
        }
    }
}
