package pu2;

import androidx.lifecycle.d1;
import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.game.autogen.chatroom.AdminInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.GetUserAtMemberListRequest;
import com.tencent.mm.plugin.game.autogen.chatroom.GetUserAtMemberListResponse;
import com.tencent.mm.plugin.game.s1;
import com.tencent.stubs.logger.Log;
import gl.d4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;
import ph5.p0;
import rg0.j1;
import vt2.t1;

/* loaded from: classes9.dex */
public final class m implements u0 {

    /* renamed from: d */
    public static final m f330752d = new m();

    /* renamed from: e */
    public static final oh5.g f330753e;

    /* renamed from: f */
    public static final oh5.g f330754f;

    /* renamed from: g */
    public static final oh5.g f330755g;

    /* renamed from: h */
    public static final oh5.g f330756h;

    /* renamed from: i */
    public static final oh5.g f330757i;

    /* renamed from: m */
    public static final oh5.g f330758m;

    static {
        oh5.i iVar = oh5.i.f319905f;
        f330753e = oh5.h.b(iVar, g.f330743d);
        f330754f = oh5.h.b(iVar, b.f330728d);
        f330755g = oh5.h.b(iVar, k.f330750d);
        f330756h = oh5.h.b(iVar, l.f330751d);
        f330757i = oh5.h.b(iVar, j.f330749d);
        f330758m = oh5.h.a(a.f330726d);
    }

