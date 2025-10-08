package com.tencent.mm.kara.feature.feature.sns;

import bg0.a0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.sns.model.s5;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.storage.d3;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.b2;
import of0.a;
import r53.i3;
import rg0.j1;
import wq4.mv5;
import yf0.e;

/* loaded from: classes9.dex */
public class ContactsThatLikedFeatureGroup extends e {

    @a
    public int containsPOI;

    @a
    public int count;

    @a
    public int numberOfChatAlert;

    @a
    public int numberOfChatOnlyPrivacy;

    @a
    public int numberOfFemales;

    @a
    public int numberOfHideItsPost;

    @a
    public int numberOfHideMyPost;

    @a
    public int numberOfMales;

    @a
    public int numberOfMuteNotifications;

    @a
    public int numberOfMyContacts;

    @a
    public int numberOfNormalPrivacy;

    @a
    public int numberOfSessionsStickyOnTop;

    @a
    public int numberOfStarred;

    @a
    public float proportionOfChatAlert;

    @a
    public float proportionOfChatOnlyPrivacy;

    @a
    public float proportionOfFemales;

    @a
    public float proportionOfHideItsPost;

    @a
    public float proportionOfHideMyPost;

    @a
    public float proportionOfMales;

    @a
    public float proportionOfMuteNotifications;

    @a
    public float proportionOfMyContacts;

    @a
    public float proportionOfMyMessages;

    @a
    public float proportionOfNormalPrivacy;

    @a
    public float proportionOfSessionsStickyOnTop;

    @a
    public float proportionOfStarred;
    private SnsInfo snsInfo;

    @a
    public int sumOfMessages;

    @a
    public int sumOfMyMessages;

    public ContactsThatLikedFeatureGroup(SnsInfo snsInfo) {
        this.snsInfo = snsInfo;
    }

    @Override // yf0.e, of0.b
    public void build() throws IllegalAccessException, SecurityException, IllegalArgumentException {
        super.build();
        SnsInfo snsInfo = this.snsInfo;
        if (snsInfo != null) {
            SnsObject snsObjectE = s5.e(snsInfo);
            LinkedList<mv5> linkedList = snsObjectE.LikeUserList;
            int size = linkedList.size();
            Iterator<mv5> it = linkedList.iterator();
            int i16 = 0;
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            int i26 = 0;
            int i27 = 0;
            int i28 = 0;
            int i29 = 0;
            int i36 = 0;
            int i37 = 0;
            int iE = 0;
            int iF = 0;
            while (it.hasNext()) {
                Iterator<mv5> it5 = it;
                String str = it.next().f405204d;
                j1.i();
                int i38 = size;
                d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str, true);
                a0 a0Var = a0.f15205e;
                i16 += a0Var.b(str) ? 1 : 0;
                i29 += !a0Var.d(str) ? 1 : 0;
                i17 += d3VarN.B2() ? 1 : 0;
                i28 += !d3VarN.A2() ? 1 : 0;
                i36 += b2.N(d3VarN) ? 1 : 0;
                i27 += !d3VarN.B2() ? 1 : 0;
                i26 += d3VarN.w2() ? 1 : 0;
                i37 += a0Var.c(d3VarN) ? 1 : 0;
                iE += a0Var.e(str);
                iF += a0Var.f(str);
                int i39 = d3VarN.I;
                if (i39 == 1) {
                    i19++;
                } else if (i39 == 2) {
                    i18++;
                }
                it = it5;
                size = i38;
            }
            int i46 = size;
            this.count = snsObjectE.LikeCount;
            this.numberOfMyContacts = i46;
            this.numberOfChatAlert = i16;
            this.numberOfChatOnlyPrivacy = i17;
            this.numberOfFemales = i18;
            this.numberOfMales = i19;
            this.numberOfStarred = i26;
            this.numberOfNormalPrivacy = i27;
            this.numberOfHideMyPost = i28;
            this.numberOfHideItsPost = i29;
            this.numberOfMuteNotifications = i36;
            this.numberOfSessionsStickyOnTop = i37;
            this.sumOfMessages = iE;
            this.sumOfMyMessages = iF;
            if (i46 > 0) {
                float f16 = i46;
                this.proportionOfChatAlert = i16 / f16;
                this.proportionOfChatOnlyPrivacy = i17 / f16;
                this.proportionOfFemales = i18 / f16;
                this.proportionOfMales = i19 / f16;
                this.proportionOfHideMyPost = i28 / f16;
                this.proportionOfHideItsPost = i29 / f16;
                this.proportionOfMuteNotifications = i36 / f16;
                this.proportionOfMyContacts = f16 / f16;
                this.proportionOfNormalPrivacy = i27 / f16;
                this.proportionOfSessionsStickyOnTop = i37 / f16;
                this.proportionOfStarred = i26 / f16;
            }
            if (iE > 0) {
                this.proportionOfMyMessages = iF / iE;
            }
        }
    }

    @Override // of0.b
    public String getName() {
        return "contactsThatLiked";
    }
}
