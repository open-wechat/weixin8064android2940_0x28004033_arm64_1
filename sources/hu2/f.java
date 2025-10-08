package hu2;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import gl.c5;
import ht4.i0;
import ht4.l0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.o;
import nt0.kc;
import xu4.a0;

/* loaded from: classes9.dex */
public final class f extends l0 {

    /* renamed from: e */
    public static final String[] f265240e = {l0.getCreateSQLs(e.W, "GameChatRoomContact")};

    /* renamed from: d */
    public final i0 f265241d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i0 storage) {
        super(storage, e.W, "GameChatRoomContact", c5.f248685z);
        o.g(storage, "storage");
        this.f265241d = storage;
    }

    public final boolean G0(e contact) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        int iE;
        o.g(contact, "contact");
        if (contact.field_userName == null) {
            return false;
        }
        contact.field_updateTime = kc.c();
        String str = contact.field_userName;
        o.f(str, "getUserName(...)");
        du2.h hVarX0 = x0(str);
        i0 i0Var = this.f265241d;
        if (hVarX0 == null) {
            iE = (int) i0Var.c("GameChatRoomContact", "userName", contact.convertTo());
            StringBuilder sb6 = new StringBuilder("insertContact[");
            sb6.append(iE);
            sb6.append("] ");
            sb6.append("userName: " + contact.field_userName + "; roomName: " + contact.field_roomName);
            m2.j("GameChatRoom.GameChatRoomContactStorage", sb6.toString(), null);
            if (iE > 0) {
                doNotify("single", 2, contact.field_userName);
            }
        } else {
            iE = i0Var.e("GameChatRoomContact", contact.convertTo(), "userName=?", new String[]{contact.field_userName});
            StringBuilder sb7 = new StringBuilder("updateContact[");
            sb7.append(iE);
            sb7.append("] ");
            sb7.append("userName: " + contact.field_userName + "; roomName: " + contact.field_roomName);
            m2.j("GameChatRoom.GameChatRoomContactStorage", sb7.toString(), null);
            if (iE > 0) {
                doNotify("single", 3, contact.field_userName);
            }
        }
        return iE > 0;
    }

    public final du2.h x0(String userName) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        e eVar;
        o.g(userName, "userName");
        Cursor cursorA = this.f265241d.a("SELECT * FROM GameChatRoomContact WHERE userName = " + a0.q(userName), null, 2);
        boolean z16 = false;
        if (cursorA != null) {
            try {
                if (cursorA.moveToFirst()) {
                    z16 = true;
                }
            } finally {
            }
        }
        if (z16) {
            eVar = new e();
            eVar.convertFrom(cursorA);
        } else {
            eVar = null;
        }
        ai5.b.a(cursorA, null);
        return eVar;
    }
}
