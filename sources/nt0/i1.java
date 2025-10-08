package nt0;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import tq4.lf;

/* loaded from: classes7.dex */
public class i1 implements ht4.o0 {

    /* renamed from: g, reason: collision with root package name */
    public static final i1 f314258g = new i1();

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.r4 f314259d;

    /* renamed from: e, reason: collision with root package name */
    public final rj.t f314260e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f314261f;

    public i1() {
        boolean z16 = true;
        if (!lf.f366630k && !qy1.d.g().l("clicfg_chatroom_member_display_name_cache", false, true, true)) {
            z16 = false;
        }
        this.f314261f = z16;
        if (!z16) {
            this.f314259d = null;
            this.f314260e = null;
            return;
        }
        com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("mmkv_chatroom_display_name_cache");
        this.f314259d = r4VarH;
        this.f314260e = new rj.t(300);
        for (String str : r4VarH.b()) {
            this.f314260e.b(str, this.f314259d.s(str));
        }
        com.tencent.mm.storage.f2 f2VarA = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a();
        if (f2VarA == null) {
            this.f314261f = false;
        } else {
            f2VarA.add(this);
        }
    }

    public final void a() {
        Map.Entry[] entryArr;
        com.tencent.mm.sdk.platformtools.m2.j("ChatroomDisplayNameCache", "sync LRU cache to mmkv", null);
        this.f314259d.d();
        rj.t tVar = this.f314260e;
        synchronized (tVar) {
            entryArr = (Map.Entry[]) Arrays.copyOf(tVar.f346448b, tVar.f346450d);
        }
        for (Map.Entry entry : entryArr) {
            this.f314259d.A((String) entry.getKey(), (String) entry.getValue());
        }
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, final ht4.u0 u0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("ChatroomDisplayNameCache", "onNotifyChange, update cache", null);
        ((rd5.t0) rd5.t0.f344539d).p(new Runnable() { // from class: nt0.i1$$b
            @Override // java.lang.Runnable
            public final void run() {
                Object obj;
                i1 i1Var = this.f314263d;
                ht4.u0 u0Var2 = u0Var;
                i1Var.getClass();
                if (u0Var2.f264843b == 4) {
                    Object obj2 = u0Var2.f264845d;
                    if (obj2 instanceof com.tencent.mm.storage.e2) {
                        com.tencent.mm.storage.e2 e2Var = (com.tencent.mm.storage.e2) obj2;
                        String str2 = e2Var.field_chatroomname;
                        if (e2Var.P0(e2Var.S1)) {
                            e2Var.y0();
                        }
                        Iterator it = e2Var.S1.f305921d.iterator();
                        boolean z16 = false;
                        while (it.hasNext()) {
                            mn.b bVar = (mn.b) it.next();
                            String str3 = str2 + "::" + bVar.f305929d;
                            String str4 = bVar.f305930e;
                            if (str4 == null) {
                                str4 = "";
                            }
                            rj.t tVar = i1Var.f314260e;
                            synchronized (tVar) {
                                rj.s sVar = (rj.s) tVar.f346449c.get(str3);
                                if (sVar != null) {
                                    obj = sVar.f346444e;
                                    sVar.f346444e = str4;
                                } else {
                                    obj = null;
                                }
                            }
                            String str5 = (String) obj;
                            if (str5 != null) {
                                com.tencent.mm.sdk.platformtools.m2.j("ChatroomDisplayNameCache", "update: roomId=%s, username=%s, oldDisplayName=%s, newDisplayName=%s", str2, bVar.f305929d, str5, bVar.f305930e);
                                z16 = true;
                            }
                        }
                        if (z16) {
                            i1Var.a();
                        }
                    }
                }
            }
        });
    }
}
