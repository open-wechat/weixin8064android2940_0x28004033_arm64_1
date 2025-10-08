package lu4;

import android.content.Context;
import com.tencent.mm.pluginsdk.ui.tools.r3;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import j1.d4;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import wq4.q84;

/* loaded from: classes3.dex */
public final class g implements r3, d4 {

    /* renamed from: p, reason: collision with root package name */
    public static final List f300770p = Collections.synchronizedList(new LinkedList());

    /* renamed from: d, reason: collision with root package name */
    public final Context f300771d;

    /* renamed from: e, reason: collision with root package name */
    public final String f300772e;

    /* renamed from: f, reason: collision with root package name */
    public final int f300773f;

    /* renamed from: g, reason: collision with root package name */
    public final q84 f300774g;

    /* renamed from: h, reason: collision with root package name */
    public final int f300775h;

    /* renamed from: i, reason: collision with root package name */
    public final LifecycleScope f300776i;

    /* renamed from: m, reason: collision with root package name */
    public d74.d f300777m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f300778n;

    /* renamed from: o, reason: collision with root package name */
    public String f300779o;

    public g(Context context, String snsId, int i16, q84 media, int i17, LifecycleScope scope) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(snsId, "snsId");
        kotlin.jvm.internal.o.g(media, "media");
        kotlin.jvm.internal.o.g(scope, "scope");
        this.f300771d = context;
        this.f300772e = snsId;
        this.f300773f = i16;
        this.f300774g = media;
        this.f300775h = i17;
        this.f300776i = scope;
        f300770p.size();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void R4(int i16, int i17) {
    }

    @Override // j1.d4
    public void a() {
        m2.j("MiscroMsg.PlayerState", "onRemembered snsId:" + this.f300772e, null);
        q84 media = this.f300774g;
        kotlin.jvm.internal.o.g(media, "media");
        this.f300779o = null;
    }

    @Override // j1.d4
    public void c() {
        d();
    }

    @Override // j1.d4
    public void d() {
        us4.i.d(this.f300776i, null, new f(this, null), 1, null);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onCompletion() {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onError(int i16, int i17) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onPrepared() {
        d74.d dVar;
        m2.j("MiscroMsg.PlayerState", "onPrepared snsId:" + this.f300772e + " isPlay:" + this.f300778n, null);
        if (!this.f300778n || (dVar = this.f300777m) == null) {
            return;
        }
        dVar.start();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public int p(int i16, int i17) {
        return 0;
    }
}
