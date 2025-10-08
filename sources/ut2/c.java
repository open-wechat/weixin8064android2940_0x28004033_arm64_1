package ut2;

import bv4.n0;
import com.tencent.mm.autogen.events.GamePBCacheEvent;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.plugin.game.model.o1;
import com.tencent.mm.plugin.game.p1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import dl.ve;
import iw2.o;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import rg0.j1;
import vt2.s1;
import vv2.p3;
import vv2.s2;
import vv2.t2;

/* loaded from: classes6.dex */
public final class c {

    /* renamed from: a */
    public static int f375634a = -1;

    /* renamed from: b */
    public static p3 f375635b;

    public static final void a() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        GamePBCacheEvent gamePBCacheEvent = new GamePBCacheEvent();
        ve veVar = gamePBCacheEvent.f51714g;
        veVar.f214351a = 3;
        veVar.f214352b = "cache_my_chatroom";
        veVar.f214353c = null;
        gamePBCacheEvent.e();
        o.f274810a.c(0, Integer.MAX_VALUE, a.f375632d);
        o1 o1VarGa = ((p1) ((s1) n0.c(s1.class))).ga();
        o1VarGa.getClass();
        o1VarGa.execSQL("GameRawMessage", "update GameRawMessage set isHidden = 2 where isHidden = 0 and showType = 1");
        m2.j("GameAccountManager", "gamelog.account, manage ,applyDelAccount", null);
    }

    public static final void b() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        GamePBCacheEvent gamePBCacheEvent = new GamePBCacheEvent();
        ve veVar = gamePBCacheEvent.f51714g;
        veVar.f214351a = 3;
        veVar.f214352b = "cache_my_chatroom";
        veVar.f214353c = null;
        gamePBCacheEvent.e();
        o.f274810a.c(0, Integer.MAX_VALUE, a.f375632d);
        ((p1) ((s1) n0.c(s1.class))).ga().O0(1);
        j1.u().d().x(y2.GAME_ACCOUNT_APPLY_DEL_TIME_LONG_SYNC, -1L);
        m2.j("GameAccountManager", "gamelog.account, manage ,delAccount", null);
    }

    public static final void c() {
        l lVar = new l();
        lVar.f66574a = new s2();
        lVar.f66575b = new t2();
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamegamelifeappsvr/getusergamecenteraccountinfo";
        lVar.f66577d = 5087;
        c3.d(lVar.a(), b.f375633d, false);
    }
}
