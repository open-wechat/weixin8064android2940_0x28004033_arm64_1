package kh0;

import android.content.Context;
import android.view.Choreographer;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final Context f289450a;

    /* renamed from: b, reason: collision with root package name */
    public final FrameLayout f289451b;

    /* renamed from: c, reason: collision with root package name */
    public final f f289452c;

    /* renamed from: d, reason: collision with root package name */
    public final c f289453d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f289454e;

    /* renamed from: f, reason: collision with root package name */
    public final e f289455f = new e(this);

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f289456g = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f289457h = new HashMap();

    /* renamed from: i, reason: collision with root package name */
    public final Choreographer.FrameCallback f289458i = new h(this);

    /* renamed from: j, reason: collision with root package name */
    public di5.a f289459j;

    public i(Context context, FrameLayout frameLayout, f fVar, c cVar, kotlin.jvm.internal.i iVar) {
        this.f289450a = context;
        this.f289451b = frameLayout;
        this.f289452c = fVar;
        this.f289453d = cVar;
    }

    public final void a(String source, List bulletList) {
        o.g(source, "source");
        o.g(bulletList, "bulletList");
        m2.j("LinearBulletManager", "addBullet: source=" + source + ", bulletSize=" + bulletList.size(), null);
        e eVar = this.f289455f;
        eVar.getClass();
        eVar.f289436c.addAll(bulletList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02a7 A[LOOP:0: B:11:0x0031->B:106:0x02a7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02bb A[EDGE_INSN: B:156:0x02bb->B:108:0x02bb BREAK  A[LOOP:0: B:11:0x0031->B:106:0x02a7], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r15v11, types: [h12.f] */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object, kh0.d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(boolean r23) {
        /*
            Method dump skipped, instructions count: 983
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kh0.i.b(boolean):void");
    }

    public final void c(int i16, d dVar) {
        ViewParent parent = dVar.f289433a.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(dVar.f289433a);
        }
        HashMap map = this.f289456g;
        Integer numValueOf = Integer.valueOf(i16);
        Object arrayList = map.get(numValueOf);
        if (arrayList == null) {
            arrayList = new ArrayList();
            map.put(numValueOf, arrayList);
        }
        ((ArrayList) arrayList).add(dVar);
    }

    public final void d() {
        m2.j("LinearBulletManager", "stop: isStart=" + this.f289454e, null);
        if (this.f289454e) {
            this.f289454e = false;
            Choreographer.getInstance().removeFrameCallback(this.f289458i);
        }
    }
}
