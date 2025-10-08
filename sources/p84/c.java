package p84;

import bv4.n0;
import com.tencent.rtmp.TXLiveConstants;
import gf5.a20;
import gf5.e30;
import gf5.fz;
import gf5.jx;
import gf5.kb0;
import gf5.sy;
import java.util.HashMap;
import lq1.v;

/* loaded from: classes9.dex */
public abstract class c {
    public static final void a(HashMap map, kb0 kb0Var, jx jxVar) {
        sy syVarG;
        fz fzVarD;
        fz fzVarD2;
        fz fzVarD3;
        String listenId = (kb0Var == null || (fzVarD3 = kb0Var.d()) == null) ? null : fzVarD3.getListenId();
        if (listenId == null) {
            listenId = "";
        }
        map.put("currlistenid", listenId);
        int i16 = 0;
        map.put("listenidtype", Integer.valueOf((kb0Var == null || (fzVarD2 = kb0Var.d()) == null) ? 0 : fzVarD2.f240146e));
        map.put("currcategorytype", Integer.valueOf(jxVar != null ? jxVar.f241433n : 0));
        String strC = jxVar != null ? jxVar.c() : null;
        map.put("currcategoryid", strC != null ? strC : "");
        if ((kb0Var == null || (fzVarD = kb0Var.d()) == null || fzVarD.f240146e != 4) ? false : true) {
            fz fzVarD4 = kb0Var.d();
            if (fzVarD4 != null && (syVarG = fzVarD4.g()) != null) {
                i16 = syVarG.f244432w;
            }
            map.put("listenidmediatype", Integer.valueOf(i16));
        }
    }

    public static final void b(HashMap map, String str, kb0 kb0Var, jx jxVar) {
        String username;
        fz fzVarD;
        e30 e30VarD;
        fz fzVarD2;
        a20 a20VarK;
        fz fzVarD3;
        a20 a20VarK2;
        sy syVarG;
        fz fzVarD4;
        fz fzVarD5;
        fz fzVarD6;
        fz fzVarD7;
        sy syVarG2;
        fz fzVarD8;
        e30 e30VarD2;
        map.put("currscene", Integer.valueOf(TXLiveConstants.PLAY_EVT_GET_PLAYINFO_SUCC));
        int i16 = 0;
        if (str.length() > 0) {
            map.put("view_id", str);
        }
        int i17 = (kb0Var == null || (fzVarD8 = kb0Var.d()) == null || (e30VarD2 = fzVarD8.d()) == null) ? 0 : e30VarD2.f239495h;
        int i18 = 2;
        String strC = null;
        if (i17 != 2) {
            if (i17 != 3) {
                i18 = 0;
            } else {
                username = (kb0Var == null || (fzVarD7 = kb0Var.d()) == null || (syVarG2 = fzVarD7.g()) == null) ? null : syVarG2.E[8] ? syVarG2.f244423n : "";
                if (username == null) {
                }
            }
            username = "";
        } else {
            username = (kb0Var == null || (fzVarD = kb0Var.d()) == null || (e30VarD = fzVarD.d()) == null) ? null : e30VarD.getUsername();
            if (username == null) {
                username = "";
            }
            i18 = 1;
        }
        map.put("tyt_author_type", Integer.valueOf(i18));
        map.put("author_username", username);
        String listenId = (kb0Var == null || (fzVarD6 = kb0Var.d()) == null) ? null : fzVarD6.getListenId();
        if (listenId == null) {
            listenId = "";
        }
        map.put("actionlistenid", listenId);
        map.put("actionlistenidtype", Integer.valueOf((kb0Var == null || (fzVarD5 = kb0Var.d()) == null) ? 0 : fzVarD5.f240146e));
        map.put("actioncategorytype", Integer.valueOf(jxVar != null ? jxVar.f241433n : 0));
        String strC2 = jxVar != null ? jxVar.c() : null;
        if (strC2 == null) {
            strC2 = "";
        }
        map.put("actioncategoryid", strC2);
        if ((kb0Var == null || (fzVarD4 = kb0Var.d()) == null || fzVarD4.f240146e != 4) ? false : true) {
            fz fzVarD9 = kb0Var.d();
            if (fzVarD9 != null && (syVarG = fzVarD9.g()) != null) {
                i16 = syVarG.f244432w;
            }
            map.put("action_listenid_mediatype", Integer.valueOf(i16));
        }
        String str2 = (kb0Var == null || (fzVarD3 = kb0Var.d()) == null || (a20VarK2 = fzVarD3.k()) == null) ? null : a20VarK2.N[10] ? a20VarK2.f238108p : "";
        if (str2 == null) {
            str2 = "";
        }
        map.put("actionrequestid", str2);
        if (kb0Var != null && (fzVarD2 = kb0Var.d()) != null && (a20VarK = fzVarD2.k()) != null) {
            strC = a20VarK.c();
        }
        map.put("actionrecommendid", strC != null ? strC : "");
    }

    public static final void c(kb0 kb0Var, jx jxVar) {
        HashMap map = new HashMap();
        map.put("pop_win_type", "audio_pop_win");
        b(map, "", kb0Var, jxVar);
        map.put("currscene", Integer.valueOf(TXLiveConstants.PLAY_WARNING_RECONNECT));
        map.toString();
        ((kq1.a) ((v) n0.c(v.class))).Qb("tyt_already_floating_permission", null, map, 5, false);
    }

    public static final void d(boolean z16, kb0 kb0Var, jx jxVar) {
        HashMap map = new HashMap();
        map.put("pop_win_type", "audio_pop_win");
        map.put("click_location", z16 ? "go_to_setting" : "cancel");
        b(map, "tyt_floating_win_permission", kb0Var, jxVar);
        map.put("currscene", Integer.valueOf(TXLiveConstants.PLAY_WARNING_RECONNECT));
        map.toString();
        ((kq1.a) ((v) n0.c(v.class))).Qb("view_clk", null, map, 5, false);
    }

    public static final void e(kb0 kb0Var, jx jxVar) {
        HashMap map = new HashMap();
        map.put("pop_win_type", "audio_pop_win");
        b(map, "tyt_floating_win_permission", kb0Var, jxVar);
        map.put("currscene", Integer.valueOf(TXLiveConstants.PLAY_WARNING_RECONNECT));
        map.toString();
        ((kq1.a) ((v) n0.c(v.class))).Qb("view_exp", null, map, 5, false);
    }

    public static final void f(kb0 kb0Var, jx jxVar) {
        HashMap map = new HashMap();
        map.put("pop_win_type", "audio_pop_win");
        b(map, "", kb0Var, jxVar);
        map.put("currscene", Integer.valueOf(TXLiveConstants.PLAY_WARNING_RECONNECT));
        map.toString();
        ((kq1.a) ((v) n0.c(v.class))).Qb("tyt_set_floating_permission_success", null, map, 5, false);
    }

    public static final void g(kb0 kb0Var, jx jxVar, boolean z16) {
        HashMap map = new HashMap();
        if (z16) {
            map.put("lock_scr_play_status", 1);
        } else {
            map.put("lock_scr_play_status", 2);
        }
        b(map, "tyt_lock_scr_play", kb0Var, jxVar);
        a(map, kb0Var, jxVar);
        map.toString();
        ((kq1.a) ((v) n0.c(v.class))).Qb("view_clk", null, map, 5, false);
    }
}
