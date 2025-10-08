package tv1;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.exdevice.model.l3;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import d05.z;
import dw1.s;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.w1;
import r53.i3;
import rg0.j1;
import wq4.ah3;
import wq4.c06;
import wq4.dv2;
import wq4.s47;
import wq4.zg3;

/* loaded from: classes7.dex */
public class j extends lv1.a {

    /* renamed from: f */
    public final Context f367167f;

    /* renamed from: g */
    public final String f367168g;

    /* renamed from: h */
    public final String f367169h;

    /* renamed from: i */
    public String f367170i;

    /* renamed from: m */
    public String f367171m;

    /* renamed from: n */
    public String f367172n;

    /* renamed from: o */
    public String f367173o;

    /* renamed from: p */
    public s47 f367174p;

    /* renamed from: q */
    public ArrayList f367175q;

    /* renamed from: r */
    public boolean f367176r;

    /* renamed from: s */
    public int f367177s;

    /* renamed from: t */
    public boolean f367178t;

    /* renamed from: u */
    public final WeakReference f367179u;

    public j(Context context, String str, String str2, lv1.b bVar) {
        m2.j("MicroMsg.NetSceneGetProfileDetail", "NetSceneGetProfileDetail, username: %s, appName: %s", str, str2);
        this.f367167f = context;
        this.f367168g = str;
        this.f367169h = str2;
        this.f367179u = new WeakReference(bVar);
    }

    @Override // lv1.a
    public com.tencent.mm.protobuf.f L() {
        return new zg3();
    }

    @Override // lv1.a
    public com.tencent.mm.protobuf.f M() {
        return new ah3();
    }

    @Override // lv1.a
    public void N(com.tencent.mm.protobuf.f fVar) {
        zg3 zg3Var = (zg3) fVar;
        zg3Var.f416002e = this.f367169h;
        zg3Var.f416001d = this.f367168g;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1043;
    }

    @Override // lv1.a
    public String getUri() {
        return "/cgi-bin/mmbiz-bin/rank/getuserrankdetail";
    }

