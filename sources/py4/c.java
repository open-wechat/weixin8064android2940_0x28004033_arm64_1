package py4;

import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.a0;
import com.tencent.mm.ui.chatting.viewitems.nt;
import com.tencent.mm.ui.chatting.viewitems.ot;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import tz4.w0;

/* loaded from: classes7.dex */
public class c extends pb3.a implements a {

    /* renamed from: d */
    public final nx4.c f331872d;

    /* renamed from: e */
    public i8 f331873e;

    /* renamed from: f */
    public String f331874f;

    /* renamed from: g */
    public boolean f331875g;

    /* renamed from: h */
    public w0 f331876h;

    /* renamed from: i */
    public a0 f331877i;

    public c(nx4.c chattingContext, i8 msgInfo) {
        o.g(chattingContext, "chattingContext");
        o.g(msgInfo, "msgInfo");
        this.f331872d = chattingContext;
        this.f331873e = msgInfo;
        this.f331874f = "";
    }

    @Override // pb3.a, pb3.d
    public Object F0() {
        c cVar = (c) super.F0();
        Object objClone = this.f331873e.clone();
        o.e(objClone, "null cannot be cast to non-null type com.tencent.mm.storage.MsgInfo");
        cVar.f331873e = (i8) objClone;
        return cVar;
    }

    @Override // pb3.d
    public boolean N(Object obj) {
        List list;
        List list2;
        c other = (c) obj;
        o.g(other, "other");
        if (this.f331875g != other.f331875g) {
            return false;
        }
        w0 w0Var = this.f331876h;
        Integer numValueOf = null;
        Integer numValueOf2 = (w0Var == null || (list2 = w0Var.f368520c) == null) ? null : Integer.valueOf(((ArrayList) list2).size());
        w0 w0Var2 = other.f331876h;
        if (w0Var2 != null && (list = w0Var2.f368520c) != null) {
            numValueOf = Integer.valueOf(((ArrayList) list).size());
        }
        if (o.b(numValueOf2, numValueOf) && o.b(this.f331874f, other.f331874f)) {
            return d.a(this.f331873e, other.f331873e);
        }
        return false;
    }

    @Override // pb3.a
    public Object clone() {
        return super.clone();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        c other = (c) obj;
        o.g(other, "other");
        return o.j(this.f331873e.W1(), other.f331873e.W1());
    }

    @Override // pb3.a, c75.c
    public int h() {
        return ((nt) ot.a(this.f331872d)).b(this.f331873e);
    }

    @Override // pb3.a
    /* renamed from: j */
    public pb3.d F0() {
        c cVar = (c) super.F0();
        Object objClone = this.f331873e.clone();
        o.e(objClone, "null cannot be cast to non-null type com.tencent.mm.storage.MsgInfo");
        cVar.f331873e = (i8) objClone;
        return cVar;
    }

    public tz4.a k() {
        Object obj = this.f331877i;
        if (obj instanceof tz4.a) {
            return (tz4.a) obj;
        }
        return null;
    }

    @Override // pb3.d
    public String v() {
        return String.valueOf(this.f331873e.getCreateTime());
    }
}
