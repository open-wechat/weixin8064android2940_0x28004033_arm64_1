package r12;

import b32.h;
import bv4.n0;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import g32.i4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.o;
import ma5.g;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import qp2.j;
import wq4.jv0;
import wq4.kd;
import wq4.kv0;
import wq4.oh5;

/* loaded from: classes9.dex */
public final class a extends j {

    /* renamed from: t */
    public final String f341472t;

    /* renamed from: u */
    public final JSONObject f341473u;

    /* renamed from: v */
    public final JSONObject f341474v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(q12.a args) throws JSONException {
        super(null, null, 3, null);
        o.g(args, "args");
        String str = "Cgi.CreateFinderAccount@" + hashCode();
        this.f341472t = str;
        this.f341473u = new JSONObject();
        JSONObject jSONObject = new JSONObject();
        this.f341474v = jSONObject;
        l lVar = new l();
        jv0 jv0Var = new jv0();
        jv0Var.set(4, i4.f235504a.a(3922));
        jv0Var.set(1, args.f332204b);
        jv0Var.set(5, args.f332205c);
        jv0Var.set(3, args.f332206d);
        jv0Var.set(6, args.f332207e);
        jv0Var.set(8, Integer.valueOf(args.f332209g));
        jv0Var.set(7, Integer.valueOf(args.f332210h));
        jv0Var.set(9, args.f332208f);
        jv0Var.set(10, Integer.valueOf(args.f332211i));
        jv0Var.set(12, Integer.valueOf(args.f332212j));
        jv0Var.set(13, args.f332203a);
        jv0Var.set(11, args.f332213k);
        lVar.f66574a = jv0Var;
        kv0 kv0Var = new kv0();
        kv0Var.set(0, new kd());
        kd kdVar = (kd) kv0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = kv0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findercreateuser";
        lVar.f66577d = 3922;
        k(lVar.a());
        jSONObject.put("nickname", args.f332204b);
        jSONObject.put("signature", jv0Var.getInteger(10));
        m2.j(str, "[CgiCreateFinderAccount] created...", null);
    }

    @Override // qp2.j, sp2.j
    public JSONObject C() {
        return this.f341473u;
    }

    @Override // qp2.j, com.tencent.mm.modelbase.i
    public g j() {
        m2.j(this.f341472t, "[run]...", null);
        return super.j();
    }

    @Override // qp2.j, sp2.j
    public JSONObject y() {
        return this.f341474v;
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, f fVar, n1 n1Var) {
        JSONObject jSONObject;
        FinderContact finderContact;
        q12.b bVarT;
        kv0 resp = (kv0) fVar;
        o.g(resp, "resp");
        String str2 = this.f341472t;
        m2.j(str2, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str, null);
        CopyOnWriteArraySet copyOnWriteArraySet = k12.b.f285577e.p3().f332222i;
        ArrayList arrayList = new ArrayList();
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof p12.a) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = arrayList.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Object next2 = it5.next();
            if (((p12.a) next2).a() == this.f66557f.f66623d) {
                arrayList2.add(next2);
            }
        }
        Iterator it6 = arrayList2.iterator();
        while (true) {
            boolean zHasNext = it6.hasNext();
            jSONObject = this.f341473u;
            if (!zHasNext) {
                break;
            } else {
                ((p12.a) it6.next()).c(i16, i17, str, resp, jSONObject);
            }
        }
        if (i16 == 0 && i17 == 0 && (finderContact = (FinderContact) resp.getCustom(1)) != null) {
            h.f11556a.k(finderContact);
            k12.b bVar = k12.b.f285577e;
            q12.c cVarA = q12.d.a(finderContact);
            q12.j jVar = q12.j.f332227f;
            bVar.P2(cVarA, jVar);
            String username = finderContact.getUsername();
            if (username == null) {
                username = "";
            }
            if ((username.length() > 0) && !bVar.u2() && (bVarT = k12.a.T(bVar, username, false, 2, null)) != null && !bVarT.E0()) {
                bVar.U0(username);
                q12.f fVar2 = new q12.f();
                fVar2.set(0, username);
                bVar.B0(fVar2, jVar);
                m2.j(str2, "[successful] set default and master, username:".concat(username), null);
            }
            ((w6) ((f5) n0.c(f5.class))).getClass();
            bVar.i0(15).j();
        }
        Iterator it7 = arrayList2.iterator();
        while (it7.hasNext()) {
            ((p12.a) it7.next()).b(i16, i17, str, resp, jSONObject);
        }
    }
}
