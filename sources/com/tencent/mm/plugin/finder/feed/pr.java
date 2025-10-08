package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore;
import com.tencent.mm.plugin.finder.storage.a20;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class pr {

    /* renamed from: a, reason: collision with root package name */
    public static final pr f102900a = new pr();

    public final boolean a(int i16) {
        cj2.x xVar;
        g32.s2 s2Var;
        LinkedList list;
        cj2.i1 i1VarD3 = ((FinderStreamTabPreloadCore) d05.u.f207372a.e(dz0.w6.class).a(FinderStreamTabPreloadCore.class)).D3(i16);
        return (i1VarD3 == null || (xVar = i1VarD3.f24112s) == null || (s2Var = xVar.f24186b) == null || (list = s2Var.getList(1)) == null || !(list.isEmpty() ^ true)) ? false : true;
    }

    public final boolean b(int i16) {
        if (i16 == 1) {
            a20 a20Var = a20.f118939a;
            if (((Number) ((o32.g) ((oh5.n) a20.I4).getValue()).p()).intValue() != 1) {
                return false;
            }
        } else if (i16 == 3) {
            a20 a20Var2 = a20.f118939a;
            if (((Number) ((o32.g) ((oh5.n) a20.G4).getValue()).p()).intValue() != 1) {
                return false;
            }
        } else {
            if (i16 != 4) {
                return false;
            }
            a20 a20Var3 = a20.f118939a;
            if (((Number) ((o32.g) ((oh5.n) a20.E4).getValue()).p()).intValue() != 1) {
                return false;
            }
        }
        return true;
    }

    public final boolean c(int i16) {
        if (i16 == 1) {
            a20 a20Var = a20.f118939a;
            if (((Number) ((o32.g) ((oh5.n) a20.J4).getValue()).p()).intValue() != 1) {
                return false;
            }
        } else if (i16 == 3) {
            a20 a20Var2 = a20.f118939a;
            if (((Number) ((o32.g) ((oh5.n) a20.H4).getValue()).p()).intValue() != 1) {
                return false;
            }
        } else {
            if (i16 != 4) {
                return false;
            }
            a20 a20Var3 = a20.f118939a;
            if (((Number) ((o32.g) ((oh5.n) a20.F4).getValue()).p()).intValue() != 1) {
                return false;
            }
        }
        return true;
    }
}
