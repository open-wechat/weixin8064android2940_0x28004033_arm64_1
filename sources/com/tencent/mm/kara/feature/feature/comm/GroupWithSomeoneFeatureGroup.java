package com.tencent.mm.kara.feature.feature.comm;

import android.text.TextUtils;
import bg0.a0;
import bg0.p;
import bg0.q;
import bg0.r;
import bg0.s;
import bg0.t;
import bg0.u;
import bg0.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import of0.a;
import yf0.e;

/* loaded from: classes9.dex */
public class GroupWithSomeoneFeatureGroup extends e {

    @a
    public int count;

    @a
    public int numberOfMuteNotifications;

    @a
    public int numberOfSavedToContacts;

    @a
    public int numberOfSessionsStickyOnTop;

    @a
    public float proportionOfMuteNotifications;

    @a
    public float proportionOfMyContacts;

    @a
    public float proportionOfMyMessages;

    @a
    public float proportionOfSavedToContacts;

    @a
    public float proportionOfSessionsStickyOnTop;

    @a
    public int sumOfMembers;

    @a
    public int sumOfMessages;

    @a
    public int sumOfMyContacts;

    @a
    public int sumOfMyMessages;
    private String userName;

    public GroupWithSomeoneFeatureGroup(String str) {
        this.userName = str;
    }

    @Override // yf0.e, of0.b
    public void build() throws IllegalAccessException, SecurityException, IllegalArgumentException {
        super.build();
        if (TextUtils.isEmpty(this.userName)) {
            return;
        }
        a0 a0Var = a0.f15205e;
        ArrayList arrayList = new ArrayList();
        this.count = arrayList.size();
        this.numberOfMuteNotifications = 0;
        this.numberOfSavedToContacts = 0;
        this.numberOfSessionsStickyOnTop = 0;
        this.sumOfMembers = 0;
        this.sumOfMyContacts = 0;
        this.sumOfMessages = 0;
        this.sumOfMyMessages = 0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (((Boolean) a0Var.a("chatroomIsOpenMuteNotifications" + str, new p(a0Var, str))).booleanValue()) {
                this.numberOfMuteNotifications++;
            }
            if (((Boolean) a0Var.a("chatroomIsSavedToContact" + str, new q(a0Var, str))).booleanValue()) {
                this.numberOfSavedToContacts++;
            }
            if (((Boolean) a0Var.a("chatroomIsTop" + str, new r(a0Var, str))).booleanValue()) {
                this.numberOfSessionsStickyOnTop++;
            }
            List<String> list = (List) a0Var.a("commonGroupAllMembersCnt" + str, new s(a0Var, str));
            this.sumOfMembers = this.sumOfMembers + list.size();
            for (String str2 : list) {
                int i16 = this.sumOfMyContacts;
                StringBuilder sb6 = new StringBuilder("isContact");
                sb6.append(str2);
                this.sumOfMyContacts = i16 + (((Boolean) a0Var.a(sb6.toString(), new x(a0Var, str2))).booleanValue() ? 1 : 0);
            }
            this.sumOfMessages = this.sumOfMessages + ((Integer) a0Var.a("commonGroupAllMessagesCnt" + str, new t(a0Var, str))).intValue();
            this.sumOfMyMessages = this.sumOfMyMessages + ((Integer) a0Var.a("commonGroupMyMessagesCnt" + str, new u(a0Var, str))).intValue();
        }
        int i17 = this.count;
        if (i17 > 0) {
            this.proportionOfMuteNotifications = this.numberOfMuteNotifications / i17;
            this.proportionOfSavedToContacts = this.numberOfSavedToContacts / i17;
            this.proportionOfSessionsStickyOnTop = this.numberOfSessionsStickyOnTop / i17;
        }
        int i18 = this.sumOfMembers;
        if (i18 > 0) {
            this.proportionOfMyContacts = this.sumOfMyContacts / i18;
        }
        int i19 = this.sumOfMessages;
        if (i19 > 0) {
            this.proportionOfMyMessages = this.sumOfMyMessages / i19;
        }
    }

    @Override // of0.b
    public String getName() {
        return "commonGroupChats";
    }
}
