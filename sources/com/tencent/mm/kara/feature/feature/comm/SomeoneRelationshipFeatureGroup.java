package com.tencent.mm.kara.feature.feature.comm;

import android.text.TextUtils;
import bg0.a0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import nt0.b2;
import of0.a;
import r53.i3;
import rg0.j1;
import yf0.e;

/* loaded from: classes9.dex */
public class SomeoneRelationshipFeatureGroup extends e {

    @a
    public int chatAlert;

    @a
    public int hideItsPost;

    @a
    public int hideMyPost;

    @a
    public int isMyContact;

    @a
    public int isSessionStickyOnTop;

    @a
    public int isStared;

    @a
    public int muteNotifications;

    @a
    public int numberOfMessages;

    @a
    public int numberOfMyMessages;

    @a
    public int[] privacy;

    @a
    public float proportionOfMyMessages;

    @a
    public int[] sex;
    private String userName;

    public SomeoneRelationshipFeatureGroup(String str) {
        this.userName = str;
    }

    @Override // yf0.e, of0.b
    public void build() throws IllegalAccessException, SecurityException, IllegalArgumentException {
        super.build();
        if (TextUtils.isEmpty(this.userName)) {
            return;
        }
        j1.i();
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(this.userName, true);
        if (d3VarN == null) {
            return;
        }
        a0 a0Var = a0.f15205e;
        this.chatAlert = a0Var.b(this.userName) ? 1 : 0;
        this.hideItsPost = !a0Var.d(this.userName) ? 1 : 0;
        this.hideMyPost = 1 ^ (d3VarN.A2() ? 1 : 0);
        this.isMyContact = d3VarN.u2() ? 1 : 0;
        this.isSessionStickyOnTop = a0Var.c(d3VarN) ? 1 : 0;
        this.muteNotifications = b2.N(d3VarN) ? 1 : 0;
        this.numberOfMyMessages = a0Var.f(this.userName);
        int iE = a0Var.e(this.userName);
        this.numberOfMessages = iE;
        if (iE > 0) {
            this.proportionOfMyMessages = this.numberOfMyMessages / iE;
        }
    }

    @Override // of0.b
    public String getName() {
        return "sender";
    }
}
