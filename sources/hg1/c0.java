package hg1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;

/* loaded from: classes14.dex */
public class c0 implements ag1.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f261335a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LinkedList f261336b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e0 f261337c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f261338d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte[] f261339e;

    public c0(f0 f0Var, LinkedList linkedList, e0 e0Var, String str, byte[] bArr) {
        this.f261335a = f0Var;
        this.f261336b = linkedList;
        this.f261337c = e0Var;
        this.f261338d = str;
        this.f261339e = bArr;
    }

    @Override // ag1.z
    public void a(Object obj) {
        ((ag1.e0) this.f261335a).a((a0) obj);
        int i16 = a0.A;
        m2.j("MicroMsg.BackupDataPushScene", "out backupList:%d", Integer.valueOf(this.f261336b.size()));
    }

    @Override // ag1.z
    public Object run() {
        return new a0(this.f261337c, this.f261338d, this.f261336b, this.f261339e, null);
    }
}
