package bu2;

import bv4.n0;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomUserData;
import com.tencent.mm.plugin.game.autogen.chatroom.GetChatroomMemberInfoResponse;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes9.dex */
public class c implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ Map f18024a;

    /* renamed from: b */
    public final /* synthetic */ List f18025b;

    /* renamed from: c */
    public final /* synthetic */ du2.f f18026c;

    /* renamed from: d */
    public final /* synthetic */ d f18027d;

    public c(d dVar, Map map, List list, du2.f fVar) {
        this.f18027d = dVar;
        this.f18024a = map;
        this.f18025b = list;
        this.f18026c = fVar;
    }

    @Override // a65.a
    public Object call(Object obj) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        LinkedList<ChatroomUserData> linkedList;
        du2.h hVarX0;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("GameChatRoom.ChatRoomContactService", "get contact from server errType:%d, errCode:%d, errMsg:%s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b), fVar.f66522c);
        int i16 = fVar.f66520a;
        Map map = this.f18024a;
        if (i16 == 0 && fVar.f66521b == 0 && (linkedList = ((GetChatroomMemberInfoResponse) fVar.f66523d).user_data_list) != null) {
            m2.j("GameChatRoom.ChatRoomContactService", "get contact from server success, count %d", Integer.valueOf(linkedList.size()));
            Iterator<ChatroomUserData> it = ((GetChatroomMemberInfoResponse) fVar.f66523d).user_data_list.iterator();
            while (it.hasNext()) {
                ChatroomUserData next = it.next();
                ((j0) n0.c(j0.class)).aa().G0(w.a(next));
                if (!x8.K0(next.username) && (hVarX0 = ((j0) n0.c(j0.class)).aa().x0(next.username)) != null) {
                    map.put(next.username, hVarX0);
                    ((ConcurrentHashMap) this.f18027d.f18029d).put(next.username, hVarX0);
                }
            }
        }
        for (String str : this.f18025b) {
            if (!map.containsKey(str)) {
                hu2.e eVar = new hu2.e();
                eVar.field_userName = str;
                map.put(str, eVar);
            }
        }
        du2.f fVar2 = this.f18026c;
        if (fVar2 == null) {
            return null;
        }
        fVar2.a(map);
        return null;
    }
}
