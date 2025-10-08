package km;

import com.tencent.mm.autogen.mmdata.rpt.ChatRoomToolEditeLogStruct;
import nt0.b2;

/* loaded from: classes7.dex */
public abstract class m0 {
    public static void a(String str, int i16, int i17, int i18) {
        int i19 = b2.R(str) ? 2 : 1;
        ChatRoomToolEditeLogStruct chatRoomToolEditeLogStruct = new ChatRoomToolEditeLogStruct();
        chatRoomToolEditeLogStruct.f52929d = chatRoomToolEditeLogStruct.b("roomusrname", str, true);
        chatRoomToolEditeLogStruct.f52930e = i16;
        chatRoomToolEditeLogStruct.f52931f = i19;
        chatRoomToolEditeLogStruct.f52932g = i17;
        chatRoomToolEditeLogStruct.f52933h = i18;
        chatRoomToolEditeLogStruct.k();
    }
}
