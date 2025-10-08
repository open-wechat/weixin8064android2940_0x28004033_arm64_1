package fm1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes9.dex */
public class d0 implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.CardMsgManager", "begin to clearRedDotAndWording()", null);
        j1.u().d().x(y2.USERINFO_CARD_REDOT_WORDING_STRING_SYNC, "");
        j1.u().d().x(y2.USERINFO_CARD_GET_LAYOUT_SCENE_INT_SYNC, 0);
        j1.u().d().x(y2.USERINFO_CARD_REDOT_ICON_URL_STRING_SYNC, "");
        j1.u().d().x(y2.USERINFO_CARD_MSG_TIPS_TITLE_STRING_SYNC, "");
        j1.u().d().x(y2.USERINFO_CARD_MSG_TIPS_ICON_URL_STRING_SYNC, "");
        j1.u().d().x(y2.USERINFO_CARD_MSG_CARD_ID_STRING_SYNC, "");
        j1.u().d().x(y2.USERINFO_CARD_MSG_NEED_CHECK_BOOLEAN_SYNC, Boolean.FALSE);
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        if (ke0.a.g().b(262152, 266256)) {
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().p(262152, false);
        }
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        if (ke0.a.g().e(262152, 266256)) {
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().r(262152, false);
        }
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        ke0.a aVarG = ke0.a.g();
        y2 y2Var = y2.NEW_BANDAGE_DATASOURCE_NEW_CARD_REDDOT_WORDING_STRING_SYNC;
        if (aVarG.f(y2Var, y2.NEW_BANDAGE_WATCHER_SETTING_CARD_ENTRY_REDDOT_WORDING_STRING_SYNC)) {
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().s(y2Var, false);
        }
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        ke0.a aVarG2 = ke0.a.g();
        y2 y2Var2 = y2.NEW_BANDAGE_DATASOURCE_NEW_CARD_ICON_STRING_SYNC;
        if (aVarG2.f(y2Var2, y2.NEW_BANDAGE_WATCHER_SETTING_CARD_ENTRY_ICON_STRING_SYNC)) {
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().s(y2Var2, false);
        }
        m2.j("MicroMsg.CardMsgManager", "end to clearRedDotAndWording()", null);
    }
}
