package jo;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import rd5.t0;
import rg0.j1;

/* loaded from: classes4.dex */
public class b implements so4.a {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f281534a = 0;

    static {
        so4.b.b(new b(), "//chatroom");
    }

    @Override // so4.a
    public boolean a(Context context, String[] strArr, final String str) {
        if (m2.g() > 1) {
            return false;
        }
        if (strArr.length < 2) {
            return true;
        }
        String str2 = strArr[1];
        str2.getClass();
        if (!str2.equals("info")) {
            if (str2.equals("nickname") && d3.A4(str)) {
                e2 e2VarG1 = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().g1(str);
                e2VarG1.c1(0);
                ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().replace(e2VarG1);
                com.tencent.mm.roomsdk.model.factory.a aVarF = ((r80.e) ((s80.e) n0.c(s80.e.class))).aa(str).f(str, 0);
                aVarF.f181769b = new ns4.c() { // from class: jo.b$$a
                    @Override // ns4.c
                    /* renamed from: b */
                    public final void a(int i16, int i17, String str3, ns4.c cVar) {
                        String str4 = str;
                        if (i16 != 0 || i17 != 0) {
                            m2.j("MicroMsg.Command.ChatRoom", "getChatroomMemberDetail %s errorType %s errorCoe", str4, Integer.valueOf(i16), Integer.valueOf(i17));
                            return;
                        }
                        m2.j("MicroMsg.Command.ChatRoom", "getChatroomMemberDetail success %s", str4);
                        ((t0) t0.f344539d).B(new b$$c());
                    }
                };
                aVarF.b();
            }
            return true;
        }
        if (d3.A4(str)) {
            com.tencent.mm.roomsdk.model.factory.a aVarM = ((r80.e) ((s80.e) n0.c(s80.e.class))).aa(str).m(str);
            aVarM.f181769b = new ns4.c() { // from class: jo.b$$b
                @Override // ns4.c
                /* renamed from: b */
                public final void a(int i16, int i17, String str3, ns4.c cVar) {
                    String str4 = str;
                    if (i16 != 0 || i17 != 0) {
                        m2.j("MicroMsg.Command.ChatRoom", "getchatRoomInfoDetail %s errorType %s errorCoe", str4, Integer.valueOf(i16), Integer.valueOf(i17));
                        return;
                    }
                    m2.j("MicroMsg.Command.ChatRoom", "getchatRoomInfoDetail success %s", str4);
                    ((t0) t0.f344539d).B(new b$$d());
                }
            };
            aVarM.b();
        }
        return true;
    }
}
