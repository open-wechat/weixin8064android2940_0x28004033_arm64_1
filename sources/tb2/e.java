package tb2;

import ah0.v;
import androidx.lifecycle.b0;
import androidx.lifecycle.c1;
import androidx.lifecycle.j1;
import androidx.lifecycle.y;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import zd2.v0;

/* loaded from: classes3.dex */
public final class e extends g implements y {

    /* renamed from: m */
    public static e f363001m;

    /* renamed from: f */
    public final String f363002f;

    /* renamed from: g */
    public final String f363003g;

    /* renamed from: h */
    public b0 f363004h;

    /* renamed from: i */
    public n82.b f363005i;

    static {
        new b(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String tag) {
        super(tag);
        o.g(tag, "tag");
        this.f363002f = tag;
        this.f363003g = "LiveBuContext_TAG";
        m2.j("LiveBuContext_TAG", "init name = " + tag + ", hashCode = " + hashCode(), null);
        this.f363004h = new b0(this);
        this.f363005i = new n82.b(this, "liveScope");
    }

    public final c1 a(Class bu5) {
        o.g(bu5, "bu");
        c1 c1VarA = new j1(getViewModel(), new a(this)).a(bu5);
        o.f(c1VarA, "get(...)");
        return c1VarA;
    }

    public void b() {
        m2.j(this.f363003g, "clear name = " + this.f363002f + ", hashCode = " + hashCode(), null);
        StringBuilder sb6 = new StringBuilder("LiveContext clear ");
        sb6.append(this.f363008d.size());
        m2.j("LiveContext", sb6.toString(), null);
        try {
            LinkedList<zd2.e> linkedList = new LinkedList();
            f fVar = this.f363008d;
            synchronized (fVar) {
                Iterator it = fVar.entrySet().iterator();
                while (it.hasNext()) {
                    Object value = ((Map.Entry) it.next()).getValue();
                    zd2.e eVar = value instanceof zd2.e ? (zd2.e) value : null;
                    if (eVar != null) {
                        linkedList.add(eVar);
                    }
                }
            }
            for (zd2.e eVar2 : linkedList) {
                m2.j("LiveContext", "[reset] " + eVar2.hashCode(), null);
                eVar2.onCleared();
                eVar2.f443728e.dead();
            }
        } catch (Exception e16) {
            j42.c.a(e16, "LiveContext clear");
        }
        v.V(new d(this));
    }

    @Override // androidx.lifecycle.y
    public androidx.lifecycle.o getLifecycle() {
        return this.f363004h;
    }

    public String toString() {
        return this.f363002f + '_' + a(v0.class);
    }

    public /* synthetic */ e(String str, int i16, i iVar) {
        this((i16 & 1) != 0 ? "" : str);
    }
}
