package rc2;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.LinkedList;
import wq4.lx1;
import wq4.px1;
import wq4.z15;

/* loaded from: classes.dex */
public final class r2 implements n2 {

    /* renamed from: a, reason: collision with root package name */
    public final int f344288a;

    /* renamed from: b, reason: collision with root package name */
    public final z15 f344289b;

    public r2(int i16, z15 item) {
        kotlin.jvm.internal.o.g(item, "item");
        this.f344288a = i16;
        this.f344289b = item;
    }

    @Override // rc2.n2
    public String a() {
        return this.f344289b.getString(1);
    }

    @Override // rc2.n2
    public String b() {
        return this.f344289b.getString(5);
    }

    @Override // rc2.n2
    public String c() {
        return a3.f181960a.getString(R.string.e8p);
    }

    @Override // rc2.n2
    public String d() {
        return "";
    }

    @Override // rc2.n2
    public lx1 e() {
        lx1 lx1Var = new lx1();
        lx1Var.set(0, Integer.valueOf(this.f344288a));
        px1 px1Var = new px1();
        LinkedList linkedList = new LinkedList();
        linkedList.add(this.f344289b);
        px1Var.set(0, linkedList);
        lx1Var.set(2, new com.tencent.mm.protobuf.g(px1Var.toByteArray()));
        return lx1Var;
    }

    @Override // rc2.n2
    public oh5.l f() {
        return null;
    }

    @Override // rc2.n2
    public Object getData() {
        return this.f344289b;
    }

    @Override // rc2.n2
    public String getTitle() {
        return this.f344289b.getString(0);
    }

    @Override // rc2.n2
    public int getType() {
        return this.f344288a;
    }
}
