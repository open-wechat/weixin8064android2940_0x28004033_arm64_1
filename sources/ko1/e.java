package ko1;

import com.tencent.mm.storage.h7;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes10.dex */
public final class e implements b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f291953d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f291954e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xl1.h f291955f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Boolean f291956g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f291957h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f291958i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Map f291959m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ h7 f291960n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f291961o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ HashMap f291962p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ v40.w f291963q;

    public e(f fVar, ArrayList arrayList, xl1.h hVar, Boolean bool, boolean z16, int i16, Map map, h7 h7Var, boolean z17, HashMap map2, v40.w wVar) {
        this.f291953d = fVar;
        this.f291954e = arrayList;
        this.f291955f = hVar;
        this.f291956g = bool;
        this.f291957h = z16;
        this.f291958i = i16;
        this.f291959m = map;
        this.f291960n = h7Var;
        this.f291961o = z17;
        this.f291962p = map2;
        this.f291963q = wVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f291953d.close();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        j65.i iVar = new j65.i(this.f291954e);
        return new j65.f(iVar.iterator(), new d(this.f291955f, this.f291956g, this.f291957h, this.f291958i, this.f291959m, this.f291960n, this.f291961o, this.f291962p, this.f291963q));
    }
}
