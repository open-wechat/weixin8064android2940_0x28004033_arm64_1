package jm2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import g32.p4;
import wq4.al2;

/* loaded from: classes2.dex */
public class f1 extends r {

    /* renamed from: d, reason: collision with root package name */
    public final FinderItem f281095d;

    /* renamed from: e, reason: collision with root package name */
    public final long f281096e;

    /* renamed from: f, reason: collision with root package name */
    public final String f281097f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f281098g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f281099h;

    /* renamed from: i, reason: collision with root package name */
    public final int f281100i;

    /* renamed from: j, reason: collision with root package name */
    public final int f281101j;

    /* renamed from: k, reason: collision with root package name */
    public final al2 f281102k;

    /* renamed from: l, reason: collision with root package name */
    public String f281103l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(FinderItem finderObject, long j16, String objectNonceId, boolean z16, boolean z17, int i16, int i17, h1 h1Var, al2 contextObj) {
        super(h1Var);
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        this.f281095d = finderObject;
        this.f281096e = j16;
        this.f281097f = objectNonceId;
        this.f281098g = z16;
        this.f281099h = z17;
        this.f281100i = i16;
        this.f281101j = i17;
        this.f281102k = contextObj;
        this.f281103l = "";
    }

    @Override // jm2.r
    public void a(n1 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        super.a(callback);
        new g32.p1(new p4(this.f281096e, this.f281097f, this.f281098g, this.f281099h, this.f281100i, this.f281101j, this.f281095d.getEncryptedObjectId(), this.f281103l), this.f281102k).j().K(new e1(this, callback));
    }

    @Override // jm2.r
    public String c() {
        return "id_" + this.f281096e + '_' + this.f281098g;
    }

    public String toString() {
        return "action_" + this.f281096e + '_' + this.f281098g + '_' + this.f281100i + '_' + this.f281177c;
    }
}
