package km;

import com.tencent.mm.autogen.mmdata.rpt.RoomTodoEnterStruct;
import com.tencent.mm.autogen.mmdata.rpt.RoomTodoHandleStruct;
import com.tencent.mm.autogen.mmdata.rpt.RoomTodoMsgTailOpStruct;
import nt0.b2;

/* loaded from: classes15.dex */
public abstract class k0 {
    public static void a(String str, int i16, int i17, String str2, String str3) {
        int i18 = b2.R(str) ? 2 : b2.T(str) ? 1 : 0;
        RoomTodoEnterStruct roomTodoEnterStruct = new RoomTodoEnterStruct();
        roomTodoEnterStruct.f57165d = roomTodoEnterStruct.b("roomId", str, true);
        roomTodoEnterStruct.f57166e = i18;
        roomTodoEnterStruct.f57167f = i16;
        roomTodoEnterStruct.f57168g = i17;
        roomTodoEnterStruct.f57169h = 2L;
        roomTodoEnterStruct.f57170i = roomTodoEnterStruct.b("todoid", str2, true);
        roomTodoEnterStruct.f57171j = roomTodoEnterStruct.b("appusername", str3, true);
        roomTodoEnterStruct.k();
    }

    public static void b(String str, int i16, int i17, int i18, String str2, String str3) {
        int i19 = b2.R(str) ? 2 : b2.T(str) ? 1 : 0;
        RoomTodoHandleStruct roomTodoHandleStruct = new RoomTodoHandleStruct();
        roomTodoHandleStruct.f57172d = roomTodoHandleStruct.b("roomId", str, true);
        roomTodoHandleStruct.f57173e = i19;
        roomTodoHandleStruct.f57174f = i16;
        roomTodoHandleStruct.f57175g = i17;
        roomTodoHandleStruct.f57176h = i18;
        roomTodoHandleStruct.f57177i = roomTodoHandleStruct.b("todoid", str2, true);
        roomTodoHandleStruct.f57178j = roomTodoHandleStruct.b("appusername", str3, true);
        roomTodoHandleStruct.k();
    }

    public static void c(String str, int i16, int i17, int i18, int i19, String str2, String str3) {
        int i26 = b2.R(str) ? 2 : 1;
        RoomTodoMsgTailOpStruct roomTodoMsgTailOpStruct = new RoomTodoMsgTailOpStruct();
        roomTodoMsgTailOpStruct.f57179d = roomTodoMsgTailOpStruct.b("roomid", str, true);
        roomTodoMsgTailOpStruct.f57180e = i26;
        roomTodoMsgTailOpStruct.f57181f = i16;
        roomTodoMsgTailOpStruct.f57182g = i17;
        roomTodoMsgTailOpStruct.f57183h = i18;
        roomTodoMsgTailOpStruct.f57184i = i19;
        roomTodoMsgTailOpStruct.f57185j = roomTodoMsgTailOpStruct.b("todoid", str2, true);
        roomTodoMsgTailOpStruct.f57186k = roomTodoMsgTailOpStruct.b("appusername", str3, true);
        roomTodoMsgTailOpStruct.k();
    }
}