    @Override // lv1.a, com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        lv1.b bVar;
        LinkedList linkedList;
        LinkedList linkedList2;
        boolean z16;
        LinkedList<c06> linkedList3;
        if (i17 == 0 && i18 == 0) {
            ah3 ah3Var = (ah3) K();
            Context context = this.f367167f;
            kotlin.jvm.internal.o.g(context, "context");
            z zVar = z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            s sVar = (s) zVar.a((AppCompatActivity) context).a(s.class);
            sVar.f216831f = ah3Var;
            LinkedList linkedList4 = sVar.f216832g;
            boolean z17 = true;
            if (ah3Var == null || (linkedList3 = ah3Var.f394788w) == null) {
                linkedList = null;
                linkedList2 = null;
                z16 = false;
            } else {
                linkedList = null;
                linkedList2 = null;
                String str2 = null;
                String str3 = null;
                z16 = false;
                for (c06 c06Var : linkedList3) {
                    int i19 = c06Var.f396044o;
                    if (i19 == 0) {
                        if (str2 == null || !kotlin.jvm.internal.o.b(str2, c06Var.f396036d)) {
                            if ((linkedList == null || (linkedList.isEmpty() ^ z17) != z17) ? false : z17) {
                                if (linkedList != null) {
                                    linkedList4.add(linkedList);
                                }
                                linkedList = new LinkedList();
                            }
                            if ((linkedList2 == null || (linkedList2.isEmpty() ^ z17) != z17) ? false : z17) {
                                kotlin.jvm.internal.o.d(linkedList2);
                                linkedList4.add(linkedList2);
                            }
                            LinkedList linkedList5 = new LinkedList();
                            str2 = c06Var.f396036d;
                            linkedList2 = linkedList5;
                        }
                        if (linkedList2 != null) {
                            linkedList2.add(c06Var);
                        }
                        if (kotlin.jvm.internal.o.b(c06Var.f396036d, "21f9d636b41b25be")) {
                            z16 = z17;
                        }
                    } else if (i19 == z17) {
                        if (str3 == null || !kotlin.jvm.internal.o.b(str3, c06Var.f396037e)) {
                            if ((linkedList2 == null || (linkedList2.isEmpty() ^ z17) != z17) ? false : z17) {
                                if (linkedList2 != null) {
                                    linkedList4.add(linkedList2);
                                }
                                linkedList2 = new LinkedList();
                            }
                            if ((linkedList == null || (linkedList.isEmpty() ^ z17) != z17) ? false : z17) {
                                kotlin.jvm.internal.o.d(linkedList);
                                linkedList4.add(linkedList);
                            }
                            LinkedList linkedList6 = new LinkedList();
                            str3 = c06Var.f396037e;
                            linkedList = linkedList6;
                        }
                        if (linkedList != null) {
                            linkedList.add(c06Var);
                        }
                    } else {
                        if (i19 == 3) {
                            sVar.f216833h = c06Var;
                        }
                        z17 = true;
                    }
                }
            }
            if (linkedList != null && (linkedList.isEmpty() ^ true)) {
                kotlin.jvm.internal.o.d(linkedList);
                linkedList4.add(linkedList);
            }
            if (linkedList2 != null && (linkedList2.isEmpty() ^ true)) {
                kotlin.jvm.internal.o.d(linkedList2);
                linkedList4.add(linkedList2);
            }
            LinkedList linkedList7 = new LinkedList();
            if (!z16) {
                LinkedList linkedList8 = ah3Var != null ? ah3Var.A : null;
                if (!(linkedList8 == null || linkedList8.isEmpty())) {
                    c06 c06Var2 = new c06();
                    c06Var2.f396036d = "21f9d636b41b25be";
                    c06Var2.f396044o = 0;
                    c06Var2.f396039g = null;
                    linkedList7.add(c06Var2);
                    linkedList4.add(linkedList7);
                }
            }
            this.f367171m = ah3Var.f394772d;
            this.f367172n = ah3Var.f394773e;
            this.f367174p = ah3Var.f394774f;
            this.f367173o = ah3Var.f394780o;
            LinkedList linkedList9 = ah3Var.f394781p;
            this.f367176r = ah3Var.f394783r;
            LinkedList linkedList10 = ah3Var.f394784s;
            ArrayList arrayList = new ArrayList();
            this.f367175q = arrayList;
            this.f367177s = ah3Var.f394786u;
            this.f367178t = ah3Var.f394785t;
            this.f367170i = ah3Var.f394787v;
            LinkedList linkedList11 = ah3Var.f394778m;
            if (linkedList11 != null) {
                arrayList.addAll(linkedList11);
            }
            LinkedList linkedList12 = new LinkedList();
            if (linkedList9 != null) {
                linkedList12.addAll(linkedList9);
            }
            String str4 = this.f367168g;
            if (str4 != null && !str4.equalsIgnoreCase(w1.s())) {
                if (this.f367176r) {
                    wv1.a aVarSa = l3.sa();
                    aVarSa.getClass();
                    if (aVarSa.O0(new uv1.b("hardcode_rank_id", "hardcode_app_name", str4)) == null) {
                        vv1.c cVar = new vv1.c();
                        cVar.field_rankID = "hardcode_rank_id";
                        cVar.field_appusername = "hardcode_app_name";
                        cVar.field_username = str4;
                        cVar.field_step = 0;
                        aVarSa.insert(cVar);
                    }
                } else {
                    l3.sa().G0(str4);
                }
            }
            LinkedList linkedList13 = ah3Var.f394782q;
            if (linkedList13 != null) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = linkedList13.iterator();
                while (it.hasNext()) {
                    dv2 dv2Var = (dv2) it.next();
                    if (((u1) ((i3) j1.s(i3.class))).fa().h(dv2Var.f397674e)) {
                        vv1.c cVar2 = new vv1.c();
                        cVar2.field_username = dv2Var.f397674e;
                        cVar2.field_step = dv2Var.f397675f;
                        arrayList2.add(cVar2);
                    } else {
                        j1.n().f345592b.g(new i(dv2Var.f397674e, null));
                    }
                }
                arrayList2.size();
                arrayList2.toString();
                if (w1.s().equalsIgnoreCase(str4)) {
                    l3.sa().d1(arrayList2);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            if (linkedList10 != null) {
                arrayList3.addAll(linkedList10);
            }
            this.f367176r = ah3Var.f394783r;
            vv1.a aVar = new vv1.a();
            aVar.field_championMotto = this.f367172n;
            aVar.field_championUrl = this.f367171m;
            aVar.field_username = str4;
            l3.aa().G0(aVar, true);
        }
        WeakReference weakReference = this.f367179u;
        if (weakReference != null && (bVar = (lv1.b) weakReference.get()) != null) {
            bVar.a(i17, i18, str, this);
        }
        super.onGYNetEnd(i16, i17, i18, str, v0Var, bArr);
    }
}