    public static final Object a(m mVar, List list, String str, Continuation continuation) {
        mVar.getClass();
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        if (list.isEmpty() && rVar.m()) {
            Result.Companion companion = Result.INSTANCE;
            rVar.resumeWith(Result.m311constructorimpl(p0.f327427d));
        }
        m mVar2 = f330752d;
        List listD1 = ((hu2.h) f330757i.getValue()).D1(list, str);
        if (listD1.size() != list.size()) {
            ArrayList arrayList = new ArrayList(ph5.d0.q(listD1, 10));
            Iterator it = listD1.iterator();
            while (it.hasNext()) {
                arrayList.add(((hu2.g) it.next()).field_userName);
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (!arrayList.contains((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            if (!arrayList2.isEmpty()) {
                j1.d().g(new eu2.l(new LinkedList(list), str, (AdminInfo) mVar2.b().get(str), false, rVar));
            }
        } else if (rVar.m()) {
            rVar.resumeWith(Result.m311constructorimpl(listD1));
        }
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    public final HashMap b() {
        return (HashMap) f330754f.getValue();
    }

    public final HashMap c() {
        return (HashMap) f330753e.getValue();
    }

    public final LinkedList d(List list, String str) {
        int size = list.size();
        oh5.g gVar = f330758m;
        int iIntValue = ((Number) ((oh5.n) gVar).getValue()).intValue();
        oh5.g gVar2 = f330756h;
        if (size > iIntValue) {
            List listSubList = list.subList(((Number) ((oh5.n) gVar).getValue()).intValue(), size);
            ((HashMap) gVar2.getValue()).put(str, listSubList);
            List listSubList2 = list.subList(0, ((Number) ((oh5.n) gVar).getValue()).intValue());
            Log.i("GameChatRoom.ChatroomMemberPreloadManager", "handleSyncChatroomMember restList size = " + listSubList.size() + "  requestSize = " + listSubList2.size() + "  rawUserSize =" + list.size());
            list = listSubList2;
        } else {
            ((HashMap) gVar2.getValue()).remove(str);
        }
        return list instanceof LinkedList ? (LinkedList) list : new LinkedList(list);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var != null) {
            int type = n1Var.getType();
            m mVar = f330752d;
            oh5.g gVar = f330755g;
            boolean z16 = true;
            if (type == 4713) {
                if (i16 == 0 && i17 == 0 && (n1Var instanceof eu2.w)) {
                    StringBuilder sb6 = new StringBuilder("handleSyncChatroomMember  rawUserSize = ");
                    eu2.w wVar = (eu2.w) n1Var;
                    sb6.append(wVar.L().member_username_list.size());
                    sb6.append(" chatroomName = ");
                    sb6.append(wVar.K().chatroom_name);
                    sb6.append("   lastVersion = ");
                    sb6.append(wVar.K().last_version);
                    sb6.append("   nextVersion = ");
                    sb6.append(wVar.L().next_version);
                    Log.i("GameChatRoom.ChatroomMemberPreloadManager", sb6.toString());
                    LinkedList<String> linkedList = wVar.L().member_username_list;
                    if (linkedList != null && !linkedList.isEmpty()) {
                        z16 = false;
                    }
                    if (!z16) {
                        HashMap map = (HashMap) gVar.getValue();
                        String chatroom_name = wVar.K().chatroom_name;
                        kotlin.jvm.internal.o.f(chatroom_name, "chatroom_name");
                        map.put(chatroom_name, new oh5.l(wVar.K().last_version, wVar.L().next_version));
                        kotlinx.coroutines.l.d(y0.a(p1.f293216c), null, null, new f(n1Var, null), 3, null);
                        return;
                    }
                    t1 t1Var = (t1) n0.c(t1.class);
                    String str2 = wVar.K().chatroom_name + "memberVersion";
                    String next_version = wVar.L().next_version;
                    kotlin.jvm.internal.o.f(next_version, "next_version");
                    byte[] bytes = next_version.getBytes(wk5.c.f393260a);
                    kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                    ((s1) t1Var).da(str2, bytes);
                    return;
                }
                return;
            }
            if (type != 4952) {
                if (type == 5069 && i16 == 0 && i17 == 0 && (n1Var instanceof eu2.n)) {
                    eu2.n nVar = (eu2.n) n1Var;
                    if (nVar.getCommReqResp().f66621b.f66604a instanceof GetUserAtMemberListResponse) {
                        com.tencent.mm.protobuf.f fVar = nVar.getCommReqResp().f66621b.f66604a;
                        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.game.autogen.chatroom.GetUserAtMemberListResponse");
                        LinkedList<String> linkedList2 = ((GetUserAtMemberListResponse) fVar).at_member_username_list;
                        Log.i("GameChatRoom.ChatroomMemberPreloadManager", "handleCgiGetUserAtMemberList  atMembers = " + linkedList2.size() + "  threadId = " + Thread.currentThread().getId() + "   threadName =  " + Thread.currentThread().getName());
                        if (!linkedList2.isEmpty()) {
                            kotlinx.coroutines.l.d(y0.a(p1.f293216c), null, null, new e(linkedList2, n1Var, null), 3, null);
                            return;
                        }
                        HashMap mapC = mVar.c();
                        com.tencent.mm.protobuf.f fVar2 = nVar.getCommReqResp().f66620a.f66594a;
                        kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.plugin.game.autogen.chatroom.GetUserAtMemberListRequest");
                        du2.m mVar2 = (du2.m) mapC.get(((GetUserAtMemberListRequest) fVar2).chatroom_name);
                        if (mVar2 != null) {
                            ((u) mVar2).a(p0.f327427d);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (i16 == 0 && i17 == 0 && (n1Var instanceof eu2.l)) {
                eu2.l lVar = (eu2.l) n1Var;
                if (lVar.f224020g) {
                    HashMap map2 = (HashMap) f330756h.getValue();
                    String str3 = lVar.f224018e;
                    List list = (List) map2.get(str3);
                    if (list != null && !list.isEmpty()) {
                        z16 = false;
                    }
                    if (!z16) {
                        j1.d().g(new eu2.l(mVar.d(list, str3), lVar.f224018e, (AdminInfo) mVar.b().get(str3), true, null, 16, null));
                        return;
                    }
                    oh5.l lVar2 = (oh5.l) ((HashMap) gVar.getValue()).get(str3);
                    if (lVar2 != null) {
                        if (lVar2.f319907d == null) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            t1 t1Var2 = (t1) n0.c(t1.class);
                            String str4 = str3 + d4.COL_UPDATETIME;
                            byte[] bArr = new byte[8];
                            for (int i18 = 0; i18 < 8; i18++) {
                                bArr[i18] = (byte) ((jCurrentTimeMillis >> (i18 * 8)) & 255);
                            }
                            ((s1) t1Var2).da(str4, bArr);
                        }
                        t1 t1Var3 = (t1) n0.c(t1.class);
                        byte[] bytes2 = ((String) lVar2.f319908e).getBytes(wk5.c.f393260a);
                        kotlin.jvm.internal.o.f(bytes2, "getBytes(...)");
                        ((s1) t1Var3).da(str3 + "memberVersion", bytes2);
                    }
                    mVar.b().remove(str3);
                    du2.m mVar3 = (du2.m) mVar.c().remove(str3);
                    if (mVar3 != null) {
                        x xVar = ((u) mVar3).f330773a;
                        xVar.getClass();
                        kotlinx.coroutines.l.d(d1.a(xVar), (th5.l) xVar.f330787n.getValue(), null, new s(xVar, null), 2, null);
                    }
                }
            }
        }
    }
}
