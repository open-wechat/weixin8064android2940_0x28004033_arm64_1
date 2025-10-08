package ty2;

import java.util.Iterator;
import java.util.LinkedList;
import wq4.g25;

/* loaded from: classes13.dex */
public class g {
    public com.tencent.mm.protobuf.g A;
    public String F;
    public String G;
    public String H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public String f368063J;
    public String K;
    public int L;

    /* renamed from: a, reason: collision with root package name */
    public int f368064a;

    /* renamed from: b, reason: collision with root package name */
    public long f368065b;

    /* renamed from: c, reason: collision with root package name */
    public long f368066c;

    /* renamed from: d, reason: collision with root package name */
    public int f368067d;

    /* renamed from: e, reason: collision with root package name */
    public int f368068e;

    /* renamed from: f, reason: collision with root package name */
    public int f368069f;

    /* renamed from: g, reason: collision with root package name */
    public int f368070g;

    /* renamed from: h, reason: collision with root package name */
    public String f368071h;

    /* renamed from: i, reason: collision with root package name */
    public int f368072i;

    /* renamed from: j, reason: collision with root package name */
    public String f368073j;

    /* renamed from: k, reason: collision with root package name */
    public int f368074k;

    /* renamed from: l, reason: collision with root package name */
    public int f368075l;

    /* renamed from: m, reason: collision with root package name */
    public int f368076m;

    /* renamed from: n, reason: collision with root package name */
    public int f368077n;

    /* renamed from: o, reason: collision with root package name */
    public int f368078o;

    /* renamed from: u, reason: collision with root package name */
    public int f368084u;

    /* renamed from: v, reason: collision with root package name */
    public int f368085v;

    /* renamed from: w, reason: collision with root package name */
    public int f368086w;

    /* renamed from: x, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f368087x;

    /* renamed from: y, reason: collision with root package name */
    public int f368088y;

    /* renamed from: z, reason: collision with root package name */
    public int f368089z;

    /* renamed from: p, reason: collision with root package name */
    public boolean f368079p = false;

    /* renamed from: q, reason: collision with root package name */
    public boolean f368080q = false;

    /* renamed from: r, reason: collision with root package name */
    public boolean f368081r = false;

    /* renamed from: s, reason: collision with root package name */
    public boolean f368082s = true;

    /* renamed from: t, reason: collision with root package name */
    public int f368083t = 0;
    public LinkedList B = new LinkedList();
    public LinkedList C = new LinkedList();
    public int D = 999;
    public final LinkedList E = new LinkedList();
    public boolean M = false;

    public int a() {
        LinkedList linkedList = this.E;
        return (linkedList == null || linkedList.size() <= 0) ? this.f368076m : ((h) linkedList.get(0)).f368090a;
    }

    public int b() {
        LinkedList linkedList = this.E;
        return (linkedList == null || linkedList.size() <= 0) ? this.f368075l : ((h) linkedList.get(0)).f368091b;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("IPCallInfo: ");
        sb6.append(String.format("[roomId: %d, roomKey: %d, callSeq: %d, inviteId: %d, roomMemberId: %d, syncKey: %d, syncInterval: %d, currentStatus: %d, ErrMsg: %s, ErrCode\uff1a%d, ErrLevel\uff1a%d]\n", Integer.valueOf(this.f368064a), Long.valueOf(this.f368065b), Long.valueOf(this.f368066c), Integer.valueOf(this.f368067d), Integer.valueOf(this.f368074k), Integer.valueOf(this.f368075l), Integer.valueOf(this.f368077n), Integer.valueOf(this.f368076m), this.f368071h, Integer.valueOf(this.f368070g), Integer.valueOf(this.f368072i)));
        sb6.append(String.format("[toUsername: %s, toPhoneNumber: %s]\n", this.I, this.f368063J));
        sb6.append("[addrList: ");
        Iterator it = this.B.iterator();
        while (it.hasNext()) {
            g25 g25Var = (g25) it.next();
            sb6.append(String.format("{IP: %s, port: %d}", g25Var.f399576d, Integer.valueOf(g25Var.f399577e)));
        }
        sb6.append("]\n");
        LinkedList linkedList = this.E;
        if (linkedList == null || linkedList.size() <= 0) {
            sb6.append("userInfoList is empty");
        } else {
            sb6.append("[userInfoList: ");
            Iterator it5 = linkedList.iterator();
            while (it5.hasNext()) {
                h hVar = (h) it5.next();
                sb6.append("{");
                sb6.append(hVar.toString());
                sb6.append("}");
            }
            sb6.append("]");
        }
        return sb6.toString();
    }
}
